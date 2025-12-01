package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.ResourceNotFoundException;
import uy.supap.model.dto.request.ContactMessageRequest;
import uy.supap.model.dto.response.ContactMessageResponse;
import uy.supap.model.entity.ContactMessage;
import uy.supap.repository.ContactMessageRepository;

import java.time.LocalDateTime;

/**
 * Service for managing contact messages.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactMessageRepository messageRepository;

    @Transactional
    public ContactMessageResponse createMessage(ContactMessageRequest request) {
        log.info("Creating new contact message from: {}", request.getEmail());
        ContactMessage message = ContactMessage.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .subject(request.getSubject())
                .message(request.getMessage())
                .status(ContactMessage.MessageStatus.NEW)
                .build();
        ContactMessage savedMessage = messageRepository.save(message);
        log.info("Contact message created successfully with id: {}", savedMessage.getId());
        return ContactMessageResponse.fromEntity(savedMessage);
    }

    @Transactional(readOnly = true)
    public Page<ContactMessageResponse> getAllMessages(Pageable pageable) {
        return messageRepository.findAllByOrderByCreatedAtDesc(pageable)
                .map(ContactMessageResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public Page<ContactMessageResponse> getMessagesByStatus(
            ContactMessage.MessageStatus status,
            Pageable pageable) {
        return messageRepository.findByStatus(status, pageable)
                .map(ContactMessageResponse::fromEntity);
    }

    @Transactional(readOnly = true)
    public ContactMessageResponse getMessageById(Long id) {
        log.debug("Fetching contact message by id: {}", id);
        ContactMessage message = messageRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Contact message not found: {}", id);
                    return new ResourceNotFoundException("Contact message not found with id: " + id);
                });
        return ContactMessageResponse.fromEntity(message);
    }

    @Transactional
    public ContactMessageResponse markAsRead(Long id) {
        log.info("Marking message as read: {}", id);
        ContactMessage message = messageRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Contact message not found: {}", id);
                    return new ResourceNotFoundException("Contact message not found with id: " + id);
                });
        message.setStatus(ContactMessage.MessageStatus.READ);
        ContactMessage updated = messageRepository.save(message);
        return ContactMessageResponse.fromEntity(updated);
    }

    @Transactional
    public ContactMessageResponse markAsResponded(Long id, String responseNotes) {
        log.info("Marking message as responded: {}", id);
        ContactMessage message = messageRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Contact message not found: {}", id);
                    return new ResourceNotFoundException("Contact message not found with id: " + id);
                });
        message.setStatus(ContactMessage.MessageStatus.RESPONDED);
        message.setRespondedAt(LocalDateTime.now());
        message.setResponseNotes(responseNotes);
        ContactMessage updated = messageRepository.save(message);
        return ContactMessageResponse.fromEntity(updated);
    }

    @Transactional
    public ContactMessageResponse archiveMessage(Long id) {
        log.info("Archiving message: {}", id);
        ContactMessage message = messageRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Contact message not found: {}", id);
                    return new ResourceNotFoundException("Contact message not found with id: " + id);
                });
        message.setStatus(ContactMessage.MessageStatus.ARCHIVED);
        ContactMessage updated = messageRepository.save(message);
        return ContactMessageResponse.fromEntity(updated);
    }

    @Transactional
    public void deleteMessage(Long id) {
        log.info("Deleting contact message: {}", id);
        if (!messageRepository.existsById(id)) {
            log.warn("Contact message not found for deletion: {}", id);
            throw new ResourceNotFoundException("Contact message not found with id: " + id);
        }
        messageRepository.deleteById(id);
        log.info("Contact message deleted successfully: {}", id);
    }
}

