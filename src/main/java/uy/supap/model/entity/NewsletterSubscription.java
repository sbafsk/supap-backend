package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * NewsletterSubscription entity for newsletter subscriptions.
 */
@Entity
@Table(name = "newsletter_subscriptions", indexes = {
    @Index(name = "idx_subscriptions_email", columnList = "email"),
    @Index(name = "idx_subscriptions_status", columnList = "status"),
    @Index(name = "idx_subscriptions_token", columnList = "confirmation_token")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewsletterSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 255)
    private String email;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private SubscriptionStatus status = SubscriptionStatus.PENDING;

    @CreationTimestamp
    @Column(name = "subscribed_at", nullable = false, updatable = false)
    private LocalDateTime subscribedAt;

    @Column(name = "unsubscribed_at")
    private LocalDateTime unsubscribedAt;

    @Column(name = "confirmation_token", unique = true, length = 100)
    private String confirmationToken;

    @Column(nullable = false)
    @Builder.Default
    private Boolean confirmed = false;

    /**
     * Subscription status enum.
     */
    public enum SubscriptionStatus {
        PENDING,
        ACTIVE,
        UNSUBSCRIBED
    }

    /**
     * Generate confirmation token.
     */
    public void generateConfirmationToken() {
        this.confirmationToken = UUID.randomUUID().toString();
    }
}

