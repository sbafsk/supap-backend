package uy.supap.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uy.supap.model.entity.ContactMessage;

/**
 * Repository interface for ContactMessage entity.
 */
@Repository
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

    /**
     * Find all messages by status.
     *
     * @param status the message status
     * @param pageable pagination information
     * @return page of messages
     */
    Page<ContactMessage> findByStatus(ContactMessage.MessageStatus status, Pageable pageable);

    /**
     * Find all messages ordered by creation date (newest first).
     *
     * @param pageable pagination information
     * @return page of messages
     */
    Page<ContactMessage> findAllByOrderByCreatedAtDesc(Pageable pageable);
}

