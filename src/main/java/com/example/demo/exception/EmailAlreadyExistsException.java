package com.example.demo.exception;

/**
 * Exception thrown when attempting to create a user with an email that already exists.
 *
 * This is a custom runtime exception that can be handled
 * by the global exception handler to return appropriate
 * HTTP status codes (400 Bad Request or 409 Conflict).
 */
public class EmailAlreadyExistsException extends RuntimeException {

    /**
     * Constructs a new EmailAlreadyExistsException with the specified message.
     *
     * @param message the detail message
     */
    public EmailAlreadyExistsException(String message) {
        super(message);
    }

    /**
     * Constructs a new EmailAlreadyExistsException for a specific email.
     *
     * @param email the email that already exists
     */
    public static EmailAlreadyExistsException forEmail(String email) {
        return new EmailAlreadyExistsException("User with email already exists: " + email);
    }

    /**
     * Constructs a new EmailAlreadyExistsException with message and cause.
     *
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public EmailAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
