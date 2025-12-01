package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Assessment;

import java.util.List;

/**
 * Repository interface for Assessment entity.
 */
@Repository
public interface AssessmentRepository extends JpaRepository<Assessment, Long> {

    /**
     * Find all assessments for a lesson.
     *
     * @param lessonId the lesson ID
     * @return list of assessments
     */
    List<Assessment> findByLessonId(Long lessonId);
}

