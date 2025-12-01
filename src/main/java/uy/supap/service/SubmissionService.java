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
import uy.supap.model.dto.request.GradeSubmissionRequest;
import uy.supap.model.dto.request.SubmissionRequest;
import uy.supap.model.dto.response.SubmissionResponse;
import uy.supap.model.entity.Assignment;
import uy.supap.model.entity.Submission;
import uy.supap.model.entity.User;
import uy.supap.repository.AssignmentRepository;
import uy.supap.repository.SubmissionRepository;
import uy.supap.repository.UserRepository;

import java.time.LocalDateTime;

/**
 * Service for managing submissions.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    @Transactional
    public SubmissionResponse createOrUpdateSubmission(SubmissionRequest request) {
        log.info("Creating/updating submission for assignment: {}", request.getAssignmentId());

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get assignment
        Assignment assignment = assignmentRepository.findById(request.getAssignmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));

        // Find existing submission or create new
        Submission submission = submissionRepository
                .findByAssignmentIdAndUserId(request.getAssignmentId(), user.getId())
                .orElse(Submission.builder()
                        .assignment(assignment)
                        .user(user)
                        .status(Submission.SubmissionStatus.DRAFT)
                        .build());

        // Update submission
        submission.setContent(request.getContent());
        submission.setFileUrl(request.getFileUrl());

        Submission savedSubmission = submissionRepository.save(submission);
        log.info("Submission saved successfully with id: {}", savedSubmission.getId());
        return SubmissionResponse.fromEntity(savedSubmission);
    }

    @Transactional
    public SubmissionResponse submitAssignment(Long submissionId) {
        log.info("Submitting assignment: {}", submissionId);

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));

        // Verify user owns this submission
        if (!submission.getUser().getId().equals(user.getId())) {
            throw new EventRegistrationException("You are not authorized to submit this assignment");
        }

        if (submission.getStatus() == Submission.SubmissionStatus.SUBMITTED) {
            throw new EventRegistrationException("Assignment is already submitted");
        }

        submission.setStatus(Submission.SubmissionStatus.SUBMITTED);
        submission.setSubmittedAt(LocalDateTime.now());

        Submission savedSubmission = submissionRepository.save(submission);
        log.info("Assignment submitted successfully: {}", submissionId);
        return SubmissionResponse.fromEntity(savedSubmission);
    }

    @Transactional
    public SubmissionResponse gradeSubmission(Long submissionId, GradeSubmissionRequest request) {
        log.info("Grading submission: {}", submissionId);

        // Get current user (grader)
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User grader = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));

        submission.setScore(request.getScore());
        submission.setFeedback(request.getFeedback());
        submission.setStatus(Submission.SubmissionStatus.GRADED);
        submission.setGradedAt(LocalDateTime.now());
        submission.setGradedBy(grader);

        Submission savedSubmission = submissionRepository.save(submission);
        log.info("Submission graded successfully: {}", submissionId);
        return SubmissionResponse.fromEntity(savedSubmission);
    }

    @Transactional(readOnly = true)
    public Page<SubmissionResponse> getMySubmissions(Pageable pageable) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return submissionRepository.findByUserId(user.getId(), pageable)
                .map(SubmissionResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public SubmissionResponse getSubmissionById(Long id) {
        log.debug("Fetching submission by id: {}", id);
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Verify user owns this submission or is instructor/admin
        boolean isOwner = submission.getUser().getId().equals(user.getId());
        boolean isInstructor = user.getRoles().stream()
                .anyMatch(role -> role.getName().name().equals("ROLE_INSTRUCTOR") || role.getName().name().equals("ROLE_ADMIN"));

        if (!isOwner && !isInstructor) {
            throw new EventRegistrationException("You are not authorized to access this submission");
        }

        return SubmissionResponse.fromEntity(submission);
    }

    @Transactional(readOnly = true)
    public Page<SubmissionResponse> getSubmissionsByAssignment(Long assignmentId, Pageable pageable) {
        return submissionRepository.findByAssignmentId(assignmentId, pageable)
                .map(SubmissionResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public Page<SubmissionResponse> getSubmissionsByAssignmentAndStatus(
            Long assignmentId,
            Submission.SubmissionStatus status,
            Pageable pageable) {
        return submissionRepository.findByAssignmentIdAndStatus(assignmentId, status, pageable)
                .map(SubmissionResponse::fromEntity);
    }
}

