package uy.supap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SUPAP Backend Application
 * 
 * Main Spring Boot application class for SUPAP (Sociedad Uruguaya de Psicoterapias Asistidas con Psicodélicos).
 * 
 * This application provides:
 * - REST API for organization website (events, services, team)
 * - Future: Aula Virtual LMS platform
 * 
 * @author SUPAP Development Team
 * @version 1.0.0
 */
@SpringBootApplication
public class SupapApplication {

    public static void main(String[] args) {
        SpringApplication.run(SupapApplication.class, args);
    }
}

