package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.TeamMember;

import java.util.List;

/**
 * Repository interface for TeamMember entity.
 */
@Repository
public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {

    /**
     * Find all active members ordered by display order.
     *
     * @return list of active members
     */
    List<TeamMember> findByActiveTrueOrderByOrderAsc();

    /**
     * Find members by commission ordered by display order.
     *
     * @param commissionId the commission ID
     * @return list of members
     */
    List<TeamMember> findByCommissionIdAndActiveTrueOrderByOrderAsc(Long commissionId);
}

