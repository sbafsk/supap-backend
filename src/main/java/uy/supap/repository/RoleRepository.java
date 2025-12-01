package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Role;

import java.util.Optional;

/**
 * Repository interface for Role entity.
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Find role by name.
     *
     * @param name the role name
     * @return Optional containing role if found
     */
    Optional<Role> findByName(Role.RoleName name);

    /**
     * Check if a role exists with the given name.
     *
     * @param name the role name to check
     * @return true if role exists, false otherwise
     */
    boolean existsByName(Role.RoleName name);
}

