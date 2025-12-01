package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Event entity representing SUPAP events.
 * 
 * Supports different event types: CONVERSATORIO, TALLER, SEMINARIO, CONFERENCIA
 */
@Entity
@Table(name = "events", indexes = {
    @Index(name = "idx_events_date", columnList = "event_date"),
    @Index(name = "idx_events_status", columnList = "status"),
    @Index(name = "idx_events_type", columnList = "event_type"),
    @Index(name = "idx_events_featured", columnList = "featured")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false, length = 50)
    private EventType eventType;

    @Column(name = "event_date", nullable = false)
    private LocalDateTime eventDate;

    @Column(name = "event_time", length = 50)
    private String eventTime; // e.g., "10:00 - 13:00"

    @Enumerated(EnumType.STRING)
    @Column(name = "location_type", nullable = false, length = 20)
    private LocationType locationType;

    @Column(length = 255)
    private String location;

    @Column(name = "meeting_url", length = 500)
    private String meetingUrl; // For virtual events

    @Column
    private Integer capacity;

    @Column(name = "registered_count")
    @Builder.Default
    private Integer registeredCount = 0;

    @Column(columnDefinition = "TEXT")
    private String pricing; // JSON or structured text

    // Pricing structure
    @Column(name = "price_member", precision = 10, scale = 2)
    @Builder.Default
    private BigDecimal priceMember = BigDecimal.ZERO;

    @Column(name = "price_non_member", precision = 10, scale = 2)
    private BigDecimal priceNonMember;

    @Column(name = "price_student", precision = 10, scale = 2)
    private BigDecimal priceStudent;

    @Column(name = "price_international", precision = 10, scale = 2)
    private BigDecimal priceInternational;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private EventStatus status = EventStatus.DRAFT;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<EventSpeaker> speakers = new ArrayList<>();

    @OneToMany(mappedBy = "event")
    @Builder.Default
    private List<EventRegistration> registrations = new ArrayList<>();

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(nullable = false)
    @Builder.Default
    private Boolean featured = false;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Event types for SUPAP.
     */
    public enum EventType {
        CONVERSATORIO,
        TALLER,
        SEMINARIO,
        CONFERENCIA
    }

    /**
     * Location types for events.
     */
    public enum LocationType {
        VIRTUAL,
        PRESENCIAL,
        HIBRIDO
    }

    /**
     * Event status.
     */
    public enum EventStatus {
        DRAFT,
        PUBLISHED,
        CANCELLED,
        COMPLETED
    }

    /**
     * Check if event has available capacity.
     *
     * @return true if has capacity, false otherwise
     */
    public boolean hasCapacity() {
        return capacity == null || registeredCount < capacity;
    }

    /**
     * Increment registered count.
     */
    public void incrementRegisteredCount() {
        this.registeredCount++;
    }

    /**
     * Decrement registered count.
     */
    public void decrementRegisteredCount() {
        if (this.registeredCount > 0) {
            this.registeredCount--;
        }
    }
}

