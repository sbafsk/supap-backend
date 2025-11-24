package com.example.demo.controller;

import com.example.demo.model.entity.User;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for user management.
 *
 * This controller demonstrates Spring Boot REST API best practices:
 * - RESTful URL structure
 * - Proper HTTP methods (GET, POST, PUT, DELETE)
 * - Appropriate HTTP status codes
 * - Request/response handling
 * - Constructor injection
 *
 * Base path: /api/v1/users
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Get all users.
     *
     * GET /api/v1/users
     *
     * @return list of all users
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        log.debug("REST request to get all users");
        List<User> users = userService.findAll();
        return ResponseEntity.ok(users);
    }

    /**
     * Get user by ID.
     *
     * GET /api/v1/users/{id}
     *
     * @param id the user ID
     * @return the user if found, 404 otherwise
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        log.debug("REST request to get user by id: {}", id);
        return userService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get user by email.
     *
     * GET /api/v1/users/email/{email}
     *
     * @param email the user email
     * @return the user if found, 404 otherwise
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        log.debug("REST request to get user by email: {}", email);
        return userService.findByEmail(email)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get all active users.
     *
     * GET /api/v1/users/active
     *
     * @return list of active users
     */
    @GetMapping("/active")
    public ResponseEntity<List<User>> getActiveUsers() {
        log.debug("REST request to get active users");
        List<User> users = userService.findActiveUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * Get active user count.
     *
     * GET /api/v1/users/count/active
     *
     * @return count of active users
     */
    @GetMapping("/count/active")
    public ResponseEntity<Long> getActiveUserCount() {
        log.debug("REST request to get active user count");
        long count = userService.getActiveUserCount();
        return ResponseEntity.ok(count);
    }

    /**
     * Create a new user.
     *
     * POST /api/v1/users
     *
     * @param user the user to create
     * @return the created user with 201 status
     */
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        log.debug("REST request to create user: {}", user.getEmail());
        User createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    /**
     * Update an existing user.
     *
     * PUT /api/v1/users/{id}
     *
     * @param id the user ID
     * @param user the updated user details
     * @return the updated user
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        log.debug("REST request to update user: {}", id);
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    /**
     * Delete a user.
     *
     * DELETE /api/v1/users/{id}
     *
     * @param id the user ID
     * @return 204 No Content on success
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long id) {
        log.debug("REST request to delete user: {}", id);
        userService.deleteUser(id);
    }
}
