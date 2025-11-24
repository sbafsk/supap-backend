# Terminology Template

> Use this template to define domain-specific terms and concepts.

## [Project/Domain] Terminology

### Core Concepts

#### [Term 1]
**Definition**: [Clear, concise definition]

**Context**: [When and where this term is used]

**Example**:
```java
// Code example showing the term in use
@Entity
public class User {
    // Example implementation
}
```

**Related Terms**: [Term A], [Term B], [Term C]

---

#### [Term 2]
**Definition**: [Clear, concise definition]

**Context**: [When and where this term is used]

**Example**:
```java
// Code example
@Service
public class UserService {
    // Example implementation
}
```

**Related Terms**: [Term X], [Term Y]

---

### Spring Boot Specific Terms

#### Entity
**Definition**: A Java class that represents a database table, annotated with `@Entity`

**Context**: Used in the Model layer for data persistence with JPA/Hibernate

**Example**:
```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
}
```

**Related Terms**: Repository, DTO, Model

---

#### Repository
**Definition**: An interface that extends Spring Data repository interfaces to provide database operations

**Context**: Used in the Repository layer for data access

**Example**:
```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
```

**Related Terms**: Entity, Service, JPA

---

#### Service
**Definition**: A class containing business logic, annotated with `@Service`

**Context**: Used in the Service layer to implement business rules and orchestrate operations

**Example**:
```java
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User createUser(CreateUserRequest request) {
        // Business logic
    }
}
```

**Related Terms**: Controller, Repository, Transaction

---

#### Controller
**Definition**: A class that handles HTTP requests and returns responses, annotated with `@RestController`

**Context**: Used in the Controller layer to expose REST API endpoints

**Example**:
```java
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
        // Handle request
    }
}
```

**Related Terms**: Service, DTO, REST API

---

#### DTO (Data Transfer Object)
**Definition**: An object used to transfer data between layers, typically for request/response payloads

**Context**: Used to decouple API contracts from internal entities

**Example**:
```java
public record UserResponse(
    Long id,
    String name,
    String email
) {}
```

**Related Terms**: Entity, Controller, Mapper

---

### Architecture Terms

#### Layered Architecture
**Definition**: An architectural pattern that separates concerns into distinct layers (Controller, Service, Repository, Model)

**Context**: The primary architectural pattern used in this boilerplate

**Layers**:
1. **Controller Layer**: HTTP request handling
2. **Service Layer**: Business logic
3. **Repository Layer**: Data access
4. **Model Layer**: Domain entities

**Benefits**:
- Clear separation of concerns
- Improved testability
- Better maintainability

---

#### Dependency Injection
**Definition**: A design pattern where dependencies are provided to a class rather than created within it

**Context**: Core Spring Framework concept, typically using constructor injection

**Example**:
```java
@Service
@RequiredArgsConstructor  // Lombok generates constructor
public class UserService {
    private final UserRepository userRepository;  // Injected dependency
}
```

**Related Terms**: IoC Container, Bean, Autowiring

---

### Security Terms

#### JWT (JSON Web Token)
**Definition**: A compact, URL-safe token format used for authentication and authorization

**Context**: Used for stateless authentication in the API

**Example**:
```java
String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...";
```

**Related Terms**: Authentication, Authorization, Bearer Token

---

#### Role-Based Access Control (RBAC)
**Definition**: An authorization approach where permissions are assigned based on user roles

**Context**: Used to control access to API endpoints

**Roles**:
- ADMIN: Full system access
- CLIENT: Standard user access
- AGENCY: Partner/agency access

**Example**:
```java
@PreAuthorize("hasRole('ADMIN')")
@DeleteMapping("/{id}")
public void deleteUser(@PathVariable Long id) {
    // Only admins can access
}
```

---

### Database Terms

#### JPA (Java Persistence API)
**Definition**: A Java specification for object-relational mapping (ORM)

**Context**: Used with Hibernate to map Java objects to database tables

**Related Terms**: Entity, Hibernate, Repository

---

#### Migration
**Definition**: A versioned database schema change script

**Context**: Used with Flyway to manage database schema evolution

**Example**:
```sql
-- V1__create_users_table.sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);
```

**Related Terms**: Flyway, Schema, Version Control

---

### Testing Terms

#### Unit Test
**Definition**: A test that verifies a single unit of code in isolation

**Context**: Used to test services and utility classes

**Example**:
```java
@Test
void createUser_Success() {
    // Test single method
}
```

**Related Terms**: Integration Test, Mocking, JUnit

---

#### Integration Test
**Definition**: A test that verifies multiple components working together

**Context**: Used to test API endpoints with real or test database

**Example**:
```java
@SpringBootTest
@AutoConfigureMockMvc
class UserControllerIntegrationTest {
    // Test with full Spring context
}
```

**Related Terms**: Unit Test, MockMvc, TestContainers

---

### API Terms

#### REST (Representational State Transfer)
**Definition**: An architectural style for designing networked applications using HTTP methods

**HTTP Methods**:
- GET: Retrieve resources
- POST: Create resources
- PUT: Update resources (full)
- PATCH: Update resources (partial)
- DELETE: Remove resources

**Related Terms**: RESTful, API, HTTP

---

#### OpenAPI / Swagger
**Definition**: A specification for describing REST APIs

**Context**: Used to generate interactive API documentation

**Example**:
```java
@Operation(summary = "Create new user")
@PostMapping
public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
    // Implementation
}
```

**Related Terms**: API Documentation, Springdoc

---

## Acronyms

| Acronym | Full Term | Definition |
|---------|-----------|------------|
| API | Application Programming Interface | Interface for software communication |
| CRUD | Create, Read, Update, Delete | Basic database operations |
| DTO | Data Transfer Object | Object for data transfer |
| IoC | Inversion of Control | Design principle |
| JPA | Java Persistence API | ORM specification |
| JWT | JSON Web Token | Authentication token format |
| ORM | Object-Relational Mapping | Database object mapping |
| RBAC | Role-Based Access Control | Authorization approach |
| REST | Representational State Transfer | API architectural style |
| SOLID | Single responsibility, Open-closed, Liskov substitution, Interface segregation, Dependency inversion | Design principles |

---

## References

- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Framework Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/)
- [Jakarta EE Specification](https://jakarta.ee/specifications/)

---

**Last Updated**: 2025-10-08
