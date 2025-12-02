package uy.supap.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * JWT configuration properties.
 * 
 * Loads JWT settings from application.yml
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {

    private String secret = "change-this-secret-key-in-production-minimum-256-bits-required-for-security";
    private Long expiration = 3600000L; // 1 hour in milliseconds
    private Long refreshExpiration = 604800000L; // 7 days in milliseconds
}

