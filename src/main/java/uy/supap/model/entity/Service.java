package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Service entity representing SUPAP services.
 */
@Entity
@Table(name = "services", indexes = {
    @Index(name = "idx_services_active", columnList = "active"),
    @Index(name = "idx_services_order", columnList = "display_order")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "icon_name", length = 100)
    private String iconName; // e.g., "BookOpen", "FileText"

    @ElementCollection
    @CollectionTable(name = "service_details",
            joinColumns = @JoinColumn(name = "service_id"))
    @Column(name = "detail")
    @Builder.Default
    private List<String> details = new ArrayList<>();

    @Column(name = "display_order")
    @Builder.Default
    private Integer order = 0;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}

