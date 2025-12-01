package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Assignment;

import java.util.List;

/**
 * Repository interface for Assignment entity.
 */
@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    /**
     * Find all assignments for a lesson.
     *
     * @param lessonId the lesson ID
     * @return list of assignments
     */
    List<Assignment> findByLessonId(Long lessonId);
}

