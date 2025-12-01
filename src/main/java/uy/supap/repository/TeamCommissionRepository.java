package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.TeamCommission;

import java.util.List;

/**
 * Repository interface for TeamCommission entity.
 */
@Repository
public interface TeamCommissionRepository extends JpaRepository<TeamCommission, Long> {

    /**
     * Find all active commissions ordered by display order.
     *
     * @return list of active commissions
     */
    List<TeamCommission> findByActiveTrueOrderByOrderAsc();
}

