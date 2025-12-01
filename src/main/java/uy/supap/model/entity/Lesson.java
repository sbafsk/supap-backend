package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Lesson entity representing lessons within a course module.
 */
@Entity
@Table(name = "lessons", indexes = {
    @Index(name = "idx_lessons_module", columnList = "module_id"),
    @Index(name = "idx_lessons_order", columnList = "display_order"),
    @Index(name = "idx_lessons_type", columnList = "type")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id", nullable = false)
    private CourseModule module;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LessonType type;

    @Column(name = "video_url", length = 500)
    private String videoUrl;

    @Column(name = "video_duration")
    private Integer videoDuration; // seconds

    @Column(name = "resource_urls", columnDefinition = "TEXT")
    private String resourceUrls; // JSON array

    @Column(name = "display_order")
    @Builder.Default
    private Integer order = 0;

    @Column(name = "is_free", nullable = false)
    @Builder.Default
    private Boolean isFree = false; // Preview lesson

    /**
     * Lesson type enum.
     */
    public enum LessonType {
        VIDEO,
        TEXT,
        QUIZ,
        ASSIGNMENT,
        RESOURCE,
        LIVE_SESSION
    }
}

