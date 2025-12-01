package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Event response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventResponse {

    private Long id;
    private String title;
    private String description;
    private Event.EventType eventType;
    private LocalDateTime eventDate;
    private String eventTime;
    private Event.LocationType locationType;
    private String location;
    private String meetingUrl;
    private Integer capacity;
    private Integer registeredCount;
    private String pricing;
    private BigDecimal priceMember;
    private BigDecimal priceNonMember;
    private BigDecimal priceStudent;
    private BigDecimal priceInternational;
    private Event.EventStatus status;
    private List<EventSpeakerResponse> speakers;
    private String imageUrl;
    private Boolean featured;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean hasCapacity;

    /**
     * Convert Event entity to EventResponse DTO.
     *
     * @param event the event entity
     * @return EventResponse DTO
     */
    public static EventResponse fromEntity(Event event) {
        return EventResponse.builder()
                .id(event.getId())
                .title(event.getTitle())
                .description(event.getDescription())
                .eventType(event.getEventType())
                .eventDate(event.getEventDate())
                .eventTime(event.getEventTime())
                .locationType(event.getLocationType())
                .location(event.getLocation())
                .meetingUrl(event.getMeetingUrl())
                .capacity(event.getCapacity())
                .registeredCount(event.getRegisteredCount())
                .pricing(event.getPricing())
                .priceMember(event.getPriceMember())
                .priceNonMember(event.getPriceNonMember())
                .priceStudent(event.getPriceStudent())
                .priceInternational(event.getPriceInternational())
                .status(event.getStatus())
                .speakers(event.getSpeakers() != null
                        ? event.getSpeakers().stream()
                                .map(EventSpeakerResponse::fromEntity)
                                .collect(Collectors.toList())
                        : null)
                .imageUrl(event.getImageUrl())
                .featured(event.getFeatured())
                .createdAt(event.getCreatedAt())
                .updatedAt(event.getUpdatedAt())
                .hasCapacity(event.hasCapacity())
                .build();
    }
}

