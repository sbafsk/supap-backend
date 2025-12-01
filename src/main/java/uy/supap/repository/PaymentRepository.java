package uy.supap.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.Payment;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Payment entity.
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    /**
     * Find payment by transaction ID.
     *
     * @param transactionId the transaction ID
     * @return Optional containing payment if found
     */
    Optional<Payment> findByTransactionId(String transactionId);

    /**
     * Find all payments for a user.
     *
     * @param userId the user ID
     * @param pageable pagination information
     * @return page of payments
     */
    Page<Payment> findByUserId(Long userId, Pageable pageable);

    /**
     * Find payments by status.
     *
     * @param status the payment status
     * @param pageable pagination information
     * @return page of payments
     */
    Page<Payment> findByStatus(Payment.PaymentStatus status, Pageable pageable);

    /**
     * Find payments by type.
     *
     * @param type the payment type
     * @param pageable pagination information
     * @return page of payments
     */
    Page<Payment> findByType(Payment.PaymentType type, Pageable pageable);

    /**
     * Find payments by reference.
     *
     * @param referenceId the reference ID
     * @param referenceType the reference type
     * @return list of payments
     */
    List<Payment> findByReferenceIdAndReferenceType(Long referenceId, String referenceType);
}

