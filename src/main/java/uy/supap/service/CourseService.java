package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EventRegistrationException;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.CourseModuleRequest;
import uy.supap.model.dto.request.CourseRequest;
import uy.supap.model.dto.request.LessonRequest;
import uy.supap.model.dto.response.CourseResponse;
import uy.supap.model.entity.Course;
import uy.supap.model.entity.CourseModule;
import uy.supap.model.entity.Lesson;
import uy.supap.model.entity.User;
import uy.supap.repository.CourseRepository;
import uy.supap.repository.UserRepository;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Service for managing courses.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private static final Pattern NONLATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s]");

    @Transactional(readOnly = true)
    public Page<CourseResponse> getAllPublishedCourses(Pageable pageable) {
        log.debug("Fetching all published courses");
        return courseRepository.findByStatus(Course.CourseStatus.PUBLISHED, pageable)
                .map(CourseResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public CourseResponse getCourseBySlug(String slug) {
        log.debug("Fetching course by slug: {}", slug);
        Course course = courseRepository.findBySlug(slug)
                .orElseThrow(() -> {
                    log.warn("Course not found with slug: {}", slug);
                    return new ResourceNotFoundException("Course not found with slug: " + slug);
                });

        if (course.getStatus() != Course.CourseStatus.PUBLISHED) {
            log.warn("Attempt to access non-published course: {}", slug);
            throw new ResourceNotFoundException("Course not found with slug: " + slug);
        }

        return CourseResponse.fromEntity(course);
    }

    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Long id) {
        log.debug("Fetching course by id: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Course not found: {}", id);
                    return new ResourceNotFoundException("Course not found with id: " + id);
                });
        return CourseResponse.fromEntity(course);
    }

    @Transactional
    public CourseResponse createCourse(CourseRequest request) {
        log.info("Creating new course: {}", request.getTitle());

        // Generate slug if not provided
        String slug = request.getSlug();
        if (slug == null || slug.isEmpty()) {
            slug = generateSlug(request.getTitle());
        }

        // Ensure slug is unique
        String finalSlug = slug;
        int counter = 1;
        while (courseRepository.existsBySlug(finalSlug)) {
            finalSlug = slug + "-" + counter;
            counter++;
        }

        // Get instructor if provided
        User instructor = null;
        if (request.getInstructorId() != null) {
            instructor = userRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + request.getInstructorId()));
        }

        Course course = Course.builder()
                .title(request.getTitle())
                .slug(finalSlug)
                .description(request.getDescription())
                .objectives(request.getObjectives())
                .prerequisites(request.getPrerequisites())
                .instructor(instructor)
                .thumbnailUrl(request.getThumbnailUrl())
                .previewVideoUrl(request.getPreviewVideoUrl())
                .level(request.getLevel())
                .status(request.getStatus() != null ? request.getStatus() : Course.CourseStatus.DRAFT)
                .durationHours(request.getDurationHours())
                .price(request.getPrice())
                .memberPrice(request.getMemberPrice())
                .regularPrice(request.getRegularPrice())
                .maxStudents(request.getMaxStudents())
                .enrolledCount(0)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .modules(new ArrayList<>())
                .build();

        Course savedCourse = courseRepository.save(course);

        // Add modules if provided
        if (request.getModules() != null && !request.getModules().isEmpty()) {
            List<CourseModule> modules = createModulesFromRequest(request.getModules(), savedCourse);
            savedCourse.getModules().addAll(modules);
            courseRepository.save(savedCourse);
        }

        log.info("Course created successfully with id: {}", savedCourse.getId());
        return CourseResponse.fromEntity(savedCourse);
    }

    @Transactional
    public CourseResponse updateCourse(Long id, CourseRequest request) {
        log.info("Updating course: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Course not found for update: {}", id);
                    return new ResourceNotFoundException("Course not found with id: " + id);
                });

        // Update basic fields
        course.setTitle(request.getTitle());
        if (request.getSlug() != null && !request.getSlug().isEmpty()) {
            String newSlug = request.getSlug();
            if (!newSlug.equals(course.getSlug()) && courseRepository.existsBySlug(newSlug)) {
                throw new EventRegistrationException("Slug already exists: " + newSlug);
            }
            course.setSlug(newSlug);
        }
        course.setDescription(request.getDescription());
        course.setObjectives(request.getObjectives());
        course.setPrerequisites(request.getPrerequisites());
        course.setThumbnailUrl(request.getThumbnailUrl());
        course.setPreviewVideoUrl(request.getPreviewVideoUrl());
        if (request.getLevel() != null) {
            course.setLevel(request.getLevel());
        }
        if (request.getStatus() != null) {
            course.setStatus(request.getStatus());
        }
        course.setDurationHours(request.getDurationHours());
        course.setPrice(request.getPrice());
        course.setMemberPrice(request.getMemberPrice());
        course.setRegularPrice(request.getRegularPrice());
        course.setMaxStudents(request.getMaxStudents());
        course.setStartDate(request.getStartDate());
        course.setEndDate(request.getEndDate());

        // Update instructor
        if (request.getInstructorId() != null) {
            User instructor = userRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + request.getInstructorId()));
            course.setInstructor(instructor);
        }

        // Update modules if provided
        if (request.getModules() != null) {
            // Remove existing modules
            course.getModules().clear();
            List<CourseModule> modules = createModulesFromRequest(request.getModules(), course);
            course.getModules().addAll(modules);
        }

        Course updatedCourse = courseRepository.save(course);
        log.info("Course updated successfully: {}", id);
        return CourseResponse.fromEntity(updatedCourse);
    }

    @Transactional
    public void deleteCourse(Long id) {
        log.info("Deleting course: {}", id);
        if (!courseRepository.existsById(id)) {
            log.warn("Course not found for deletion: {}", id);
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
        log.info("Course deleted successfully: {}", id);
    }

    @Transactional(readOnly = true)
    public Page<CourseResponse> getCoursesByLevel(Course.CourseLevel level, Pageable pageable) {
        log.debug("Fetching courses by level: {}", level);
        return courseRepository.findByLevelAndStatus(level, Course.CourseStatus.PUBLISHED, pageable)
                .map(CourseResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public Page<CourseResponse> searchCourses(String title, Pageable pageable) {
        log.debug("Searching courses by title: {}", title);
        return courseRepository.searchByTitle(title, Course.CourseStatus.PUBLISHED, pageable)
                .map(CourseResponse::fromEntity);
    }

    private List<CourseModule> createModulesFromRequest(List<CourseModuleRequest> moduleRequests, Course course) {
        return moduleRequests.stream()
                .map(moduleRequest -> {
                    CourseModule module = CourseModule.builder()
                            .course(course)
                            .title(moduleRequest.getTitle())
                            .description(moduleRequest.getDescription())
                            .order(moduleRequest.getOrder() != null ? moduleRequest.getOrder() : 0)
                            .durationMinutes(moduleRequest.getDurationMinutes())
                            .lessons(new ArrayList<>())
                            .build();

                    // Add lessons if provided
                    if (moduleRequest.getLessons() != null && !moduleRequest.getLessons().isEmpty()) {
                        List<Lesson> lessons = moduleRequest.getLessons().stream()
                                .map(lessonRequest -> Lesson.builder()
                                        .module(module)
                                        .title(lessonRequest.getTitle())
                                        .content(lessonRequest.getContent())
                                        .type(lessonRequest.getType())
                                        .videoUrl(lessonRequest.getVideoUrl())
                                        .videoDuration(lessonRequest.getVideoDuration())
                                        .resourceUrls(lessonRequest.getResourceUrls())
                                        .order(lessonRequest.getOrder() != null ? lessonRequest.getOrder() : 0)
                                        .isFree(lessonRequest.getIsFree() != null ? lessonRequest.getIsFree() : false)
                                        .build())
                                .toList();
                        module.getLessons().addAll(lessons);
                    }

                    return module;
                })
                .toList();
    }

    private String generateSlug(String input) {
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        String slug = WHITESPACE.matcher(normalized).replaceAll("-");
        slug = NONLATIN.matcher(slug).replaceAll("");
        return slug.toLowerCase(Locale.ENGLISH);
    }
}

