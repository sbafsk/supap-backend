package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.CourseModule;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Course module response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseModuleResponse {

    private Long id;
    private Long courseId;
    private String title;
    private String description;
    private List<LessonResponse> lessons;
    private Integer order;
    private Integer durationMinutes;

    /**
     * Convert CourseModule entity to CourseModuleResponse DTO.
     *
     * @param module the module entity
     * @return CourseModuleResponse DTO
     */
    public static CourseModuleResponse fromEntity(CourseModule module) {
        return CourseModuleResponse.builder()
                .id(module.getId())
                .courseId(module.getCourse() != null ? module.getCourse().getId() : null)
                .title(module.getTitle())
                .description(module.getDescription())
                .lessons(module.getLessons() != null
                        ? module.getLessons().stream()
                                .map(LessonResponse::fromEntity)
                                .collect(Collectors.toList())
                        : null)
                .order(module.getOrder())
                .durationMinutes(module.getDurationMinutes())
                .build();
    }
}

