package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Course;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Course response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponse {

    private Long id;
    private String title;
    private String slug;
    private String description;
    private String objectives;
    private String prerequisites;
    private Long instructorId;
    private String instructorName;
    private String thumbnailUrl;
    private String previewVideoUrl;
    private Course.CourseLevel level;
    private Course.CourseStatus status;
    private Integer durationHours;
    private BigDecimal price;
    private BigDecimal memberPrice;
    private BigDecimal regularPrice;
    private Integer maxStudents;
    private Integer enrolledCount;
    private List<CourseModuleResponse> modules;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean hasCapacity;

    /**
     * Convert Course entity to CourseResponse DTO.
     *
     * @param course the course entity
     * @return CourseResponse DTO
     */
    public static CourseResponse fromEntity(Course course) {
        return CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .slug(course.getSlug())
                .description(course.getDescription())
                .objectives(course.getObjectives())
                .prerequisites(course.getPrerequisites())
                .instructorId(course.getInstructor() != null ? course.getInstructor().getId() : null)
                .instructorName(course.getInstructor() != null
                        ? (course.getInstructor().getFirstName() + " " + course.getInstructor().getLastName()).trim()
                        : null)
                .thumbnailUrl(course.getThumbnailUrl())
                .previewVideoUrl(course.getPreviewVideoUrl())
                .level(course.getLevel())
                .status(course.getStatus())
                .durationHours(course.getDurationHours())
                .price(course.getPrice())
                .memberPrice(course.getMemberPrice())
                .regularPrice(course.getRegularPrice())
                .maxStudents(course.getMaxStudents())
                .enrolledCount(course.getEnrolledCount())
                .modules(course.getModules() != null
                        ? course.getModules().stream()
                                .map(CourseModuleResponse::fromEntity)
                                .collect(Collectors.toList())
                        : null)
                .startDate(course.getStartDate())
                .endDate(course.getEndDate())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .hasCapacity(course.hasCapacity())
                .build();
    }
}

