package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Service;

import java.util.List;

/**
 * Repository interface for Service entity.
 */
@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {

    /**
     * Find all active services ordered by display order.
     *
     * @return list of active services
     */
    List<Service> findByActiveTrueOrderByOrderAsc();
}

