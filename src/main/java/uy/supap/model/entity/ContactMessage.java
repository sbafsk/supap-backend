package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * ContactMessage entity for contact form submissions.
 */
@Entity
@Table(name = "contact_messages", indexes = {
    @Index(name = "idx_messages_status", columnList = "status"),
    @Index(name = "idx_messages_email", columnList = "email"),
    @Index(name = "idx_messages_created", columnList = "created_at")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(length = 20)
    private String phone;

    @Column(length = 255)
    private String subject;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private MessageStatus status = MessageStatus.NEW;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "responded_at")
    private LocalDateTime respondedAt;

    @Column(name = "response_notes", columnDefinition = "TEXT")
    private String responseNotes;

    /**
     * Message status enum.
     */
    public enum MessageStatus {
        NEW,
        READ,
        RESPONDED,
        ARCHIVED
    }
}

