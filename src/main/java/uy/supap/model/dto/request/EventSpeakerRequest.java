package uy.supap.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Event speaker request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventSpeakerRequest {

    @NotBlank(message = "Speaker name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String name;

    @Size(max = 50, message = "Title must not exceed 50 characters")
    private String title;

    private String bio;

    @Size(max = 500, message = "Photo URL must not exceed 500 characters")
    private String photoUrl;

    private Integer order;
}

