package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class.
 *
 * This is the entry point for the Spring Boot application.
 * The @SpringBootApplication annotation enables:
 * - Component scanning
 * - Auto-configuration
 * - Configuration properties
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
