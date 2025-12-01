package uy.supap.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Payment;

/**
 * Payment webhook request DTO.
 * Used for receiving payment notifications from payment providers.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentWebhookRequest {

    private String transactionId;
    private Payment.PaymentStatus status;
    private String paymentProvider; // "MERCADOPAGO", "STRIPE", etc.
    private String rawData; // JSON string from payment provider
}

