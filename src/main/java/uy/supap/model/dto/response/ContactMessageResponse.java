package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.ContactMessage;

import java.time.LocalDateTime;

/**
 * Contact message response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContactMessageResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String subject;
    private String message;
    private ContactMessage.MessageStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime respondedAt;
    private String responseNotes;

    /**
     * Convert ContactMessage entity to ContactMessageResponse DTO.
     *
     * @param message the message entity
     * @return ContactMessageResponse DTO
     */
    public static ContactMessageResponse fromEntity(ContactMessage message) {
        return ContactMessageResponse.builder()
                .id(message.getId())
                .name(message.getName())
                .email(message.getEmail())
                .phone(message.getPhone())
                .subject(message.getSubject())
                .message(message.getMessage())
                .status(message.getStatus())
                .createdAt(message.getCreatedAt())
                .respondedAt(message.getRespondedAt())
                .responseNotes(message.getResponseNotes())
                .build();
    }
}

