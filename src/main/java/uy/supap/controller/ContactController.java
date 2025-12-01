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
import uy.supap.model.dto.request.ContactMessageRequest;
import uy.supap.model.dto.response.ContactMessageResponse;
import uy.supap.model.entity.ContactMessage;
import uy.supap.service.ContactService;

/**
 * Contact controller.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/contact")
@RequiredArgsConstructor
@Tag(name = "Contact", description = "Contact form endpoints")
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    @Operation(summary = "Submit contact message", description = "Submits a contact form message (public)")
    public ResponseEntity<ContactMessageResponse> submitMessage(@Valid @RequestBody ContactMessageRequest request) {
        ContactMessageResponse message = contactService.createMessage(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }

    @GetMapping("/messages")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all messages", description = "Returns paginated list of contact messages (Admin only)")
    public ResponseEntity<Page<ContactMessageResponse>> getAllMessages(
            @PageableDefault(size = 20) Pageable pageable,
            @RequestParam(required = false) ContactMessage.MessageStatus status) {
        if (status != null) {
            return ResponseEntity.ok(contactService.getMessagesByStatus(status, pageable));
        }
        return ResponseEntity.ok(contactService.getAllMessages(pageable));
    }

    @GetMapping("/messages/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get message by ID", description = "Returns contact message details (Admin only)")
    public ResponseEntity<ContactMessageResponse> getMessageById(@PathVariable Long id) {
        return ResponseEntity.ok(contactService.getMessageById(id));
    }

    @PostMapping("/messages/{id}/read")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Mark message as read", description = "Marks a message as read (Admin only)")
    public ResponseEntity<ContactMessageResponse> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(contactService.markAsRead(id));
    }

    @PostMapping("/messages/{id}/respond")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Mark message as responded", description = "Marks a message as responded (Admin only)")
    public ResponseEntity<ContactMessageResponse> markAsResponded(
            @PathVariable Long id,
            @RequestParam(required = false) String notes) {
        return ResponseEntity.ok(contactService.markAsResponded(id, notes));
    }

    @PostMapping("/messages/{id}/archive")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Archive message", description = "Archives a contact message (Admin only)")
    public ResponseEntity<ContactMessageResponse> archiveMessage(@PathVariable Long id) {
        return ResponseEntity.ok(contactService.archiveMessage(id));
    }

    @DeleteMapping("/messages/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete message", description = "Deletes a contact message (Admin only)")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        contactService.deleteMessage(id);
        return ResponseEntity.noContent().build();
    }
}

