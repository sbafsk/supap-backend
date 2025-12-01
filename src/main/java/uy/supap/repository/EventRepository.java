package uy.supap.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Event;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Event entity.
 */
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    /**
     * Find all published events.
     *
     * @param pageable pagination information
     * @return page of published events
     */
    Page<Event> findByStatus(Event.EventStatus status, Pageable pageable);

    /**
     * Find all upcoming events (eventDate in the future).
     *
     * @param now current date time
     * @param pageable pagination information
     * @return page of upcoming events
     */
    Page<Event> findByEventDateAfterAndStatus(
            LocalDateTime now,
            Event.EventStatus status,
            Pageable pageable);

    /**
     * Find all featured events.
     *
     * @param status event status
     * @param pageable pagination information
     * @return page of featured events
     */
    Page<Event> findByFeaturedTrueAndStatus(
            Event.EventStatus status,
            Pageable pageable);

    /**
     * Find events by type.
     *
     * @param eventType event type
     * @param pageable pagination information
     * @return page of events
     */
    Page<Event> findByEventTypeAndStatus(
            Event.EventType eventType,
            Event.EventStatus status,
            Pageable pageable);

    /**
     * Find events by location type.
     *
     * @param locationType location type
     * @param pageable pagination information
     * @return page of events
     */
    Page<Event> findByLocationTypeAndStatus(
            Event.LocationType locationType,
            Event.EventStatus status,
            Pageable pageable);

    /**
     * Search events by title (case-insensitive).
     *
     * @param title search term
     * @param pageable pagination information
     * @return page of matching events
     */
    @Query("SELECT e FROM Event e WHERE LOWER(e.title) LIKE LOWER(CONCAT('%', :title, '%')) AND e.status = :status")
    Page<Event> searchByTitle(@Param("title") String title, @Param("status") Event.EventStatus status, Pageable pageable);

    /**
     * Find all upcoming published events ordered by date.
     *
     * @param now current date time
     * @return list of upcoming events
     */
    @Query("SELECT e FROM Event e WHERE e.eventDate >= :now AND e.status = 'PUBLISHED' ORDER BY e.eventDate ASC")
    List<Event> findUpcomingPublishedEvents(@Param("now") LocalDateTime now);
}

