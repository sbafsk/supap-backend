package uy.supap.model.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Event creation/update request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    private String description;

    @NotNull(message = "Event type is required")
    private Event.EventType eventType;

    @NotNull(message = "Event date is required")
    @Future(message = "Event date must be in the future")
    private LocalDateTime eventDate;

    @Size(max = 50, message = "Event time must not exceed 50 characters")
    private String eventTime;

    @NotNull(message = "Location type is required")
    private Event.LocationType locationType;

    @Size(max = 255, message = "Location must not exceed 255 characters")
    private String location;

    @Size(max = 500, message = "Meeting URL must not exceed 500 characters")
    private String meetingUrl;

    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;

    private String pricing;

    @DecimalMin(value = "0.0", message = "Price must be positive")
    private BigDecimal priceMember;

    @DecimalMin(value = "0.0", message = "Price must be positive")
    private BigDecimal priceNonMember;

    @DecimalMin(value = "0.0", message = "Price must be positive")
    private BigDecimal priceStudent;

    @DecimalMin(value = "0.0", message = "Price must be positive")
    private BigDecimal priceInternational;

    private Event.EventStatus status;

    @Valid
    private List<EventSpeakerRequest> speakers;

    @Size(max = 500, message = "Image URL must not exceed 500 characters")
    private String imageUrl;

    private Boolean featured;
}

