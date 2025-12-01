package uy.supap.exception;

/**
 * Exception thrown when event registration fails.
 */
public class EventRegistrationException extends RuntimeException {

    public EventRegistrationException(String message) {
        super(message);
    }
}

