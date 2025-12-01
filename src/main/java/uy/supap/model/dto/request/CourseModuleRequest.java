package uy.supap.model.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Course module request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseModuleRequest {

    @NotBlank(message = "Module title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    private String description;

    private Integer order;

    private Integer durationMinutes;

    @Valid
    private List<LessonRequest> lessons;
}

