package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

/**
 * CourseModule entity representing modules within a course.
 */
@Entity
@Table(name = "course_modules", indexes = {
    @Index(name = "idx_modules_course", columnList = "course_id"),
    @Index(name = "idx_modules_order", columnList = "display_order")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseModule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("order ASC")
    @Builder.Default
    private List<Lesson> lessons = new ArrayList<>();

    @Column(name = "display_order")
    @Builder.Default
    private Integer order = 0;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;
}

