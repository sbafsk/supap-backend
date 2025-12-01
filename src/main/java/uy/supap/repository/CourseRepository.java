package uy.supap.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Course;

import java.util.Optional;

/**
 * Repository interface for Course entity.
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    /**
     * Find course by slug.
     *
     * @param slug the course slug
     * @return Optional containing course if found
     */
    Optional<Course> findBySlug(String slug);

    /**
     * Find all published courses.
     *
     * @param pageable pagination information
     * @return page of published courses
     */
    Page<Course> findByStatus(Course.CourseStatus status, Pageable pageable);

    /**
     * Find courses by level.
     *
     * @param level the course level
     * @param pageable pagination information
     * @return page of courses
     */
    Page<Course> findByLevelAndStatus(
            Course.CourseLevel level,
            Course.CourseStatus status,
            Pageable pageable);

    /**
     * Find courses by instructor.
     *
     * @param instructorId the instructor ID
     * @param pageable pagination information
     * @return page of courses
     */
    Page<Course> findByInstructorIdAndStatus(
            Long instructorId,
            Course.CourseStatus status,
            Pageable pageable);

    /**
     * Search courses by title (case-insensitive).
     *
     * @param title search term
     * @param pageable pagination information
     * @return page of matching courses
     */
    @Query("SELECT c FROM Course c WHERE LOWER(c.title) LIKE LOWER(CONCAT('%', :title, '%')) AND c.status = :status")
    Page<Course> searchByTitle(@Param("title") String title, @Param("status") Course.CourseStatus status, Pageable pageable);

    /**
     * Check if slug exists.
     *
     * @param slug the slug to check
     * @return true if exists, false otherwise
     */
    boolean existsBySlug(String slug);
}

