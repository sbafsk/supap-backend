package uy.supap.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uy.supap.model.entity.Lesson;

/**
 * Lesson response DTO.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LessonResponse {

    private Long id;
    private Long moduleId;
    private String title;
    private String content;
    private Lesson.LessonType type;
    private String videoUrl;
    private Integer videoDuration;
    private String resourceUrls;
    private Integer order;
    private Boolean isFree;

    /**
     * Convert Lesson entity to LessonResponse DTO.
     *
     * @param lesson the lesson entity
     * @return LessonResponse DTO
     */
    public static LessonResponse fromEntity(Lesson lesson) {
        return LessonResponse.builder()
                .id(lesson.getId())
                .moduleId(lesson.getModule() != null ? lesson.getModule().getId() : null)
                .title(lesson.getTitle())
                .content(lesson.getContent())
                .type(lesson.getType())
                .videoUrl(lesson.getVideoUrl())
                .videoDuration(lesson.getVideoDuration())
                .resourceUrls(lesson.getResourceUrls())
                .order(lesson.getOrder())
                .isFree(lesson.getIsFree())
                .build();
    }
}

