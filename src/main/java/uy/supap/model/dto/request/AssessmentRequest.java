package uy.supap.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Assessment creation/update request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentRequest {

    private Long lessonId;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    private String questions; // JSON structure

    private Integer timeLimit; // minutes

    private Integer passingScore;

    private Integer maxAttempts;
}

