package uy.supap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.EventSpeaker;

import java.util.List;

/**
 * Repository interface for EventSpeaker entity.
 */
@Repository
public interface EventSpeakerRepository extends JpaRepository<EventSpeaker, Long> {

    /**
     * Find all speakers for an event, ordered by display order.
     *
     * @param eventId the event ID
     * @return list of speakers
     */
    List<EventSpeaker> findByEventIdOrderByOrderAsc(Long eventId);

    /**
     * Delete all speakers for an event.
     *
     * @param eventId the event ID
     */
    void deleteByEventId(Long eventId);
}

