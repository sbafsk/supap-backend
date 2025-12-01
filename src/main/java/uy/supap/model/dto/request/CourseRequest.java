package uy.supap.model.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Course;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Course creation/update request DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    @Size(max = 255, message = "Slug must not exceed 255 characters")
    private String slug;

    private String description;

    private String objectives;

    private String prerequisites;

    private Long instructorId;

    @Size(max = 500, message = "Thumbnail URL must not exceed 500 characters")
    private String thumbnailUrl;

    @Size(max = 500, message = "Preview video URL must not exceed 500 characters")
    private String previewVideoUrl;

    @NotNull(message = "Level is required")
    private Course.CourseLevel level;

    private Course.CourseStatus status;

    private Integer durationHours;

    private BigDecimal price;

    private BigDecimal memberPrice;

    private BigDecimal regularPrice;

    private Integer maxStudents;

    @Valid
    private List<CourseModuleRequest> modules;

    private LocalDateTime startDate;

    private LocalDateTime endDate;
}

