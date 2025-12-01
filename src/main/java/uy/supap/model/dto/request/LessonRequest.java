package uy.supap.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Lesson;

/**
 * Lesson request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LessonRequest {

    @NotBlank(message = "Lesson title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    private String content;

    @NotNull(message = "Lesson type is required")
    private Lesson.LessonType type;

    @Size(max = 500, message = "Video URL must not exceed 500 characters")
    private String videoUrl;

    private Integer videoDuration;

    private String resourceUrls; // JSON array

    private Integer order;

    private Boolean isFree;
}

