package uy.supap.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Submission;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Submission entity.
 */
@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    /**
     * Find submission by assignment and user.
     *
     * @param assignmentId the assignment ID
     * @param userId the user ID
     * @return Optional containing submission if found
     */
    Optional<Submission> findByAssignmentIdAndUserId(Long assignmentId, Long userId);

    /**
     * Find all submissions for an assignment.
     *
     * @param assignmentId the assignment ID
     * @param pageable pagination information
     * @return page of submissions
     */
    Page<Submission> findByAssignmentId(Long assignmentId, Pageable pageable);

    /**
     * Find all submissions for a user.
     *
     * @param userId the user ID
     * @param pageable pagination information
     * @return page of submissions
     */
    Page<Submission> findByUserId(Long userId, Pageable pageable);

    /**
     * Find submissions by status for an assignment.
     *
     * @param assignmentId the assignment ID
     * @param status the submission status
     * @param pageable pagination information
     * @return page of submissions
     */
    Page<Submission> findByAssignmentIdAndStatus(
            Long assignmentId,
            Submission.SubmissionStatus status,
            Pageable pageable);

    /**
     * Find all submissions for a user in a specific assignment.
     *
     * @param userId the user ID
     * @param assignmentId the assignment ID
     * @return list of submissions
     */
    List<Submission> findByUserIdAndAssignmentId(Long userId, Long assignmentId);
}

