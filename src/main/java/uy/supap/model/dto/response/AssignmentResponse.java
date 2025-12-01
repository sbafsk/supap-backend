package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Assignment;

import java.time.LocalDateTime;

/**
 * Assignment response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentResponse {

    private Long id;
    private Long lessonId;
    private String lessonTitle;
    private String title;
    private String instructions;
    private LocalDateTime dueDate;
    private Integer maxScore;

    /**
     * Convert Assignment entity to AssignmentResponse DTO.
     *
     * @param assignment the assignment entity
     * @return AssignmentResponse DTO
     */
    public static AssignmentResponse fromEntity(Assignment assignment) {
        return AssignmentResponse.builder()
                .id(assignment.getId())
                .lessonId(assignment.getLesson() != null ? assignment.getLesson().getId() : null)
                .lessonTitle(assignment.getLesson() != null ? assignment.getLesson().getTitle() : null)
                .title(assignment.getTitle())
                .instructions(assignment.getInstructions())
                .dueDate(assignment.getDueDate())
                .maxScore(assignment.getMaxScore())
                .build();
    }
}

