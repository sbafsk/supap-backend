package uy.supap.model.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Payment;

import java.math.BigDecimal;

/**
 * Payment creation request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    @NotNull(message = "Payment type is required")
    private Payment.PaymentType type;

    @NotNull(message = "Reference ID is required")
    private Long referenceId;

    @NotNull(message = "Reference type is required")
    private String referenceType; // "COURSE", "EVENT", "MEMBERSHIP"

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    private String currency;

    @NotNull(message = "Payment method is required")
    private Payment.PaymentMethod method;
}

