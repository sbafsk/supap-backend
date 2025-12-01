package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Lesson;

import java.util.List;

/**
 * Repository interface for Lesson entity.
 */
@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {

    /**
     * Find all lessons for a module, ordered by display order.
     *
     * @param moduleId the module ID
     * @return list of lessons
     */
    List<Lesson> findByModuleIdOrderByOrderAsc(Long moduleId);

    /**
     * Find free/preview lessons for a module.
     *
     * @param moduleId the module ID
     * @return list of free lessons
     */
    List<Lesson> findByModuleIdAndIsFreeTrueOrderByOrderAsc(Long moduleId);
}

