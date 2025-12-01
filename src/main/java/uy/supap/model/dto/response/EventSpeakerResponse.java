package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.EventSpeaker;

/**
 * Event speaker response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventSpeakerResponse {

    private Long id;
    private String name;
    private String title;
    private String bio;
    private String photoUrl;
    private Integer order;

    /**
     * Convert EventSpeaker entity to EventSpeakerResponse DTO.
     *
     * @param speaker the speaker entity
     * @return EventSpeakerResponse DTO
     */
    public static EventSpeakerResponse fromEntity(EventSpeaker speaker) {
        return EventSpeakerResponse.builder()
                .id(speaker.getId())
                .name(speaker.getName())
                .title(speaker.getTitle())
                .bio(speaker.getBio())
                .photoUrl(speaker.getPhotoUrl())
                .order(speaker.getOrder())
                .build();
    }
}

