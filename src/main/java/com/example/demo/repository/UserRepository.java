package com.example.demo.repository;

import com.example.demo.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for User entity.
 *
 * This interface extends JpaRepository which provides:
 * - Basic CRUD operations
 * - Pagination and sorting
 * - Custom query methods
 *
 * Spring Data JPA automatically implements this interface.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find user by email address.
     *
     * @param email the email to search for
     * @return Optional containing user if found
     */
    Optional<User> findByEmail(String email);

    /**
     * Find all active users.
     *
     * @return list of active users
     */
    List<User> findByActiveTrue();

    /**
     * Find users created after a specific date.
     *
     * @param date the date to search from
     * @return list of users created after the date
     */
    @Query("SELECT u FROM User u WHERE u.createdAt > :date ORDER BY u.createdAt DESC")
    List<User> findRecentUsers(@Param("date") LocalDateTime date);

    /**
     * Check if a user exists with the given email.
     *
     * @param email the email to check
     * @return true if user exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Count active users.
     *
     * @return number of active users
     */
    long countByActiveTrue();
}
