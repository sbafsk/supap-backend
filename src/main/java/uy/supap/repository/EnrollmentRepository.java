package uy.supap.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Enrollment;

import java.util.Optional;

/**
 * Repository interface for Enrollment entity.
 */
@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    /**
     * Find enrollment by user and course.
     *
     * @param userId the user ID
     * @param courseId the course ID
     * @return Optional containing enrollment if found
     */
    Optional<Enrollment> findByUserIdAndCourseId(Long userId, Long courseId);

    /**
     * Find all enrollments for a user.
     *
     * @param userId the user ID
     * @param pageable pagination information
     * @return page of enrollments
     */
    Page<Enrollment> findByUserId(Long userId, Pageable pageable);

    /**
     * Find all enrollments for a course.
     *
     * @param courseId the course ID
     * @param pageable pagination information
     * @return page of enrollments
     */
    Page<Enrollment> findByCourseId(Long courseId, Pageable pageable);

    /**
     * Find enrollments by status for a user.
     *
     * @param userId the user ID
     * @param status the enrollment status
     * @param pageable pagination information
     * @return page of enrollments
     */
    Page<Enrollment> findByUserIdAndStatus(Long userId, Enrollment.EnrollmentStatus status, Pageable pageable);

    /**
     * Check if user is enrolled in a course.
     *
     * @param userId the user ID
     * @param courseId the course ID
     * @return true if enrolled, false otherwise
     */
    boolean existsByUserIdAndCourseId(Long userId, Long courseId);

    /**
     * Count active enrollments for a course.
     *
     * @param courseId the course ID
     * @return count of active enrollments
     */
    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course.id = :courseId AND e.status = 'ACTIVE'")
    long countActiveEnrollmentsByCourseId(@Param("courseId") Long courseId);
}

