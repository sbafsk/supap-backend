package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Assessment;

/**
 * Assessment response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentResponse {

    private Long id;
    private Long lessonId;
    private String lessonTitle;
    private String title;
    private String questions;
    private Integer timeLimit;
    private Integer passingScore;
    private Integer maxAttempts;

    /**
     * Convert Assessment entity to AssessmentResponse DTO.
     *
     * @param assessment the assessment entity
     * @return AssessmentResponse DTO
     */
    public static AssessmentResponse fromEntity(Assessment assessment) {
        return AssessmentResponse.builder()
                .id(assessment.getId())
                .lessonId(assessment.getLesson() != null ? assessment.getLesson().getId() : null)
                .lessonTitle(assessment.getLesson() != null ? assessment.getLesson().getTitle() : null)
                .title(assessment.getTitle())
                .questions(assessment.getQuestions())
                .timeLimit(assessment.getTimeLimit())
                .passingScore(assessment.getPassingScore())
                .maxAttempts(assessment.getMaxAttempts())
                .build();
    }
}

