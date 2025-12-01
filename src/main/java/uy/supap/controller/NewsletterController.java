package uy.supap.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uy.supap.model.dto.request.NewsletterSubscriptionRequest;
import uy.supap.model.dto.response.NewsletterSubscriptionResponse;
import uy.supap.model.entity.NewsletterSubscription;
import uy.supap.service.NewsletterService;

/**
 * Newsletter controller.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/newsletter")
@RequiredArgsConstructor
@Tag(name = "Newsletter", description = "Newsletter subscription endpoints")
public class NewsletterController {

    private final NewsletterService newsletterService;

    @PostMapping("/subscribe")
    @Operation(summary = "Subscribe to newsletter", description = "Subscribes an email to the newsletter (public)")
    public ResponseEntity<NewsletterSubscriptionResponse> subscribe(@Valid @RequestBody NewsletterSubscriptionRequest request) {
        NewsletterSubscriptionResponse subscription = newsletterService.subscribe(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(subscription);
    }

    @GetMapping("/confirm/{token}")
    @Operation(summary = "Confirm subscription", description = "Confirms newsletter subscription via token (public)")
    public ResponseEntity<NewsletterSubscriptionResponse> confirmSubscription(@PathVariable String token) {
        NewsletterSubscriptionResponse subscription = newsletterService.confirmSubscription(token);
        return ResponseEntity.ok(subscription);
    }

    @PostMapping("/unsubscribe")
    @Operation(summary = "Unsubscribe from newsletter", description = "Unsubscribes an email from the newsletter (public)")
    public ResponseEntity<Void> unsubscribe(@RequestParam String email) {
        newsletterService.unsubscribe(email);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/subscriptions")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all subscriptions", description = "Returns paginated list of subscriptions (Admin only)")
    public ResponseEntity<Page<NewsletterSubscriptionResponse>> getAllSubscriptions(
            @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) NewsletterSubscription.SubscriptionStatus status) {
        if (status != null) {
            return ResponseEntity.ok(newsletterService.getSubscriptionsByStatus(status, pageable));
        }
        return ResponseEntity.ok(newsletterService.getAllSubscriptions(pageable));
    }
}

