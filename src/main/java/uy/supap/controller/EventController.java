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
import uy.supap.model.dto.request.EventRequest;
import uy.supap.model.dto.response.EventResponse;
import uy.supap.model.entity.Event;
import uy.supap.service.EventService;

/**
 * Event controller.
 * 
 * Handles event CRUD operations and public event listings.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Tag(name = "Events", description = "Event management endpoints")
public class EventController {

    private final EventService eventService;

    @GetMapping
    @Operation(summary = "Get all published events", description = "Returns paginated list of published events")
    public ResponseEntity<Page<EventResponse>> getAllEvents(
            @PageableDefault(size = 10) Pageable pageable,
            @RequestParam(required = false) Event.EventType type,
            @RequestParam(required = false) Boolean upcoming,
            @RequestParam(required = false) Boolean featured,
            @RequestParam(required = false) String search) {

        if (search != null && !search.isEmpty()) {
            return ResponseEntity.ok(eventService.searchEvents(search, pageable));
        }

        if (Boolean.TRUE.equals(featured)) {
            return ResponseEntity.ok(eventService.getFeaturedEvents(pageable));
        }

        if (Boolean.TRUE.equals(upcoming)) {
            return ResponseEntity.ok(eventService.getUpcomingEvents(pageable));
        }

        if (type != null) {
            return ResponseEntity.ok(eventService.getEventsByType(type, pageable));
        }

        return ResponseEntity.ok(eventService.getAllPublishedEvents(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get event by ID", description = "Returns event details (only published events)")
    public ResponseEntity<EventResponse> getEventById(@PathVariable Long id) {
        EventResponse event = eventService.getEventById(id);
        return ResponseEntity.ok(event);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create event", description = "Creates a new event (Admin only)")
    public ResponseEntity<EventResponse> createEvent(@Valid @RequestBody EventRequest request) {
        log.info("Creating event: {}", request.getTitle());
        EventResponse event = eventService.createEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update event", description = "Updates an existing event (Admin only)")
    public ResponseEntity<EventResponse> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody EventRequest request) {
        log.info("Updating event: {}", id);
        EventResponse event = eventService.updateEvent(id, request);
        return ResponseEntity.ok(event);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete event", description = "Deletes an event (Admin only)")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        log.info("Deleting event: {}", id);
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/admin/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get event by ID (Admin)", description = "Returns event details including drafts (Admin only)")
    public ResponseEntity<EventResponse> getEventByIdForAdmin(@PathVariable Long id) {
        EventResponse event = eventService.getEventByIdForAdmin(id);
        return ResponseEntity.ok(event);
    }
}

