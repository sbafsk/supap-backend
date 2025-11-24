package com.example.demo.service;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.exception.EmailAlreadyExistsException;
import com.example.demo.model.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service class for User business logic.
 *
 * This service demonstrates Spring Boot best practices:
 * - Constructor injection with @RequiredArgsConstructor
 * - Transaction management with @Transactional
 * - Logging with @Slf4j
 * - Read-only transactions for query methods
 * - Proper exception handling
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    /**
     * Find all users.
     *
     * @return list of all users
     */
    @Transactional(readOnly = true)
    public List<User> findAll() {
        log.debug("Finding all users");
        return userRepository.findAll();
    }

    /**
     * Find user by ID.
     *
     * @param id the user ID
     * @return Optional containing user if found
     */
    @Transactional(readOnly = true)
    public Optional<User> findById(Long id) {
        log.debug("Finding user by id: {}", id);
        return userRepository.findById(id);
    }

    /**
     * Find user by email.
     *
     * @param email the user email
     * @return Optional containing user if found
     */
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        log.debug("Finding user by email: {}", email);
        return userRepository.findByEmail(email);
    }

    /**
     * Create a new user.
     *
     * @param user the user to create
     * @return the created user
     * @throws EmailAlreadyExistsException if email already exists
     */
    @Transactional
    public User createUser(User user) {
        log.info("Creating new user: {}", user.getEmail());

        // Validate email uniqueness
        if (userRepository.existsByEmail(user.getEmail())) {
            log.warn("Attempt to create user with existing email: {}", user.getEmail());
            throw new EmailAlreadyExistsException("Email already exists: " + user.getEmail());
        }

        User savedUser = userRepository.save(user);
        log.info("User created successfully with id: {}", savedUser.getId());

        return savedUser;
    }

    /**
     * Update an existing user.
     *
     * @param id the user ID
     * @param userDetails the updated user details
     * @return the updated user
     * @throws UserNotFoundException if user not found
     * @throws EmailAlreadyExistsException if email already exists for another user
     */
    @Transactional
    public User updateUser(Long id, User userDetails) {
        log.info("Updating user: {}", id);

        User user = userRepository.findById(id)
            .orElseThrow(() -> {
                log.error("User not found for update: {}", id);
                return new UserNotFoundException("User not found with id: " + id);
            });

        // Validate email uniqueness if email is being changed
        if (!user.getEmail().equals(userDetails.getEmail())) {
            if (userRepository.existsByEmail(userDetails.getEmail())) {
                log.warn("Attempt to update user with existing email: {}", userDetails.getEmail());
                throw new EmailAlreadyExistsException("Email already exists: " + userDetails.getEmail());
            }
        }

        // Update fields
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setActive(userDetails.getActive());

        User updatedUser = userRepository.save(user);
        log.info("User updated successfully: {}", id);

        return updatedUser;
    }

    /**
     * Delete a user by ID.
     *
     * @param id the user ID
     * @throws UserNotFoundException if user not found
     */
    @Transactional
    public void deleteUser(Long id) {
        log.info("Deleting user: {}", id);

        if (!userRepository.existsById(id)) {
            log.error("User not found for deletion: {}", id);
            throw new UserNotFoundException("User not found with id: " + id);
        }

        userRepository.deleteById(id);
        log.info("User deleted successfully: {}", id);
    }

    /**
     * Get count of active users.
     *
     * @return number of active users
     */
    @Transactional(readOnly = true)
    public long getActiveUserCount() {
        log.debug("Counting active users");
        return userRepository.countByActiveTrue();
    }

    /**
     * Find all active users.
     *
     * @return list of active users
     */
    @Transactional(readOnly = true)
    public List<User> findActiveUsers() {
        log.debug("Finding all active users");
        return userRepository.findByActiveTrue();
    }
}
