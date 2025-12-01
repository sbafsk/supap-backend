package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.CourseModule;

import java.util.List;

/**
 * Repository interface for CourseModule entity.
 */
@Repository
public interface CourseModuleRepository extends JpaRepository<CourseModule, Long> {

    /**
     * Find all modules for a course, ordered by display order.
     *
     * @param courseId the course ID
     * @return list of modules
     */
    List<CourseModule> findByCourseIdOrderByOrderAsc(Long courseId);

    /**
     * Delete all modules for a course.
     *
     * @param courseId the course ID
     */
    void deleteByCourseId(Long courseId);
}

