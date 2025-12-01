package uy.supap.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Assessment attempt request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentAttemptRequest {

    @NotNull(message = "Assessment ID is required")
    private Long assessmentId;

    private String answers; // JSON
}

