package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.AssessmentAttempt;

import java.time.LocalDateTime;

/**
 * Assessment attempt response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentAttemptResponse {

    private Long id;
    private Long assessmentId;
    private String assessmentTitle;
    private Long userId;
    private String userName;
    private String answers;
    private Integer score;
    private Boolean passed;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private Integer attemptNumber;

    /**
     * Convert AssessmentAttempt entity to AssessmentAttemptResponse DTO.
     *
     * @param attempt the attempt entity
     * @return AssessmentAttemptResponse DTO
     */
    public static AssessmentAttemptResponse fromEntity(AssessmentAttempt attempt) {
        return AssessmentAttemptResponse.builder()
                .id(attempt.getId())
                .assessmentId(attempt.getAssessment() != null ? attempt.getAssessment().getId() : null)
                .assessmentTitle(attempt.getAssessment() != null ? attempt.getAssessment().getTitle() : null)
                .userId(attempt.getUser() != null ? attempt.getUser().getId() : null)
                .userName(attempt.getUser() != null
                        ? (attempt.getUser().getFirstName() + " " + attempt.getUser().getLastName()).trim()
                        : null)
                .answers(attempt.getAnswers())
                .score(attempt.getScore())
                .passed(attempt.getPassed())
                .startedAt(attempt.getStartedAt())
                .completedAt(attempt.getCompletedAt())
                .attemptNumber(attempt.getAttemptNumber())
                .build();
    }
}

