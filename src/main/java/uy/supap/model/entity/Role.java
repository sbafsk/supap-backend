package uy.supap.model.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Role entity for role-based access control (RBAC).
 * 
 * Defines security roles for the SUPAP platform.
 */
@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true, nullable = false, length = 50)
    private RoleName name;

    @Column(length = 255)
    private String description;

    /**
     * Role names enum for the SUPAP platform.
     */
    public enum RoleName {
        ROLE_USER,          // Basic user access
        ROLE_MEMBER,        // SUPAP member privileges
        ROLE_STUDENT,       // Course enrollment access
        ROLE_INSTRUCTOR,    // Course management
        ROLE_ADMIN,         // Full administration
        ROLE_SUPER_ADMIN    // System administration
    }
}

