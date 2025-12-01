package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.AssessmentAttempt;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for AssessmentAttempt entity.
 */
@Repository
public interface AssessmentAttemptRepository extends JpaRepository<AssessmentAttempt, Long> {

    /**
     * Find all attempts for an assessment by a user.
     *
     * @param assessmentId the assessment ID
     * @param userId the user ID
     * @return list of attempts
     */
    List<AssessmentAttempt> findByAssessmentIdAndUserId(Long assessmentId, Long userId);

    /**
     * Find all attempts for an assessment.
     *
     * @param assessmentId the assessment ID
     * @return list of attempts
     */
    List<AssessmentAttempt> findByAssessmentId(Long assessmentId);

    /**
     * Count attempts by user for an assessment.
     *
     * @param assessmentId the assessment ID
     * @param userId the user ID
     * @return count of attempts
     */
    long countByAssessmentIdAndUserId(Long assessmentId, Long userId);

    /**
     * Find the latest attempt for an assessment by a user.
     *
     * @param assessmentId the assessment ID
     * @param userId the user ID
     * @return Optional containing the latest attempt
     */
    @Query("SELECT a FROM AssessmentAttempt a WHERE a.assessment.id = :assessmentId AND a.user.id = :userId ORDER BY a.attemptNumber DESC")
    Optional<AssessmentAttempt> findLatestAttemptByAssessmentIdAndUserId(
            @Param("assessmentId") Long assessmentId,
            @Param("userId") Long userId);
}

