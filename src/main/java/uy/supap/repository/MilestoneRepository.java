package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Milestone;

import java.util.List;

/**
 * Repository interface for Milestone entity.
 */
@Repository
public interface MilestoneRepository extends JpaRepository<Milestone, Long> {

    /**
     * Find all milestones ordered by display order.
     *
     * @return list of milestones
     */
    List<Milestone> findAllByOrderByOrderAsc();
}

