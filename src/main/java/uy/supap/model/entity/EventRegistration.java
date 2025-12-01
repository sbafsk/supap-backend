package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * EventRegistration entity representing user registrations for events.
 * 
 * Supports both authenticated users and guest registrations.
 */
@Entity
@Table(name = "event_registrations", indexes = {
    @Index(name = "idx_registrations_event", columnList = "event_id"),
    @Index(name = "idx_registrations_user", columnList = "user_id"),
    @Index(name = "idx_registrations_status", columnList = "status"),
    @Index(name = "idx_registrations_email", columnList = "email")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user; // Nullable for guest registrations

    @Column(nullable = false, length = 255)
    private String email;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "registration_type", nullable = false, length = 20)
    private RegistrationType registrationType;

    @Column(name = "amount_paid", precision = 10, scale = 2)
    private BigDecimal amountPaid;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private RegistrationStatus status = RegistrationStatus.PENDING;

    @Column(name = "confirmation_code", unique = true, length = 50)
    private String confirmationCode;

    @CreationTimestamp
    @Column(name = "registered_at", nullable = false, updatable = false)
    private LocalDateTime registeredAt;

    /**
     * Registration types for pricing.
     */
    public enum RegistrationType {
        MEMBER,
        NON_MEMBER,
        STUDENT,
        INTERNATIONAL
    }

    /**
     * Registration status.
     */
    public enum RegistrationStatus {
        PENDING,
        CONFIRMED,
        CANCELLED,
        ATTENDED
    }
}

