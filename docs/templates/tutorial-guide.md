# Tutorial Guide Template

> Use this template to create step-by-step tutorials for implementing features.

## Tutorial: [Feature Name]

### Overview
Brief description of what you'll learn and build in this tutorial.

**What You'll Build**: [Description]

**What You'll Learn**:
- Concept 1
- Concept 2
- Concept 3

**Prerequisites**:
- Java 21 installed
- Maven 3.8+ installed
- IDE (IntelliJ IDEA, Eclipse, or VS Code)
- Basic understanding of Spring Boot
- PostgreSQL running locally (optional)

**Time to Complete**: [X] minutes

### Step 1: [First Step Title]

**Goal**: [What this step accomplishes]

#### Implementation

1. Create the entity class:

```java
package com.company.project.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String name;
}
```

2. Explanation of the code:
   - `@Entity`: Marks this as a JPA entity
   - `@Table`: Specifies the database table name
   - `@Id` and `@GeneratedValue`: Configure the primary key
   - Lombok annotations reduce boilerplate code

3. Test your code:

```java
// Simple test to verify entity creation
User user = User.builder()
    .email("test@example.com")
    .name("Test User")
    .build();
```

**Checkpoint**: At this point, you should have a User entity created.

### Step 2: [Second Step Title]

**Goal**: [What this step accomplishes]

#### Implementation

1. Create the repository interface:

```java
package com.company.project.repository;

import com.company.project.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
```

2. Explanation:
   - Extends `JpaRepository` for CRUD operations
   - Custom query methods using Spring Data naming conventions
   - No implementation needed - Spring Data generates it

**Checkpoint**: You can now perform database operations.

### Step 3: [Third Step Title]

**Goal**: [What this step accomplishes]

#### Implementation

1. Create DTOs:

```java
// Request DTO
public record CreateUserRequest(
    @NotBlank String name,
    @Email String email
) {}

// Response DTO
public record UserResponse(
    Long id,
    String name,
    String email
) {}
```

2. Create service class:

```java
@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        log.info("Creating user: {}", request.email());

        User user = User.builder()
            .name(request.name())
            .email(request.email())
            .build();

        User savedUser = userRepository.save(user);

        return new UserResponse(
            savedUser.getId(),
            savedUser.getName(),
            savedUser.getEmail()
        );
    }
}
```

**Checkpoint**: Business logic is now implemented.

### Step 4: [Fourth Step Title]

**Goal**: Create REST API endpoints

#### Implementation

1. Create controller:

```java
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(
        @Valid @RequestBody CreateUserRequest request
    ) {
        UserResponse user = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
```

2. Test the endpoint:

```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com"}'
```

**Expected Response**:
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com"
}
```

**Checkpoint**: Your API endpoint is now working!

### Step 5: [Testing]

**Goal**: Add tests to verify functionality

#### Implementation

1. Create unit test:

```java
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void createUser_Success() {
        // Given
        CreateUserRequest request = new CreateUserRequest("John", "john@example.com");
        User user = User.builder().id(1L).name("John").email("john@example.com").build();

        when(userRepository.save(any(User.class))).thenReturn(user);

        // When
        UserResponse response = userService.createUser(request);

        // Then
        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("John");
        verify(userRepository).save(any(User.class));
    }
}
```

2. Run tests:

```bash
mvn test
```

**Checkpoint**: Your code is now tested!

### Complete Code

<details>
<summary>Click to see complete implementation</summary>

```java
// Entity
@Entity
@Table(name = "users")
@Getter
@Setter
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
}

// Repository
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}

// Service
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        User user = User.builder()
            .name(request.name())
            .email(request.email())
            .build();
        User saved = userRepository.save(user);
        return new UserResponse(saved.getId(), saved.getName(), saved.getEmail());
    }
}

// Controller
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
    }
}
```
</details>

### What You Learned

- ✅ How to create JPA entities with proper annotations
- ✅ How to create Spring Data repositories
- ✅ How to implement service layer with business logic
- ✅ How to create REST controllers with proper HTTP methods
- ✅ How to use DTOs for request/response
- ✅ How to write unit tests for services

### Next Steps

- Add validation and error handling
- Implement update and delete operations
- Add pagination and sorting
- Implement authentication with JWT
- Add integration tests

### Troubleshooting

**Problem**: Entity not created in database
- **Solution**: Check that `spring.jpa.hibernate.ddl-auto` is set correctly
- **Solution**: Verify database connection in application.yml

**Problem**: Validation not working
- **Solution**: Ensure `@Valid` annotation on controller method
- **Solution**: Add `spring-boot-starter-validation` dependency

**Problem**: Repository methods not found
- **Solution**: Check package scanning in main application class
- **Solution**: Verify `@Repository` annotation present

### Additional Resources

- [Spring Data JPA Documentation](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Spring Boot Reference Guide](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Baeldung Spring Tutorials](https://www.baeldung.com/spring-tutorial)

---

**Last Updated**: 2025-10-08
