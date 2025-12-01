package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EventRegistrationException;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.AssessmentAttemptRequest;
import uy.supap.model.dto.request.AssessmentRequest;
import uy.supap.model.dto.response.AssessmentAttemptResponse;
import uy.supap.model.dto.response.AssessmentResponse;
import uy.supap.model.entity.Assessment;
import uy.supap.model.entity.AssessmentAttempt;
import uy.supap.model.entity.Lesson;
import uy.supap.model.entity.User;
import uy.supap.repository.AssessmentAttemptRepository;
import uy.supap.repository.AssessmentRepository;
import uy.supap.repository.LessonRepository;
import uy.supap.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for managing assessments and attempts.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AssessmentService {

    private final AssessmentRepository assessmentRepository;
    private final AssessmentAttemptRepository attemptRepository;
    private final LessonRepository lessonRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<AssessmentResponse> getAssessmentsByLesson(Long lessonId) {
        log.debug("Fetching assessments for lesson: {}", lessonId);
        return assessmentRepository.findByLessonId(lessonId).stream()
                .map(AssessmentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AssessmentResponse getAssessmentById(Long id) {
        log.debug("Fetching assessment by id: {}", id);
        Assessment assessment = assessmentRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Assessment not found: {}", id);
                    return new ResourceNotFoundException("Assessment not found with id: " + id);
                });
        return AssessmentResponse.fromEntity(assessment);
    }

    @Transactional
    public AssessmentResponse createAssessment(AssessmentRequest request) {
        log.info("Creating new assessment: {}", request.getTitle());

        Lesson lesson = null;
        if (request.getLessonId() != null) {
            lesson = lessonRepository.findById(request.getLessonId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lesson not found with id: " + request.getLessonId()));
        }

        Assessment assessment = Assessment.builder()
                .lesson(lesson)
                .title(request.getTitle())
                .questions(request.getQuestions())
                .timeLimit(request.getTimeLimit())
                .passingScore(request.getPassingScore())
                .maxAttempts(request.getMaxAttempts())
                .build();

        Assessment savedAssessment = assessmentRepository.save(assessment);
        log.info("Assessment created successfully with id: {}", savedAssessment.getId());
        return AssessmentResponse.fromEntity(savedAssessment);
    }

    @Transactional
    public AssessmentResponse updateAssessment(Long id, AssessmentRequest request) {
        log.info("Updating assessment: {}", id);
        Assessment assessment = assessmentRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Assessment not found for update: {}", id);
                    return new ResourceNotFoundException("Assessment not found with id: " + id);
                });

        assessment.setTitle(request.getTitle());
        assessment.setQuestions(request.getQuestions());
        assessment.setTimeLimit(request.getTimeLimit());
        assessment.setPassingScore(request.getPassingScore());
        assessment.setMaxAttempts(request.getMaxAttempts());

        if (request.getLessonId() != null) {
            Lesson lesson = lessonRepository.findById(request.getLessonId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lesson not found with id: " + request.getLessonId()));
            assessment.setLesson(lesson);
        }

        Assessment updatedAssessment = assessmentRepository.save(assessment);
        log.info("Assessment updated successfully: {}", id);
        return AssessmentResponse.fromEntity(updatedAssessment);
    }

    @Transactional
    public void deleteAssessment(Long id) {
        log.info("Deleting assessment: {}", id);
        if (!assessmentRepository.existsById(id)) {
            log.warn("Assessment not found for deletion: {}", id);
            throw new ResourceNotFoundException("Assessment not found with id: " + id);
        }
        assessmentRepository.deleteById(id);
        log.info("Assessment deleted successfully: {}", id);
    }

    @Transactional
    public AssessmentAttemptResponse startAttempt(AssessmentAttemptRequest request) {
        log.info("Starting assessment attempt: {}", request.getAssessmentId());

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get assessment
        Assessment assessment = assessmentRepository.findById(request.getAssessmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Assessment not found"));

        // Check max attempts
        long attemptCount = attemptRepository.countByAssessmentIdAndUserId(request.getAssessmentId(), user.getId());
        if (assessment.getMaxAttempts() != null && attemptCount >= assessment.getMaxAttempts()) {
            throw new EventRegistrationException("Maximum attempts reached for this assessment");
        }

        // Create new attempt
        AssessmentAttempt attempt = AssessmentAttempt.builder()
                .assessment(assessment)
                .user(user)
                .answers(request.getAnswers())
                .passed(false)
                .attemptNumber((int) attemptCount + 1)
                .build();

        AssessmentAttempt savedAttempt = attemptRepository.save(attempt);
        log.info("Assessment attempt started with id: {}", savedAttempt.getId());
        return AssessmentAttemptResponse.fromEntity(savedAttempt);
    }

    @Transactional
    public AssessmentAttemptResponse submitAttempt(Long attemptId, AssessmentAttemptRequest request) {
        log.info("Submitting assessment attempt: {}", attemptId);

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        AssessmentAttempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment attempt not found"));

        // Verify user owns this attempt
        if (!attempt.getUser().getId().equals(user.getId())) {
            throw new EventRegistrationException("You are not authorized to submit this attempt");
        }

        if (attempt.getCompletedAt() != null) {
            throw new EventRegistrationException("Attempt is already completed");
        }

        // Update answers
        attempt.setAnswers(request.getAnswers());

        // Calculate score and passed status (simplified - in production would use proper scoring logic)
        // For now, we'll set a placeholder score. Real implementation would parse questions JSON
        // and calculate based on correct answers
        Assessment assessment = attempt.getAssessment();
        Integer score = calculateScore(attempt.getAnswers(), assessment.getQuestions());
        attempt.setScore(score);
        attempt.setPassed(assessment.getPassingScore() != null && score >= assessment.getPassingScore());
        attempt.setCompletedAt(LocalDateTime.now());

        AssessmentAttempt savedAttempt = attemptRepository.save(attempt);
        log.info("Assessment attempt submitted successfully: {}", attemptId);
        return AssessmentAttemptResponse.fromEntity(savedAttempt);
    }

    @Transactional(readOnly = true)
    public List<AssessmentAttemptResponse> getMyAttempts(Long assessmentId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return attemptRepository.findByAssessmentIdAndUserId(assessmentId, user.getId()).stream()
                .map(AssessmentAttemptResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<AssessmentAttemptResponse> getAssessmentAttempts(Long assessmentId) {
        return attemptRepository.findByAssessmentId(assessmentId).stream()
                .map(AssessmentAttemptResponse::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Calculate score from answers (simplified implementation).
     * In production, this would parse the questions JSON and compare with answers.
     *
     * @param answers the student answers (JSON)
     * @param questions the assessment questions (JSON)
     * @return calculated score
     */
    private Integer calculateScore(String answers, String questions) {
        // Placeholder implementation
        // In production, this would:
        // 1. Parse questions JSON to get correct answers
        // 2. Parse answers JSON to get student answers
        // 3. Compare and calculate score
        // For now, return a placeholder
        return 0;
    }
}

