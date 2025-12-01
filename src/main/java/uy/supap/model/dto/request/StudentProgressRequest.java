package uy.supap.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Student progress request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentProgressRequest {

    @NotNull(message = "Lesson ID is required")
    private Long lessonId;

    private Boolean completed;

    private Integer videoProgress; // seconds watched
}

