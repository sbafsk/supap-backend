package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EventNotFoundException;
import uy.supap.exception.EventRegistrationException;
import uy.supap.model.dto.request.EventRegistrationRequest;
import uy.supap.model.dto.response.EventRegistrationResponse;
import uy.supap.model.entity.Event;
import uy.supap.model.entity.EventRegistration;
import uy.supap.model.entity.User;
import uy.supap.repository.EventRegistrationRepository;
import uy.supap.repository.EventRepository;
import uy.supap.repository.UserRepository;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Event registration service.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EventRegistrationService {

    private final EventRegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    /**
     * Register for an event.
     *
     * @param eventId the event ID
     * @param request registration request
     * @return registration response
     * @throws EventNotFoundException if event not found
     * @throws EventRegistrationException if registration fails
     */
    @Transactional
    public EventRegistrationResponse registerForEvent(Long eventId, EventRegistrationRequest request) {
        log.info("Registering user {} for event {}", request.getEmail(), eventId);

        // Find event
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> {
                    log.warn("Event not found for registration: {}", eventId);
                    return new EventNotFoundException("Event not found with id: " + eventId);
                });

        // Check if event is published
        if (event.getStatus() != Event.EventStatus.PUBLISHED) {
            log.warn("Attempt to register for non-published event: {}", eventId);
            throw new EventRegistrationException("Event is not available for registration");
        }

        // Check capacity
        if (!event.hasCapacity()) {
            log.warn("Event {} is at full capacity", eventId);
            throw new EventRegistrationException("Event is at full capacity");
        }

        // Check if already registered
        if (registrationRepository.existsByEventIdAndEmail(eventId, request.getEmail())) {
            log.warn("User {} already registered for event {}", request.getEmail(), eventId);
            throw new EventRegistrationException("You are already registered for this event");
        }

        // Get current user if authenticated
        User user = null;
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.isAuthenticated() && !authentication.getName().equals("anonymousUser")) {
                user = userRepository.findByEmail(authentication.getName()).orElse(null);
            }
        } catch (Exception e) {
            log.debug("No authenticated user, creating guest registration");
        }

        // Calculate price based on registration type
        BigDecimal amountPaid = calculatePrice(event, request.getRegistrationType());

        // Create registration
        EventRegistration registration = EventRegistration.builder()
                .event(event)
                .user(user)
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phone(request.getPhone())
                .registrationType(request.getRegistrationType())
                .amountPaid(amountPaid)
                .status(EventRegistration.RegistrationStatus.PENDING)
                .confirmationCode(generateConfirmationCode())
                .build();

        EventRegistration savedRegistration = registrationRepository.save(registration);

        // Update event registered count
        event.incrementRegisteredCount();
        eventRepository.save(event);

        log.info("Registration created successfully with confirmation code: {}", savedRegistration.getConfirmationCode());
        return EventRegistrationResponse.fromEntity(savedRegistration);
    }

    /**
     * Calculate price based on registration type.
     *
     * @param event the event
     * @param registrationType the registration type
     * @return calculated price
     */
    private BigDecimal calculatePrice(Event event, EventRegistration.RegistrationType registrationType) {
        return switch (registrationType) {
            case MEMBER -> event.getPriceMember() != null ? event.getPriceMember() : BigDecimal.ZERO;
            case NON_MEMBER -> event.getPriceNonMember() != null ? event.getPriceNonMember() : BigDecimal.ZERO;
            case STUDENT -> event.getPriceStudent() != null ? event.getPriceStudent() : BigDecimal.ZERO;
            case INTERNATIONAL -> event.getPriceInternational() != null ? event.getPriceInternational() : BigDecimal.ZERO;
        };
    }

    /**
     * Generate unique confirmation code.
     *
     * @return confirmation code
     */
    private String generateConfirmationCode() {
        return "EVT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    /**
     * Get user's registrations.
     *
     * @param pageable pagination information
     * @return page of registrations
     */
    @Transactional(readOnly = true)
    public Page<EventRegistrationResponse> getMyRegistrations(Pageable pageable) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return registrationRepository.findByUserId(user.getId(), pageable)
                .map(EventRegistrationResponse::fromEntity);
    }

    /**
     * Get all registrations for an event (admin only).
     *
     * @param eventId the event ID
     * @param pageable pagination information
     * @return page of registrations
     */
    @Transactional(readOnly = true)
    public Page<EventRegistrationResponse> getEventRegistrations(Long eventId, Pageable pageable) {
        return registrationRepository.findByEventId(eventId, pageable)
                .map(EventRegistrationResponse::fromEntity);
    }

    /**
     * Cancel a registration.
     *
     * @param registrationId the registration ID
     * @return updated registration response
     */
    @Transactional
    public EventRegistrationResponse cancelRegistration(Long registrationId) {
        log.info("Cancelling registration: {}", registrationId);

        EventRegistration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> {
                    log.warn("Registration not found: {}", registrationId);
                    return new EventRegistrationException("Registration not found");
                });

        // Check if user owns this registration
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        if (!registration.getEmail().equals(email)) {
            log.warn("User {} attempted to cancel registration owned by {}", email, registration.getEmail());
            throw new EventRegistrationException("You are not authorized to cancel this registration");
        }

        if (registration.getStatus() == EventRegistration.RegistrationStatus.CANCELLED) {
            throw new EventRegistrationException("Registration is already cancelled");
        }

        registration.setStatus(EventRegistration.RegistrationStatus.CANCELLED);

        // Decrement event registered count
        Event event = registration.getEvent();
        event.decrementRegisteredCount();
        eventRepository.save(event);

        EventRegistration updatedRegistration = registrationRepository.save(registration);
        log.info("Registration cancelled successfully: {}", registrationId);

        return EventRegistrationResponse.fromEntity(updatedRegistration);
    }
}

