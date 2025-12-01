package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Payment response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {

    private Long id;
    private Long userId;
    private String userName;
    private Payment.PaymentType type;
    private Long referenceId;
    private String referenceType;
    private BigDecimal amount;
    private String currency;
    private Payment.PaymentMethod method;
    private Payment.PaymentStatus status;
    private String transactionId;
    private String receiptUrl;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
    private String checkoutUrl; // For payment gateways

    /**
     * Convert Payment entity to PaymentResponse DTO.
     *
     * @param payment the payment entity
     * @return PaymentResponse DTO
     */
    public static PaymentResponse fromEntity(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .userId(payment.getUser() != null ? payment.getUser().getId() : null)
                .userName(payment.getUser() != null
                        ? (payment.getUser().getFirstName() + " " + payment.getUser().getLastName()).trim()
                        : null)
                .type(payment.getType())
                .referenceId(payment.getReferenceId())
                .referenceType(payment.getReferenceType())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .method(payment.getMethod())
                .status(payment.getStatus())
                .transactionId(payment.getTransactionId())
                .receiptUrl(payment.getReceiptUrl())
                .createdAt(payment.getCreatedAt())
                .completedAt(payment.getCompletedAt())
                .build();
    }
}

