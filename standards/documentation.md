# Documentation Standards - Java Spring Boot Boilerplate

> **AI Context**: This is the single source of truth for documentation standards.
> For current status: see `../docs/status/progress.yaml`
> For project overview: see `../docs/index.md`

## Documentation Philosophy

All code should be self-documenting through clear naming and structure. Documentation complements code by explaining the "why" rather than the "what".

## Code Documentation Standards

### JavaDoc Standards

#### Class-Level Documentation

```java
/**
 * Service for managing user operations including registration, authentication,
 * and profile management.
 *
 * <p>This service handles all business logic related to users and coordinates
 * with the UserRepository for data persistence and EmailService for notifications.
 *
 * @author Your Name
 * @version 1.0
 * @since 2025-01-08
 */
@Service
@RequiredArgsConstructor
public class UserService {
    // Implementation
}
```

#### Method-Level Documentation

```java
/**
 * Creates a new user in the system with the provided information.
 *
 * <p>This method validates the user data, checks for email uniqueness,
 * creates the user entity, and sends a welcome email asynchronously.
 *
 * @param request the user creation request containing name, email, and password
 * @return the created user as a UserResponse DTO
 * @throws EmailAlreadyExistsException if the email is already registered
 * @throws ValidationException if the request data is invalid
 */
@Transactional
public UserResponse createUser(CreateUserRequest request) {
    // Implementation
}
```

#### Field-Level Documentation

```java
/**
 * Repository for accessing user data.
 * Provides CRUD operations and custom queries for User entities.
 */
private final UserRepository userRepository;

/**
 * Maximum number of failed login attempts before account lockout.
 */
private static final int MAX_LOGIN_ATTEMPTS = 5;
```

### When to Add JavaDoc

**Required:**
- Public classes and interfaces
- Public and protected methods
- Complex private methods that need explanation
- Constants and configuration values
- Exception classes

**Optional:**
- Simple getters/setters
- Override methods when behavior is same as parent
- Self-explanatory private methods

### Code Comments

```java
// Good: Explains WHY, not WHAT
// Using BCrypt to ensure password security and prevent rainbow table attacks
String hashedPassword = passwordEncoder.encode(password);

// Bad: Explains WHAT (obvious from code)
// Encode the password
String hashedPassword = passwordEncoder.encode(password);

// Good: Complex business logic explanation
// Apply 10% discount for orders over $100, 20% for premium members
if (order.getTotal().compareTo(new BigDecimal("100")) > 0) {
    discount = user.isPremium() ? 0.20 : 0.10;
}
```

## API Documentation Standards

### OpenAPI (Swagger) Annotations

#### Controller Documentation

```java
@Tag(name = "User Management", description = "Endpoints for managing users")
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Operation(
        summary = "Get user by ID",
        description = "Retrieves a user by their unique identifier. Requires authentication."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "User found",
            content = @Content(schema = @Schema(implementation = UserResponse.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "User not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Unauthorized - authentication required"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
        @Parameter(description = "User ID", required = true, example = "1")
        @PathVariable Long id
    ) {
        return ResponseEntity.ok(userService.findById(id));
    }
}
```

#### DTO Documentation

```java
@Schema(description = "Request object for creating a new user")
public record CreateUserRequest(

    @Schema(
        description = "User's full name",
        example = "John Doe",
        required = true,
        minLength = 2,
        maxLength = 100
    )
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100)
    String name,

    @Schema(
        description = "User's email address (must be unique)",
        example = "john.doe@example.com",
        required = true,
        format = "email"
    )
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    String email,

    @Schema(
        description = "User's password (min 8 characters, must contain letters and numbers)",
        example = "SecurePass123",
        required = true,
        minLength = 8
    )
    @NotBlank(message = "Password is required")
    @Size(min = 8)
    String password
) {}
```

## README Documentation

### Project README Structure

```markdown
# Project Name

Brief project description (1-2 sentences)

## Features

- Feature 1
- Feature 2
- Feature 3

## Tech Stack

- Java 21
- Spring Boot 3.x
- PostgreSQL
- Redis
- Kafka

## Prerequisites

- JDK 21+
- Maven 3.8+
- PostgreSQL 14+
- Docker (optional)

## Quick Start

\`\`\`bash
# Clone repository
git clone <repository-url>

# Navigate to project
cd project-name

# Build project
mvn clean install

# Run application
mvn spring-boot:run
\`\`\`

## Configuration

See `docs/guides/setup.md` for detailed configuration instructions.

## Documentation

- [Setup Guide](docs/guides/setup.md)
- [API Documentation](docs/architecture/api.md)
- [Architecture Overview](docs/architecture/overview.md)

## Contributing

See [Contributing Guidelines](CONTRIBUTING.md)

## License

[License Type]
```

## Configuration Documentation

### application.yml Comments

```yaml
spring:
  # Database configuration for PostgreSQL
  datasource:
    url: jdbc:postgresql://localhost:5432/myapp
    username: ${DB_USERNAME:postgres}
    driver-class-name: org.postgresql.Driver

  # JPA/Hibernate configuration
  jpa:
    hibernate:
      # Use 'validate' in production to prevent accidental schema changes
      ddl-auto: validate
    properties:
      hibernate:
        # Show SQL in development only
        show_sql: ${SHOW_SQL:false}
        # Format SQL for readability
        format_sql: true

# Application-specific configuration
app:
  # JWT token expiration in milliseconds (24 hours)
  jwt:
    expiration: 86400000
    # Secret key for JWT signing (should be externalized in production)
    secret: ${JWT_SECRET:default-secret-key-change-in-production}

  # File upload configuration
  upload:
    # Maximum file size: 10MB
    max-file-size: 10485760
    # Allowed file types for uploads
    allowed-types:
      - image/jpeg
      - image/png
      - application/pdf
```

## Architecture Documentation

### Architecture Decision Records (ADR)

```markdown
# ADR-001: Use PostgreSQL as Primary Database

## Status
Accepted

## Context
We need to choose a relational database for our application that supports
complex queries, transactions, and has good Spring Boot integration.

## Decision
We will use PostgreSQL as our primary database.

## Consequences

### Positive
- Excellent Spring Boot/JPA support
- ACID compliance
- JSON support for flexible data
- Active community and ecosystem
- Free and open source

### Negative
- Requires separate installation/hosting
- More complex than embedded databases
- Need to manage backups and scaling

## Alternatives Considered
- MySQL: Less feature-rich than PostgreSQL
- H2: Only suitable for development/testing
- MongoDB: Not ideal for relational data
```

## Testing Documentation

### Test Documentation Standards

```java
/**
 * Unit tests for UserService.
 * Tests cover user creation, retrieval, update, and deletion operations.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    /**
     * Test that findById returns user when user exists in database.
     * Given: A user with ID 1 exists
     * When: findById(1) is called
     * Then: Returns the user wrapped in Optional
     */
    @Test
    @DisplayName("Should return user when user exists")
    void findById_WhenUserExists_ReturnsUser() {
        // Given
        Long userId = 1L;
        User user = createTestUser(userId, "test@example.com");
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // When
        Optional<User> result = userService.findById(userId);

        // Then
        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("test@example.com");
    }
}
```

## Git Commit Documentation

### Commit Message Format

```
<type>(<scope>): <subject>

<body>

<footer>
```

### Examples

```
feat(user): add email verification functionality

Implement email verification process for new user registrations.
Users receive verification email upon registration and must verify
before account activation.

Closes #123
```

```
fix(auth): resolve JWT token expiration issue

Fix bug where JWT tokens were expiring immediately due to
incorrect time unit calculation in JwtUtil class.

Fixes #456
```

### Commit Types

- **feat**: New feature
- **fix**: Bug fix
- **docs**: Documentation changes
- **style**: Code style changes (formatting, missing semicolons, etc.)
- **refactor**: Code refactoring
- **test**: Adding or updating tests
- **chore**: Maintenance tasks (dependencies, build, etc.)
- **perf**: Performance improvements
- **ci**: CI/CD changes

## Documentation Maintenance

### Review Schedule

- **Weekly**: Update status files and progress
- **Monthly**: Review and update guides
- **Quarterly**: Review architecture documentation
- **Annually**: Full documentation audit

### Documentation Checklist

Before committing code changes:

- [ ] Update relevant JavaDoc comments
- [ ] Update OpenAPI annotations for API changes
- [ ] Update README if features added/changed
- [ ] Update architecture docs for significant changes
- [ ] Update configuration documentation
- [ ] Add/update tests with proper documentation
- [ ] Update CHANGELOG.md
- [ ] Check documentation builds successfully

### Documentation Tools

- **JavaDoc**: Generate with `mvn javadoc:javadoc`
- **OpenAPI**: Access at `/swagger-ui.html` when running
- **Markdown**: Preview with VS Code or IntelliJ IDEA
- **PlantUML**: For architecture diagrams

## Best Practices

### Do's
✅ Keep documentation close to code
✅ Update docs with code changes
✅ Use examples in documentation
✅ Write for your audience (developers, ops, users)
✅ Keep it concise and clear
✅ Use diagrams for complex concepts
✅ Version your documentation

### Don'ts
❌ Don't duplicate information
❌ Don't write obvious comments
❌ Don't let docs get stale
❌ Don't assume knowledge
❌ Don't use jargon without explanation
❌ Don't neglect API documentation
❌ Don't skip example code

---

**Last Updated**: 2025-10-08
