package uy.supap.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.NewsletterSubscription;

import java.util.Optional;

/**
 * Repository interface for NewsletterSubscription entity.
 */
@Repository
public interface NewsletterSubscriptionRepository extends JpaRepository<NewsletterSubscription, Long> {

    /**
     * Find subscription by email.
     *
     * @param email the email
     * @return Optional containing subscription if found
     */
    Optional<NewsletterSubscription> findByEmail(String email);

    /**
     * Find subscription by confirmation token.
     *
     * @param token the confirmation token
     * @return Optional containing subscription if found
     */
    Optional<NewsletterSubscription> findByConfirmationToken(String token);

    /**
     * Check if email is already subscribed.
     *
     * @param email the email
     * @return true if subscribed, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Find all active subscriptions.
     *
     * @param pageable pagination information
     * @return page of active subscriptions
     */
    Page<NewsletterSubscription> findByStatus(NewsletterSubscription.SubscriptionStatus status, Pageable pageable);
}

