package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EventNotFoundException;
import uy.supap.model.dto.request.EventRequest;
import uy.supap.model.dto.request.EventSpeakerRequest;
import uy.supap.model.dto.response.EventResponse;
import uy.supap.model.entity.Event;
import uy.supap.model.entity.EventSpeaker;
import uy.supap.repository.EventRepository;
import uy.supap.repository.EventSpeakerRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Event service for managing events.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final EventSpeakerRepository eventSpeakerRepository;

    /**
     * Get all published events with pagination.
     *
     * @param pageable pagination information
     * @return page of events
     */
    @Transactional(readOnly = true)
    public Page<EventResponse> getAllPublishedEvents(Pageable pageable) {
        log.debug("Fetching all published events");
        return eventRepository.findByStatus(Event.EventStatus.PUBLISHED, pageable)
                .map(EventResponse::fromEntity);
    }

    /**
     * Get all upcoming published events.
     *
     * @param pageable pagination information
     * @return page of upcoming events
     */
    @Transactional(readOnly = true)
    public Page<EventResponse> getUpcomingEvents(Pageable pageable) {
        log.debug("Fetching upcoming events");
        LocalDateTime now = LocalDateTime.now();
        return eventRepository.findByEventDateAfterAndStatus(
                now,
                Event.EventStatus.PUBLISHED,
                pageable)
                .map(EventResponse::fromEntity);
    }

    /**
     * Get featured events.
     *
     * @param pageable pagination information
     * @return page of featured events
     */
    @Transactional(readOnly = true)
    public Page<EventResponse> getFeaturedEvents(Pageable pageable) {
        log.debug("Fetching featured events");
        return eventRepository.findByFeaturedTrueAndStatus(
                Event.EventStatus.PUBLISHED,
                pageable)
                .map(EventResponse::fromEntity);
    }

    /**
     * Get event by ID (public - only published events).
     *
     * @param id the event ID
     * @return event response
     * @throws EventNotFoundException if event not found or not published
     */
    @Transactional(readOnly = true)
    public EventResponse getEventById(Long id) {
        log.debug("Fetching event by id: {}", id);
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Event not found: {}", id);
                    return new EventNotFoundException("Event not found with id: " + id);
                });

        // Only return published events for public access
        if (event.getStatus() != Event.EventStatus.PUBLISHED) {
            log.warn("Attempt to access non-published event: {}", id);
            throw new EventNotFoundException("Event not found with id: " + id);
        }

        return EventResponse.fromEntity(event);
    }

    /**
     * Get event by ID (admin - any status).
     *
     * @param id the event ID
     * @return event response
     * @throws EventNotFoundException if event not found
     */
    @Transactional(readOnly = true)
    public EventResponse getEventByIdForAdmin(Long id) {
        log.debug("Fetching event by id for admin: {}", id);
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Event not found: {}", id);
                    return new EventNotFoundException("Event not found with id: " + id);
                });

        return EventResponse.fromEntity(event);
    }

    /**
     * Create a new event.
     *
     * @param request event request
     * @return created event response
     */
    @Transactional
    public EventResponse createEvent(EventRequest request) {
        log.info("Creating new event: {}", request.getTitle());

        Event event = Event.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .eventType(request.getEventType())
                .eventDate(request.getEventDate())
                .eventTime(request.getEventTime())
                .locationType(request.getLocationType())
                .location(request.getLocation())
                .meetingUrl(request.getMeetingUrl())
                .capacity(request.getCapacity())
                .pricing(request.getPricing())
                .priceMember(request.getPriceMember() != null ? request.getPriceMember() : BigDecimal.ZERO)
                .priceNonMember(request.getPriceNonMember())
                .priceStudent(request.getPriceStudent())
                .priceInternational(request.getPriceInternational())
                .status(request.getStatus() != null ? request.getStatus() : Event.EventStatus.DRAFT)
                .imageUrl(request.getImageUrl())
                .featured(request.getFeatured() != null ? request.getFeatured() : false)
                .registeredCount(0)
                .speakers(new ArrayList<>())
                .build();

        Event savedEvent = eventRepository.save(event);

        // Add speakers if provided
        if (request.getSpeakers() != null && !request.getSpeakers().isEmpty()) {
            List<EventSpeaker> speakers = request.getSpeakers().stream()
                    .map(speakerRequest -> {
                        EventSpeaker speaker = EventSpeaker.builder()
                                .event(savedEvent)
                                .name(speakerRequest.getName())
                                .title(speakerRequest.getTitle())
                                .bio(speakerRequest.getBio())
                                .photoUrl(speakerRequest.getPhotoUrl())
                                .order(speakerRequest.getOrder() != null ? speakerRequest.getOrder() : 0)
                                .build();
                        return speaker;
                    })
                    .toList();
            savedEvent.getSpeakers().addAll(speakers);
            eventRepository.save(savedEvent);
        }

        log.info("Event created successfully with id: {}", savedEvent.getId());
        return EventResponse.fromEntity(savedEvent);
    }

    /**
     * Update an existing event.
     *
     * @param id the event ID
     * @param request event request
     * @return updated event response
     * @throws EventNotFoundException if event not found
     */
    @Transactional
    public EventResponse updateEvent(Long id, EventRequest request) {
        log.info("Updating event: {}", id);

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Event not found for update: {}", id);
                    return new EventNotFoundException("Event not found with id: " + id);
                });

        // Update basic fields
        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setEventType(request.getEventType());
        event.setEventDate(request.getEventDate());
        event.setEventTime(request.getEventTime());
        event.setLocationType(request.getLocationType());
        event.setLocation(request.getLocation());
        event.setMeetingUrl(request.getMeetingUrl());
        event.setCapacity(request.getCapacity());
        event.setPricing(request.getPricing());
        if (request.getPriceMember() != null) {
            event.setPriceMember(request.getPriceMember());
        }
        event.setPriceNonMember(request.getPriceNonMember());
        event.setPriceStudent(request.getPriceStudent());
        event.setPriceInternational(request.getPriceInternational());
        if (request.getStatus() != null) {
            event.setStatus(request.getStatus());
        }
        event.setImageUrl(request.getImageUrl());
        if (request.getFeatured() != null) {
            event.setFeatured(request.getFeatured());
        }

        // Update speakers
        if (request.getSpeakers() != null) {
            // Remove existing speakers
            eventSpeakerRepository.deleteByEventId(id);
            event.getSpeakers().clear();

            // Add new speakers
            List<EventSpeaker> speakers = request.getSpeakers().stream()
                    .map(speakerRequest -> {
                        EventSpeaker speaker = EventSpeaker.builder()
                                .event(event)
                                .name(speakerRequest.getName())
                                .title(speakerRequest.getTitle())
                                .bio(speakerRequest.getBio())
                                .photoUrl(speakerRequest.getPhotoUrl())
                                .order(speakerRequest.getOrder() != null ? speakerRequest.getOrder() : 0)
                                .build();
                        return speaker;
                    })
                    .toList();
            event.getSpeakers().addAll(speakers);
        }

        Event updatedEvent = eventRepository.save(event);
        log.info("Event updated successfully: {}", id);

        return EventResponse.fromEntity(updatedEvent);
    }

    /**
     * Delete an event.
     *
     * @param id the event ID
     * @throws EventNotFoundException if event not found
     */
    @Transactional
    public void deleteEvent(Long id) {
        log.info("Deleting event: {}", id);

        if (!eventRepository.existsById(id)) {
            log.warn("Event not found for deletion: {}", id);
            throw new EventNotFoundException("Event not found with id: " + id);
        }

        eventRepository.deleteById(id);
        log.info("Event deleted successfully: {}", id);
    }

    /**
     * Get events by type.
     *
     * @param eventType the event type
     * @param pageable pagination information
     * @return page of events
     */
    @Transactional(readOnly = true)
    public Page<EventResponse> getEventsByType(Event.EventType eventType, Pageable pageable) {
        log.debug("Fetching events by type: {}", eventType);
        return eventRepository.findByEventTypeAndStatus(
                eventType,
                Event.EventStatus.PUBLISHED,
                pageable)
                .map(EventResponse::fromEntity);
    }

    /**
     * Search events by title.
     *
     * @param title search term
     * @param pageable pagination information
     * @return page of matching events
     */
    @Transactional(readOnly = true)
    public Page<EventResponse> searchEvents(String title, Pageable pageable) {
        log.debug("Searching events by title: {}", title);
        return eventRepository.searchByTitle(
                title,
                Event.EventStatus.PUBLISHED,
                pageable)
                .map(EventResponse::fromEntity);
    }
}

