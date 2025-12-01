package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EventRegistrationException;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.StudentProgressRequest;
import uy.supap.model.dto.response.StudentProgressResponse;
import uy.supap.model.entity.Enrollment;
import uy.supap.model.entity.Lesson;
import uy.supap.model.entity.StudentProgress;
import uy.supap.model.entity.User;
import uy.supap.repository.EnrollmentRepository;
import uy.supap.repository.LessonRepository;
import uy.supap.repository.StudentProgressRepository;
import uy.supap.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing student progress.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StudentProgressService {

    private final StudentProgressRepository progressRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final LessonRepository lessonRepository;
    private final UserRepository userRepository;

    @Transactional
    public StudentProgressResponse updateProgress(Long enrollmentId, StudentProgressRequest request) {
        log.info("Updating progress for enrollment: {}, lesson: {}", enrollmentId, request.getLessonId());

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get enrollment
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        // Verify user owns the enrollment
        if (!enrollment.getUser().getId().equals(user.getId())) {
            throw new EventRegistrationException("You are not authorized to update this progress");
        }

        // Check enrollment is active
        if (enrollment.getStatus() != Enrollment.EnrollmentStatus.ACTIVE) {
            throw new EventRegistrationException("Enrollment is not active");
        }

        // Get lesson
        Lesson lesson = lessonRepository.findById(request.getLessonId())
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found"));

        // Verify lesson belongs to the course
        if (!lesson.getModule().getCourse().getId().equals(enrollment.getCourse().getId())) {
            throw new EventRegistrationException("Lesson does not belong to this course");
        }

        // Find or create progress
        StudentProgress progress = progressRepository
                .findByEnrollmentIdAndLessonId(enrollmentId, request.getLessonId())
                .orElse(StudentProgress.builder()
                        .enrollment(enrollment)
                        .lesson(lesson)
                        .completed(false)
                        .build());

        // Update progress
        if (request.getCompleted() != null) {
            progress.setCompleted(request.getCompleted());
            if (request.getCompleted() && progress.getCompletedAt() == null) {
                progress.setCompletedAt(LocalDateTime.now());
            }
        }

        if (request.getVideoProgress() != null) {
            progress.setVideoProgress(request.getVideoProgress());
        }

        StudentProgress savedProgress = progressRepository.save(progress);

        // Update enrollment progress percentage
        updateEnrollmentProgress(enrollment);

        return StudentProgressResponse.fromEntity(savedProgress);
    }

    @Transactional(readOnly = true)
    public List<StudentProgressResponse> getProgressByEnrollment(Long enrollmentId) {
        log.debug("Fetching progress for enrollment: {}", enrollmentId);

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get enrollment
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        // Verify user owns the enrollment
        if (!enrollment.getUser().getId().equals(user.getId())) {
            throw new EventRegistrationException("You are not authorized to access this progress");
        }

        return progressRepository.findByEnrollmentId(enrollmentId).stream()
                .map(StudentProgressResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public StudentProgressResponse markLessonComplete(Long enrollmentId, Long lessonId) {
        log.info("Marking lesson as complete: enrollment {}, lesson {}", enrollmentId, lessonId);
        StudentProgressRequest request = StudentProgressRequest.builder()
                .lessonId(lessonId)
                .completed(true)
                .build();
        return updateProgress(enrollmentId, request);
    }

    private void updateEnrollmentProgress(Enrollment enrollment) {
        long totalLessons = enrollment.getCourse().getModules().stream()
                .flatMap(module -> module.getLessons().stream())
                .count();

        if (totalLessons == 0) {
            return;
        }

        long completedLessons = progressRepository.countCompletedLessonsByEnrollmentId(enrollment.getId());
        int progressPercentage = (int) ((completedLessons * 100) / totalLessons);

        enrollment.setProgressPercentage(progressPercentage);

        // Auto-complete enrollment if all lessons are completed
        if (progressPercentage == 100 && enrollment.getStatus() == Enrollment.EnrollmentStatus.ACTIVE) {
            enrollment.setStatus(Enrollment.EnrollmentStatus.COMPLETED);
            enrollment.setCompletedAt(LocalDateTime.now());
        }

        enrollmentRepository.save(enrollment);
    }
}

