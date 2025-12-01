package uy.supap.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uy.supap.model.dto.request.EventRegistrationRequest;
import uy.supap.model.dto.response.EventRegistrationResponse;
import uy.supap.service.EventRegistrationService;

/**
 * Event registration controller.
 * 
 * Handles event registrations for users.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Tag(name = "Event Registrations", description = "Event registration endpoints")
public class EventRegistrationController {

    private final EventRegistrationService registrationService;

    @PostMapping("/{eventId}/register")
    @Operation(summary = "Register for event", description = "Registers a user for an event (public)")
    public ResponseEntity<EventRegistrationResponse> registerForEvent(
            @PathVariable Long eventId,
            @Valid @RequestBody EventRegistrationRequest request) {
        log.info("Registration request for event: {}", eventId);
        EventRegistrationResponse registration = registrationService.registerForEvent(eventId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(registration);
    }

    @GetMapping("/registrations/my")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get my registrations", description = "Returns current user's event registrations")
    public ResponseEntity<Page<EventRegistrationResponse>> getMyRegistrations(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(registrationService.getMyRegistrations(pageable));
    }

    @GetMapping("/{eventId}/registrations")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get event registrations", description = "Returns all registrations for an event (Admin only)")
    public ResponseEntity<Page<EventRegistrationResponse>> getEventRegistrations(
            @PathVariable Long eventId,
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(registrationService.getEventRegistrations(eventId, pageable));
    }

    @PostMapping("/registrations/{registrationId}/cancel")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Cancel registration", description = "Cancels an event registration")
    public ResponseEntity<EventRegistrationResponse> cancelRegistration(
            @PathVariable Long registrationId) {
        log.info("Cancelling registration: {}", registrationId);
        EventRegistrationResponse registration = registrationService.cancelRegistration(registrationId);
        return ResponseEntity.ok(registration);
    }
}

