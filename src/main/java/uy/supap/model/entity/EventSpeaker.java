package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * EventSpeaker entity representing speakers for events.
 */
@Entity
@Table(name = "event_speakers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventSpeaker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 50)
    private String title; // e.g., "Lic.", "Dr."

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(name = "photo_url", length = 500)
    private String photoUrl;

    @Column(name = "display_order")
    @Builder.Default
    private Integer order = 0;
}

