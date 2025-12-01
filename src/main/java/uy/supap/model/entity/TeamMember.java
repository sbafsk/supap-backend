package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * TeamMember entity representing team members.
 */
@Entity
@Table(name = "team_members", indexes = {
    @Index(name = "idx_members_commission", columnList = "commission_id"),
    @Index(name = "idx_members_active", columnList = "active"),
    @Index(name = "idx_members_order", columnList = "display_order")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(length = 50)
    private String title; // e.g., "Lic.", "Dr."

    @Column(length = 100)
    private String position; // e.g., "Presidente", "Secretario"

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commission_id")
    private TeamCommission commission;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private MemberRole role; // TITULAR, SUPLENTE

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(name = "photo_url", length = 500)
    private String photoUrl;

    @Column(length = 255)
    private String email;

    @Column(length = 255)
    private String linkedin;

    @Column(name = "display_order")
    @Builder.Default
    private Integer order = 0;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    /**
     * Member role enum.
     */
    public enum MemberRole {
        TITULAR,
        SUPLENTE
    }
}

