package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EmailAlreadyExistsException;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.NewsletterSubscriptionRequest;
import uy.supap.model.dto.response.NewsletterSubscriptionResponse;
import uy.supap.model.entity.NewsletterSubscription;
import uy.supap.repository.NewsletterSubscriptionRepository;

import java.time.LocalDateTime;

/**
 * Service for managing newsletter subscriptions.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class NewsletterService {

    private final NewsletterSubscriptionRepository subscriptionRepository;

    @Transactional
    public NewsletterSubscriptionResponse subscribe(NewsletterSubscriptionRequest request) {
        log.info("Newsletter subscription request for email: {}", request.getEmail());

        // Check if already subscribed
        if (subscriptionRepository.existsByEmail(request.getEmail())) {
            NewsletterSubscription existing = subscriptionRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("Subscription exists but not found"));

            // If already active, return existing
            if (existing.getStatus() == NewsletterSubscription.SubscriptionStatus.ACTIVE) {
                log.warn("Email {} is already subscribed", request.getEmail());
                throw new EmailAlreadyExistsException("Email is already subscribed to the newsletter");
            }

            // If unsubscribed, reactivate
            existing.setStatus(NewsletterSubscription.SubscriptionStatus.PENDING);
            existing.setConfirmed(false);
            existing.generateConfirmationToken();
            existing.setFirstName(request.getFirstName());
            existing.setLastName(request.getLastName());
            NewsletterSubscription updated = subscriptionRepository.save(existing);
            log.info("Subscription reactivated for email: {}", request.getEmail());
            return NewsletterSubscriptionResponse.fromEntity(updated);
        }

        // Create new subscription
        NewsletterSubscription subscription = NewsletterSubscription.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .status(NewsletterSubscription.SubscriptionStatus.PENDING)
                .confirmed(false)
                .build();
        subscription.generateConfirmationToken();

        NewsletterSubscription savedSubscription = subscriptionRepository.save(subscription);
        log.info("Subscription created successfully with id: {}", savedSubscription.getId());
        return NewsletterSubscriptionResponse.fromEntity(savedSubscription);
    }

    @Transactional
    public NewsletterSubscriptionResponse confirmSubscription(String token) {
        log.info("Confirming subscription with token: {}", token);
        NewsletterSubscription subscription = subscriptionRepository.findByConfirmationToken(token)
                .orElseThrow(() -> {
                    log.warn("Invalid confirmation token: {}", token);
                    return new ResourceNotFoundException("Invalid confirmation token");
                });

        subscription.setConfirmed(true);
        subscription.setStatus(NewsletterSubscription.SubscriptionStatus.ACTIVE);
        NewsletterSubscription confirmed = subscriptionRepository.save(subscription);
        log.info("Subscription confirmed for email: {}", subscription.getEmail());
        return NewsletterSubscriptionResponse.fromEntity(confirmed);
    }

    @Transactional
    public void unsubscribe(String email) {
        log.info("Unsubscribing email: {}", email);
        NewsletterSubscription subscription = subscriptionRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("Subscription not found for email: {}", email);
                    return new ResourceNotFoundException("Subscription not found for email: " + email);
                });

        subscription.setStatus(NewsletterSubscription.SubscriptionStatus.UNSUBSCRIBED);
        subscription.setUnsubscribedAt(LocalDateTime.now());
        subscriptionRepository.save(subscription);
        log.info("Email {} unsubscribed successfully", email);
    }

    @Transactional(readOnly = true)
    public Page<NewsletterSubscriptionResponse> getAllSubscriptions(Pageable pageable) {
        return subscriptionRepository.findAll(pageable)
                .map(NewsletterSubscriptionResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public Page<NewsletterSubscriptionResponse> getSubscriptionsByStatus(
            NewsletterSubscription.SubscriptionStatus status,
            Pageable pageable) {
        return subscriptionRepository.findByStatus(status, pageable)
                .map(NewsletterSubscriptionResponse::fromEntity);
    }
}

