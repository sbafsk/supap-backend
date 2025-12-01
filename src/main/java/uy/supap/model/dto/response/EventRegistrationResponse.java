package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.EventRegistration;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Event registration response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventRegistrationResponse {

    private Long id;
    private Long eventId;
    private String eventTitle;
    private Long userId;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private EventRegistration.RegistrationType registrationType;
    private BigDecimal amountPaid;
    private EventRegistration.RegistrationStatus status;
    private String confirmationCode;
    private LocalDateTime registeredAt;

    /**
     * Convert EventRegistration entity to EventRegistrationResponse DTO.
     *
     * @param registration the registration entity
     * @return EventRegistrationResponse DTO
     */
    public static EventRegistrationResponse fromEntity(EventRegistration registration) {
        return EventRegistrationResponse.builder()
                .id(registration.getId())
                .eventId(registration.getEvent().getId())
                .eventTitle(registration.getEvent().getTitle())
                .userId(registration.getUser() != null ? registration.getUser().getId() : null)
                .email(registration.getEmail())
                .firstName(registration.getFirstName())
                .lastName(registration.getLastName())
                .phone(registration.getPhone())
                .registrationType(registration.getRegistrationType())
                .amountPaid(registration.getAmountPaid())
                .status(registration.getStatus())
                .confirmationCode(registration.getConfirmationCode())
                .registeredAt(registration.getRegisteredAt())
                .build();
    }
}

