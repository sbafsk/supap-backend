package uy.supap.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.EventRegistration;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for EventRegistration entity.
 */
@Repository
public interface EventRegistrationRepository extends JpaRepository<EventRegistration, Long> {

    /**
     * Find registration by confirmation code.
     *
     * @param confirmationCode the confirmation code
     * @return Optional containing registration if found
     */
    Optional<EventRegistration> findByConfirmationCode(String confirmationCode);

    /**
     * Find all registrations for an event.
     *
     * @param eventId the event ID
     * @param pageable pagination information
     * @return page of registrations
     */
    Page<EventRegistration> findByEventId(Long eventId, Pageable pageable);

    /**
     * Find all registrations for a user.
     *
     * @param userId the user ID
     * @param pageable pagination information
     * @return page of registrations
     */
    Page<EventRegistration> findByUserId(Long userId, Pageable pageable);

    /**
     * Find registration by event and user.
     *
     * @param eventId the event ID
     * @param userId the user ID
     * @return Optional containing registration if found
     */
    Optional<EventRegistration> findByEventIdAndUserId(Long eventId, Long userId);

    /**
     * Find registration by event and email.
     *
     * @param eventId the event ID
     * @param email the email
     * @return Optional containing registration if found
     */
    Optional<EventRegistration> findByEventIdAndEmail(Long eventId, String email);

    /**
     * Count registrations for an event by status.
     *
     * @param eventId the event ID
     * @param status the registration status
     * @return count of registrations
     */
    long countByEventIdAndStatus(Long eventId, EventRegistration.RegistrationStatus status);

    /**
     * Check if user is already registered for an event.
     *
     * @param eventId the event ID
     * @param email the email
     * @return true if already registered, false otherwise
     */
    boolean existsByEventIdAndEmail(Long eventId, String email);
}

