package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.NewsletterSubscription;

import java.time.LocalDateTime;

/**
 * Newsletter subscription response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewsletterSubscriptionResponse {

    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private NewsletterSubscription.SubscriptionStatus status;
    private LocalDateTime subscribedAt;
    private LocalDateTime unsubscribedAt;
    private Boolean confirmed;

    /**
     * Convert NewsletterSubscription entity to NewsletterSubscriptionResponse DTO.
     *
     * @param subscription the subscription entity
     * @return NewsletterSubscriptionResponse DTO
     */
    public static NewsletterSubscriptionResponse fromEntity(NewsletterSubscription subscription) {
        return NewsletterSubscriptionResponse.builder()
                .id(subscription.getId())
                .email(subscription.getEmail())
                .firstName(subscription.getFirstName())
                .lastName(subscription.getLastName())
                .status(subscription.getStatus())
                .subscribedAt(subscription.getSubscribedAt())
                .unsubscribedAt(subscription.getUnsubscribedAt())
                .confirmed(subscription.getConfirmed())
                .build();
    }
}

