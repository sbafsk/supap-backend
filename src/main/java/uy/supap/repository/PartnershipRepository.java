package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Partnership;

import java.util.List;

/**
 * Repository interface for Partnership entity.
 */
@Repository
public interface PartnershipRepository extends JpaRepository<Partnership, Long> {

    /**
     * Find all active partnerships ordered by display order.
     *
     * @return list of active partnerships
     */
    List<Partnership> findByActiveTrueOrderByOrderAsc();

    /**
     * Find partnerships by category ordered by display order.
     *
     * @param category the partnership category
     * @return list of partnerships
     */
    List<Partnership> findByCategoryAndActiveTrueOrderByOrderAsc(Partnership.PartnershipCategory category);
}

