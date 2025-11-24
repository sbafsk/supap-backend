# AI Agent Instructions

## Context Loading Priority

1. **Primary Context**: `.ai/context.yaml` (always load first)
2. **Current Status**: `docs/status/progress.yaml` (for status queries)
3. **Implementation Details**: Specific files as needed
4. **Standards**: `standards/` directory (for code generation)
5. **Rules**: `rules/java-spring-boot-rules.md` (for Java/Spring Boot specifics)

## Query Routing

- **Current status**: `docs/status/progress.yaml`
- **Project overview**: `docs/index.md`
- **How to setup**: `docs/guides/setup.md`
- **Coding standards**: `standards/coding.md`
- **Architecture details**: `docs/architecture/overview.md`
- **Java/Spring Boot rules**: `rules/java-spring-boot-rules.md`
- **API documentation**: `docs/architecture/api.md`
- **Database schema**: `docs/architecture/database.md`
- **Security patterns**: `docs/architecture/security.md`

## AI Behavior Guidelines

- Always check `.ai/context.yaml` first for project metadata
- Use structured data files (YAML) for status queries
- Reference specific files instead of general documentation
- Follow the single source of truth principle
- Avoid circular references between documents
- Apply Java/Spring Boot best practices from rules file

## Java Spring Boot Specifics

- Follow layered architecture: Controller → Service → Repository → Model
- Use constructor injection over field injection
- Apply proper exception handling with @ControllerAdvice
- Implement RESTful API design patterns
- Use Spring Boot annotations correctly (@RestController, @Service, @Repository)
- Follow naming conventions: PascalCase for classes, camelCase for methods
- Implement proper validation with Bean Validation
- Use Spring Profiles for environment-specific configurations

## Code Generation Guidelines

When generating Java Spring Boot code:
1. Check `standards/coding.md` for code style
2. Check `standards/patterns.md` for architectural patterns
3. Check `standards/business-rules.md` for domain logic
4. Check `rules/java-spring-boot-rules.md` for framework-specific rules
5. Follow layered architecture principles
6. Include proper logging with SLF4J
7. Add appropriate exception handling
8. Include unit tests when applicable
9. Add API documentation annotations

## Context Injection Pattern

When generating content, use this pattern:
```markdown
> **AI Context**: This is the single source of truth for [topic].
> For current status: see `docs/status/progress.yaml`
> For implementation details: see `docs/architecture/overview.md`
```

## Spring Boot Best Practices

- Use Spring Boot starters for dependency management
- Leverage auto-configuration where possible
- Implement proper security with Spring Security
- Use application.yml for configuration
- Implement database migrations with Flyway or Liquibase
- Add Spring Boot Actuator for monitoring
- Use Springdoc OpenAPI for API documentation
- Follow REST API best practices (proper HTTP methods, status codes)
