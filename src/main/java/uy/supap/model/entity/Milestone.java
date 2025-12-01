package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Milestone entity representing organizational milestones.
 */
@Entity
@Table(name = "milestones", indexes = {
    @Index(name = "idx_milestones_order", columnList = "display_order"),
    @Index(name = "idx_milestones_year", columnList = "year")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Milestone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 10)
    private String year;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "display_order")
    @Builder.Default
    private Integer order = 0;
}

