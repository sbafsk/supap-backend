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
import uy.supap.model.dto.request.PaymentRequest;
import uy.supap.model.dto.request.PaymentWebhookRequest;
import uy.supap.model.dto.response.PaymentResponse;
import uy.supap.model.entity.Payment;
import uy.supap.service.PaymentService;

/**
 * Payment controller.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
@Tag(name = "Payments", description = "Payment management endpoints")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Create payment", description = "Creates a new payment (User)")
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody PaymentRequest request) {
        log.info("Creating payment: type={}, referenceId={}", request.getType(), request.getReferenceId());
        PaymentResponse payment = paymentService.createPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(payment);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get my payments", description = "Returns current user's payment history")
    public ResponseEntity<Page<PaymentResponse>> getMyPayments(
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(paymentService.getMyPayments(pageable));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get payment by ID", description = "Returns payment details")
    public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @PostMapping("/{id}/confirm")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Confirm payment", description = "Confirms a payment manually (Admin only)")
    public ResponseEntity<PaymentResponse> confirmPayment(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.confirmPayment(id));
    }

    @PostMapping("/{id}/refund")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Refund payment", description = "Processes a refund for a payment (Admin only)")
    public ResponseEntity<PaymentResponse> refundPayment(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.refundPayment(id));
    }

    @PostMapping("/webhook")
    @Operation(summary = "Payment webhook", description = "Receives payment notifications from payment providers (public)")
    public ResponseEntity<PaymentResponse> processWebhook(@RequestBody PaymentWebhookRequest request) {
        log.info("Received payment webhook: transactionId={}", request.getTransactionId());
        return ResponseEntity.ok(paymentService.processWebhook(request));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all payments", description = "Returns paginated list of all payments (Admin only)")
    public ResponseEntity<Page<PaymentResponse>> getAllPayments(
            @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) Payment.PaymentStatus status,
            @RequestParam(required = false) Payment.PaymentType type) {

        if (status != null) {
            return ResponseEntity.ok(paymentService.getPaymentsByStatus(status, pageable));
        }

        if (type != null) {
            return ResponseEntity.ok(paymentService.getPaymentsByType(type, pageable));
        }

        return ResponseEntity.ok(paymentService.getAllPayments(pageable));
    }
}

