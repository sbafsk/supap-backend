package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.StudentProgress;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for StudentProgress entity.
 */
@Repository
public interface StudentProgressRepository extends JpaRepository<StudentProgress, Long> {

    /**
     * Find progress by enrollment and lesson.
     *
     * @param enrollmentId the enrollment ID
     * @param lessonId the lesson ID
     * @return Optional containing progress if found
     */
    Optional<StudentProgress> findByEnrollmentIdAndLessonId(Long enrollmentId, Long lessonId);

    /**
     * Find all progress for an enrollment.
     *
     * @param enrollmentId the enrollment ID
     * @return list of progress records
     */
    List<StudentProgress> findByEnrollmentId(Long enrollmentId);

    /**
     * Count completed lessons for an enrollment.
     *
     * @param enrollmentId the enrollment ID
     * @return count of completed lessons
     */
    @Query("SELECT COUNT(sp) FROM StudentProgress sp WHERE sp.enrollment.id = :enrollmentId AND sp.completed = true")
    long countCompletedLessonsByEnrollmentId(@Param("enrollmentId") Long enrollmentId);

    /**
     * Find all completed progress for an enrollment.
     *
     * @param enrollmentId the enrollment ID
     * @return list of completed progress
     */
    List<StudentProgress> findByEnrollmentIdAndCompletedTrue(Long enrollmentId);
}

