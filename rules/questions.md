Questions to Create Your Java Spring Boot Boilerplate

  Based on the existing boilerplate structure and Spring Boot documentation, I have a few questions:

  1. Project Type & Purpose

  What type of Java Spring Boot applications will this boilerplate primarily support?
  - REST API microservices

  2. Database & Persistence

  What database technologies should we focus on?
  - PostgreSQL (default recommended)

  3. Authentication & Security

  What authentication approach should we document?
  - Spring Security with JWT

  4. Build Tool

  - Maven (most common)

  5. Testing Strategy

  Which testing frameworks and approaches?
  - JUnit 5 + Mockito (standard)
  - Spring Boot Test (@SpringBootTest, @WebMvcTest, etc.)
  lets consider both options, for simpler implementations use junit 5 + mockito, and spring boot test for complex apps.

  6. Deployment Target

  What deployment environments should we cover?
  - Docker/Kubernetes

  7. API Documentation

  - Springdoc OpenAPI (modern, recommended)


  8. Additional Features

  Should we include patterns for:
  - Caching (Redis, Caffeine)
  - Message queuing (Kafka, RabbitMQ)
  - Scheduled tasks
  - File upload/download
  - WebSockets
  - Email sending
  Include all patterns listed

  9. Java Version

  - Java 21 LTS (latest)
 

  10. Spring Boot Version

  - Spring Boot 3.x (current)


