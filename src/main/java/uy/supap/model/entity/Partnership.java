package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Partnership entity representing partner organizations.
 */
@Entity
@Table(name = "partnerships", indexes = {
    @Index(name = "idx_partnerships_category", columnList = "category"),
    @Index(name = "idx_partnerships_active", columnList = "active"),
    @Index(name = "idx_partnerships_order", columnList = "display_order")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Partnership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private PartnershipCategory category;

    @Column(name = "organization_name", nullable = false, length = 255)
    private String organizationName;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "website_url", length = 500)
    private String websiteUrl;

    @Column(name = "display_order")
    @Builder.Default
    private Integer order = 0;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    /**
     * Partnership category enum.
     */
    public enum PartnershipCategory {
        REGULATORY_AUTHORITY,  // Autoridades Regulatorias
        INTERNATIONAL_NETWORK, // Redes Internacionales
        UNIVERSITY,            // Universidades Asociadas
        RESEARCH_PARTNER       // Socios de Investigación
    }
}

