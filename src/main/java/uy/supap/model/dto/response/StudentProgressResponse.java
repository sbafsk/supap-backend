package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.StudentProgress;

import java.time.LocalDateTime;

/**
 * Student progress response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentProgressResponse {

    private Long id;
    private Long enrollmentId;
    private Long lessonId;
    private String lessonTitle;
    private Boolean completed;
    private Integer videoProgress;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private LocalDateTime lastAccessedAt;

    /**
     * Convert StudentProgress entity to StudentProgressResponse DTO.
     *
     * @param progress the progress entity
     * @return StudentProgressResponse DTO
     */
    public static StudentProgressResponse fromEntity(StudentProgress progress) {
        return StudentProgressResponse.builder()
                .id(progress.getId())
                .enrollmentId(progress.getEnrollment() != null ? progress.getEnrollment().getId() : null)
                .lessonId(progress.getLesson() != null ? progress.getLesson().getId() : null)
                .lessonTitle(progress.getLesson() != null ? progress.getLesson().getTitle() : null)
                .completed(progress.getCompleted())
                .videoProgress(progress.getVideoProgress())
                .startedAt(progress.getStartedAt())
                .completedAt(progress.getCompletedAt())
                .lastAccessedAt(progress.getLastAccessedAt())
                .build();
    }
}

