package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EventRegistrationException;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.EnrollmentRequest;
import uy.supap.model.dto.response.EnrollmentResponse;
import uy.supap.model.entity.Course;
import uy.supap.model.entity.Enrollment;
import uy.supap.model.entity.User;
import uy.supap.repository.CourseRepository;
import uy.supap.repository.EnrollmentRepository;
import uy.supap.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Service for managing course enrollments.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    @Transactional
    public EnrollmentResponse enrollInCourse(EnrollmentRequest request) {
        log.info("Enrollment request for course: {}", request.getCourseId());

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Find course
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> {
                    log.warn("Course not found for enrollment: {}", request.getCourseId());
                    return new ResourceNotFoundException("Course not found with id: " + request.getCourseId());
                });

        // Check if course is published
        if (course.getStatus() != Course.CourseStatus.PUBLISHED) {
            log.warn("Attempt to enroll in non-published course: {}", request.getCourseId());
            throw new EventRegistrationException("Course is not available for enrollment");
        }

        // Check if already enrolled
        if (enrollmentRepository.existsByUserIdAndCourseId(user.getId(), request.getCourseId())) {
            log.warn("User {} already enrolled in course {}", user.getId(), request.getCourseId());
            throw new EventRegistrationException("You are already enrolled in this course");
        }

        // Check capacity
        if (!course.hasCapacity()) {
            log.warn("Course {} is at full capacity", request.getCourseId());
            throw new EventRegistrationException("Course is at full capacity");
        }

        // Calculate price based on user type
        BigDecimal price = calculatePrice(course, user);

        // Create enrollment
        Enrollment enrollment = Enrollment.builder()
                .user(user)
                .course(course)
                .status(price.compareTo(BigDecimal.ZERO) == 0
                        ? Enrollment.EnrollmentStatus.ACTIVE
                        : Enrollment.EnrollmentStatus.PENDING_PAYMENT)
                .progressPercentage(0)
                .build();

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        // Update course enrolled count
        course.incrementEnrolledCount();
        courseRepository.save(course);

        log.info("Enrollment created successfully with id: {}", savedEnrollment.getId());
        return EnrollmentResponse.fromEntity(savedEnrollment);
    }

    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> getMyEnrollments(Pageable pageable) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return enrollmentRepository.findByUserId(user.getId(), pageable)
                .map(EnrollmentResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public EnrollmentResponse getEnrollmentById(Long id) {
        log.debug("Fetching enrollment by id: {}", id);
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Enrollment not found: {}", id);
                    return new ResourceNotFoundException("Enrollment not found with id: " + id);
                });

        // Check if user owns this enrollment
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!enrollment.getUser().getId().equals(user.getId())) {
            throw new EventRegistrationException("You are not authorized to access this enrollment");
        }

        return EnrollmentResponse.fromEntity(enrollment);
    }

    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> getCourseEnrollments(Long courseId, Pageable pageable) {
        return enrollmentRepository.findByCourseId(courseId, pageable)
                .map(EnrollmentResponse::fromEntity);
    }

    @Transactional
    public EnrollmentResponse activateEnrollment(Long enrollmentId) {
        log.info("Activating enrollment: {}", enrollmentId);
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        enrollment.setStatus(Enrollment.EnrollmentStatus.ACTIVE);
        Enrollment updated = enrollmentRepository.save(enrollment);
        return EnrollmentResponse.fromEntity(updated);
    }

    @Transactional
    public EnrollmentResponse completeEnrollment(Long enrollmentId) {
        log.info("Completing enrollment: {}", enrollmentId);
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        enrollment.setStatus(Enrollment.EnrollmentStatus.COMPLETED);
        enrollment.setCompletedAt(LocalDateTime.now());
        enrollment.setProgressPercentage(100);
        Enrollment updated = enrollmentRepository.save(enrollment);
        return EnrollmentResponse.fromEntity(updated);
    }

    private BigDecimal calculatePrice(Course course, User user) {
        // Check if user is a member
        boolean isMember = user.getRoles().stream()
                .anyMatch(role -> role.getName().name().equals("ROLE_MEMBER"));

        if (isMember && course.getMemberPrice() != null) {
            return course.getMemberPrice();
        }

        if (course.getRegularPrice() != null) {
            return course.getRegularPrice();
        }

        if (course.getPrice() != null) {
            return course.getPrice();
        }

        return BigDecimal.ZERO;
    }
}

