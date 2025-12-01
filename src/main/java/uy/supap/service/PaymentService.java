package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EventRegistrationException;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.PaymentRequest;
import uy.supap.model.dto.request.PaymentWebhookRequest;
import uy.supap.model.dto.response.PaymentResponse;
import uy.supap.model.entity.Course;
import uy.supap.model.entity.Enrollment;
import uy.supap.model.entity.Event;
import uy.supap.model.entity.EventRegistration;
import uy.supap.model.entity.Payment;
import uy.supap.model.entity.User;
import uy.supap.repository.CourseRepository;
import uy.supap.repository.EnrollmentRepository;
import uy.supap.repository.EventRegistrationRepository;
import uy.supap.repository.EventRepository;
import uy.supap.repository.PaymentRepository;
import uy.supap.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Service for managing payments.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final EventRepository eventRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final EventRegistrationRepository eventRegistrationRepository;

    @Transactional
    public PaymentResponse createPayment(PaymentRequest request) {
        log.info("Creating payment: type={}, referenceId={}", request.getType(), request.getReferenceId());

        // Get current user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Validate reference exists
        validatePaymentReference(request.getType(), request.getReferenceId());

        // Generate transaction ID
        String transactionId = generateTransactionId(request.getType());

        Payment payment = Payment.builder()
                .user(user)
                .type(request.getType())
                .referenceId(request.getReferenceId())
                .referenceType(request.getReferenceType())
                .amount(request.getAmount())
                .currency(request.getCurrency() != null ? request.getCurrency() : "UYU")
                .method(request.getMethod())
                .status(Payment.PaymentStatus.PENDING)
                .transactionId(transactionId)
                .build();

        Payment savedPayment = paymentRepository.save(payment);

        // Generate checkout URL if using payment gateway
        String checkoutUrl = null;
        if (request.getMethod() == Payment.PaymentMethod.MERCADOPAGO || 
            request.getMethod() == Payment.PaymentMethod.STRIPE) {
            checkoutUrl = generateCheckoutUrl(savedPayment);
        }

        PaymentResponse response = PaymentResponse.fromEntity(savedPayment);
        response.setCheckoutUrl(checkoutUrl);

        log.info("Payment created successfully with id: {}, transactionId: {}", savedPayment.getId(), transactionId);
        return response;
    }

    @Transactional
    public PaymentResponse confirmPayment(Long paymentId) {
        log.info("Confirming payment: {}", paymentId);
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        if (payment.getStatus() == Payment.PaymentStatus.COMPLETED) {
            throw new EventRegistrationException("Payment is already completed");
        }

        payment.setStatus(Payment.PaymentStatus.COMPLETED);
        payment.setCompletedAt(LocalDateTime.now());
        Payment confirmed = paymentRepository.save(payment);

        // Update related entities based on payment type
        updateRelatedEntityOnPayment(payment);

        log.info("Payment confirmed successfully: {}", paymentId);
        return PaymentResponse.fromEntity(confirmed);
    }

    @Transactional
    public PaymentResponse processWebhook(PaymentWebhookRequest request) {
        log.info("Processing payment webhook: transactionId={}, status={}", 
                request.getTransactionId(), request.getStatus());

        Payment payment = paymentRepository.findByTransactionId(request.getTransactionId())
                .orElseThrow(() -> {
                    log.warn("Payment not found for transaction: {}", request.getTransactionId());
                    return new ResourceNotFoundException("Payment not found");
                });

        // Update payment status
        payment.setStatus(request.getStatus());
        if (request.getStatus() == Payment.PaymentStatus.COMPLETED) {
            payment.setCompletedAt(LocalDateTime.now());
            // Update related entities
            updateRelatedEntityOnPayment(payment);
        }

        Payment updated = paymentRepository.save(payment);
        log.info("Payment webhook processed successfully: {}", payment.getId());
        return PaymentResponse.fromEntity(updated);
    }

    @Transactional(readOnly = true)
    public Page<PaymentResponse> getMyPayments(Pageable pageable) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return paymentRepository.findByUserId(user.getId(), pageable)
                .map(PaymentResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public PaymentResponse getPaymentById(Long id) {
        log.debug("Fetching payment by id: {}", id);
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        // Verify user owns this payment or is admin
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isOwner = payment.getUser().getId().equals(user.getId());
        boolean isAdmin = user.getRoles().stream()
                .anyMatch(role -> role.getName().name().equals("ROLE_ADMIN"));

        if (!isOwner && !isAdmin) {
            throw new EventRegistrationException("You are not authorized to access this payment");
        }

        return PaymentResponse.fromEntity(payment);
    }

    @Transactional(readOnly = true)
    public Page<PaymentResponse> getAllPayments(Pageable pageable) {
        return paymentRepository.findAll(pageable)
                .map(PaymentResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public Page<PaymentResponse> getPaymentsByStatus(Payment.PaymentStatus status, Pageable pageable) {
        return paymentRepository.findByStatus(status, pageable)
                .map(PaymentResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public Page<PaymentResponse> getPaymentsByType(Payment.PaymentType type, Pageable pageable) {
        return paymentRepository.findByType(type, pageable)
                .map(PaymentResponse::fromEntity);
    }

    @Transactional
    public PaymentResponse refundPayment(Long paymentId) {
        log.info("Processing refund for payment: {}", paymentId);
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        if (payment.getStatus() != Payment.PaymentStatus.COMPLETED) {
            throw new EventRegistrationException("Only completed payments can be refunded");
        }

        payment.setStatus(Payment.PaymentStatus.REFUNDED);
        Payment refunded = paymentRepository.save(payment);

        // Reverse related entity updates if needed
        reverseRelatedEntityOnRefund(payment);

        log.info("Payment refunded successfully: {}", paymentId);
        return PaymentResponse.fromEntity(refunded);
    }

    private void validatePaymentReference(Payment.PaymentType type, Long referenceId) {
        switch (type) {
            case COURSE -> {
                if (!courseRepository.existsById(referenceId)) {
                    throw new ResourceNotFoundException("Course not found with id: " + referenceId);
                }
            }
            case EVENT -> {
                if (!eventRepository.existsById(referenceId)) {
                    throw new ResourceNotFoundException("Event not found with id: " + referenceId);
                }
            }
            case MEMBERSHIP -> {
                // Membership validation would go here
            }
            case DONATION -> {
                // Donation doesn't require reference validation
            }
        }
    }

    private void updateRelatedEntityOnPayment(Payment payment) {
        switch (payment.getType()) {
            case COURSE -> {
                // Activate enrollment if payment is for a course
                Enrollment enrollment = enrollmentRepository
                        .findByUserIdAndCourseId(payment.getUser().getId(), payment.getReferenceId())
                        .orElse(null);
                if (enrollment != null && enrollment.getStatus() == Enrollment.EnrollmentStatus.PENDING_PAYMENT) {
                    enrollment.setStatus(Enrollment.EnrollmentStatus.ACTIVE);
                    enrollment.setPayment(payment);
                    enrollmentRepository.save(enrollment);
                }
            }
            case EVENT -> {
                // Confirm event registration if payment is for an event
                EventRegistration registration = eventRegistrationRepository
                        .findByEventIdAndEmail(payment.getReferenceId(), payment.getUser().getEmail())
                        .orElse(null);
                if (registration != null && registration.getStatus() == EventRegistration.RegistrationStatus.PENDING) {
                    registration.setStatus(EventRegistration.RegistrationStatus.CONFIRMED);
                    registration.setAmountPaid(payment.getAmount());
                    eventRegistrationRepository.save(registration);
                }
            }
            case MEMBERSHIP -> {
                // Update user membership dates
                User user = payment.getUser();
                user.setMembershipStartDate(LocalDateTime.now());
                user.setMembershipEndDate(LocalDateTime.now().plusYears(1));
                userRepository.save(user);
            }
        }
    }

    private void reverseRelatedEntityOnRefund(Payment payment) {
        switch (payment.getType()) {
            case COURSE -> {
                Enrollment enrollment = enrollmentRepository
                        .findByUserIdAndCourseId(payment.getUser().getId(), payment.getReferenceId())
                        .orElse(null);
                if (enrollment != null) {
                    enrollment.setStatus(Enrollment.EnrollmentStatus.DROPPED);
                    enrollmentRepository.save(enrollment);
                }
            }
            case EVENT -> {
                EventRegistration registration = eventRegistrationRepository
                        .findByEventIdAndEmail(payment.getReferenceId(), payment.getUser().getEmail())
                        .orElse(null);
                if (registration != null) {
                    registration.setStatus(EventRegistration.RegistrationStatus.CANCELLED);
                    eventRegistrationRepository.save(registration);
                }
            }
        }
    }

    private String generateTransactionId(Payment.PaymentType type) {
        String prefix = switch (type) {
            case COURSE -> "CRS";
            case EVENT -> "EVT";
            case MEMBERSHIP -> "MEM";
            case DONATION -> "DON";
        };
        return prefix + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateCheckoutUrl(Payment payment) {
        // Placeholder for payment gateway integration
        // In production, this would call MercadoPago/Stripe API to create payment
        return "https://payment-gateway.com/checkout/" + payment.getTransactionId();
    }
}

