package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Submission;

import java.time.LocalDateTime;

/**
 * Submission response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionResponse {

    private Long id;
    private Long assignmentId;
    private String assignmentTitle;
    private Long userId;
    private String userName;
    private String content;
    private String fileUrl;
    private Submission.SubmissionStatus status;
    private LocalDateTime submittedAt;
    private Integer score;
    private String feedback;
    private LocalDateTime gradedAt;
    private Long gradedById;
    private String gradedByName;

    /**
     * Convert Submission entity to SubmissionResponse DTO.
     *
     * @param submission the submission entity
     * @return SubmissionResponse DTO
     */
    public static SubmissionResponse fromEntity(Submission submission) {
        return SubmissionResponse.builder()
                .id(submission.getId())
                .assignmentId(submission.getAssignment() != null ? submission.getAssignment().getId() : null)
                .assignmentTitle(submission.getAssignment() != null ? submission.getAssignment().getTitle() : null)
                .userId(submission.getUser() != null ? submission.getUser().getId() : null)
                .userName(submission.getUser() != null
                        ? (submission.getUser().getFirstName() + " " + submission.getUser().getLastName()).trim()
                        : null)
                .content(submission.getContent())
                .fileUrl(submission.getFileUrl())
                .status(submission.getStatus())
                .submittedAt(submission.getSubmittedAt())
                .score(submission.getScore())
                .feedback(submission.getFeedback())
                .gradedAt(submission.getGradedAt())
                .gradedById(submission.getGradedBy() != null ? submission.getGradedBy().getId() : null)
                .gradedByName(submission.getGradedBy() != null
                        ? (submission.getGradedBy().getFirstName() + " " + submission.getGradedBy().getLastName()).trim()
                        : null)
                .build();
    }
}

