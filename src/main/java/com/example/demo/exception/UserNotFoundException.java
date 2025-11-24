package com.example.demo.exception;

/**
 * Exception thrown when a user is not found.
 *
 * This is a custom runtime exception that can be handled
 * by the global exception handler to return appropriate
 * HTTP status codes (404 Not Found).
 */
public class UserNotFoundException extends RuntimeException {

    /**
     * Constructs a new UserNotFoundException with the specified message.
     *
     * @param message the detail message
     */
    public UserNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructs a new UserNotFoundException for a specific user ID.
     *
     * @param id the user ID that was not found
     */
    public UserNotFoundException(Long id) {
        super("User not found with id: " + id);
    }

    /**
     * Constructs a new UserNotFoundException with message and cause.
     *
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public UserNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
