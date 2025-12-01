package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

/**
 * TeamCommission entity representing organizational commissions.
 */
@Entity
@Table(name = "team_commissions", indexes = {
    @Index(name = "idx_commissions_active", columnList = "active"),
    @Index(name = "idx_commissions_order", columnList = "display_order")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamCommission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "icon_name", length = 100)
    private String iconName;

    @Column(name = "color_gradient", length = 100)
    private String colorGradient;

    @Column(name = "icon_color", length = 50)
    private String iconColor;

    @OneToMany(mappedBy = "commission", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<TeamMember> members = new ArrayList<>();

    @Column(name = "display_order")
    @Builder.Default
    private Integer order = 0;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}

