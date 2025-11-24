# Diagram and Workflow Template

> Use this template to document workflows and create visual diagrams.

## [Workflow Name]

### Overview
Brief description of the workflow and when it occurs.

### Participants
- **Actor 1**: [Role description]
- **Actor 2**: [Role description]
- **System Component 1**: [Component description]
- **System Component 2**: [Component description]

---

## Sequence Diagram

### [Specific Flow Name]

```mermaid
sequenceDiagram
    participant Client
    participant Controller
    participant Service
    participant Repository
    participant Database

    Client->>Controller: POST /api/v1/users
    activate Controller

    Controller->>Controller: Validate request
    Controller->>Service: createUser(request)
    activate Service

    Service->>Service: Apply business logic
    Service->>Repository: save(user)
    activate Repository

    Repository->>Database: INSERT INTO users
    Database-->>Repository: User entity
    deactivate Repository

    Repository-->>Service: Saved user
    Service-->>Controller: UserResponse
    deactivate Service

    Controller-->>Client: 201 Created
    deactivate Controller
```

### Flow Description

1. **Client Request**: Client sends POST request with user data
2. **Validation**: Controller validates request using Bean Validation
3. **Business Logic**: Service applies business rules
4. **Persistence**: Repository saves to database
5. **Response**: Success response returned to client

---

## Activity Diagram

### [Process Name]

```mermaid
flowchart TD
    Start([Start: API Request]) --> Validate{Validate<br/>Request}
    Validate -->|Invalid| Return400[Return 400<br/>Bad Request]
    Validate -->|Valid| Authenticate{Authenticated?}

    Authenticate -->|No| Return401[Return 401<br/>Unauthorized]
    Authenticate -->|Yes| Authorize{Authorized?}

    Authorize -->|No| Return403[Return 403<br/>Forbidden]
    Authorize -->|Yes| BusinessLogic[Execute<br/>Business Logic]

    BusinessLogic --> Database[(Database<br/>Operation)]
    Database --> Success{Success?}

    Success -->|No| Return500[Return 500<br/>Server Error]
    Success -->|Yes| Return200[Return 200<br/>Success]

    Return400 --> End([End])
    Return401 --> End
    Return403 --> End
    Return500 --> End
    Return200 --> End
```

---

## Class Diagram

### [Module Name] Structure

```mermaid
classDiagram
    class UserController {
        -UserService userService
        +createUser(CreateUserRequest) ResponseEntity
        +getUserById(Long) ResponseEntity
        +updateUser(Long, UpdateUserRequest) ResponseEntity
        +deleteUser(Long) void
    }

    class UserService {
        -UserRepository userRepository
        -UserMapper userMapper
        +createUser(CreateUserRequest) UserResponse
        +findById(Long) UserResponse
        +updateUser(Long, UpdateUserRequest) UserResponse
        +deleteUser(Long) void
    }

    class UserRepository {
        <<interface>>
        +findById(Long) Optional~User~
        +findByEmail(String) Optional~User~
        +save(User) User
        +deleteById(Long) void
    }

    class User {
        -Long id
        -String name
        -String email
        -String password
        -UserRole role
        -LocalDateTime createdAt
    }

    class CreateUserRequest {
        -String name
        -String email
        -String password
    }

    class UserResponse {
        -Long id
        -String name
        -String email
        -UserRole role
    }

    UserController --> UserService : uses
    UserService --> UserRepository : uses
    UserRepository --> User : manages
    UserController ..> CreateUserRequest : receives
    UserController ..> UserResponse : returns
    UserService ..> UserResponse : returns
```

---

## Component Diagram

### System Architecture

```mermaid
graph TB
    subgraph "Presentation Layer"
        Controller[REST Controllers]
    end

    subgraph "Business Layer"
        Service[Services]
        Validation[Validators]
        Events[Event Handlers]
    end

    subgraph "Data Layer"
        Repository[Repositories]
        Cache[Cache Manager]
    end

    subgraph "External"
        DB[(PostgreSQL)]
        Redis[(Redis Cache)]
        Queue[Message Queue]
    end

    Controller --> Service
    Service --> Validation
    Service --> Events
    Service --> Repository
    Repository --> Cache
    Cache --> Redis
    Repository --> DB
    Events --> Queue
```

---

## State Diagram

### [Entity] Lifecycle

```mermaid
stateDiagram-v2
    [*] --> Draft : Create
    Draft --> PendingReview : Submit
    PendingReview --> Approved : Approve
    PendingReview --> Rejected : Reject
    Rejected --> Draft : Revise
    Approved --> Published : Publish
    Published --> Archived : Archive
    Archived --> [*]

    note right of Draft
        Initial state
        Editable by creator
    end note

    note right of Approved
        Ready for publication
        Cannot be edited
    end note
```

### State Transitions

| From State | To State | Action | Permitted Roles |
|------------|----------|--------|-----------------|
| Draft | PendingReview | submit() | CREATOR |
| PendingReview | Approved | approve() | ADMIN |
| PendingReview | Rejected | reject() | ADMIN |
| Rejected | Draft | revise() | CREATOR |
| Approved | Published | publish() | ADMIN |
| Published | Archived | archive() | ADMIN |

---

## Deployment Diagram

### Production Environment

```mermaid
graph LR
    subgraph "Client"
        Browser[Web Browser]
        Mobile[Mobile App]
    end

    subgraph "Load Balancer"
        LB[Load Balancer]
    end

    subgraph "Application Tier"
        App1[Spring Boot<br/>Instance 1]
        App2[Spring Boot<br/>Instance 2]
        App3[Spring Boot<br/>Instance 3]
    end

    subgraph "Data Tier"
        DB[(PostgreSQL<br/>Primary)]
        DBR[(PostgreSQL<br/>Replica)]
        Redis[(Redis<br/>Cluster)]
    end

    subgraph "Message Queue"
        Kafka[Kafka<br/>Cluster]
    end

    Browser --> LB
    Mobile --> LB
    LB --> App1
    LB --> App2
    LB --> App3
    App1 --> DB
    App2 --> DB
    App3 --> DB
    DB --> DBR
    App1 --> Redis
    App2 --> Redis
    App3 --> Redis
    App1 --> Kafka
    App2 --> Kafka
    App3 --> Kafka
```

---

## Data Flow Diagram

### Authentication Flow

```mermaid
flowchart LR
    User([User]) -->|1. Login Request| Auth[Authentication<br/>Controller]
    Auth -->|2. Validate Credentials| Service[Auth Service]
    Service -->|3. Query User| DB[(Database)]
    DB -->|4. User Data| Service
    Service -->|5. Verify Password| BCrypt[BCrypt]
    BCrypt -->|6. Password Valid| Service
    Service -->|7. Generate Token| JWT[JWT Util]
    JWT -->|8. JWT Token| Service
    Service -->|9. Token Response| Auth
    Auth -->|10. Return Token| User
```

### Steps:
1. User submits login credentials
2. Controller passes to authentication service
3. Service queries database for user
4. Database returns user data
5. Service verifies password with BCrypt
6. BCrypt confirms password validity
7. Service requests JWT generation
8. JWT utility creates token
9. Service returns token to controller
10. Controller sends token to user

---

## Error Handling Flow

```mermaid
flowchart TD
    Request[Incoming Request] --> Try{Try<br/>Processing}
    Try -->|Success| Return[Return Response]
    Try -->|Exception| Catch{Exception<br/>Type?}

    Catch -->|Validation| Valid[ValidationException]
    Catch -->|Not Found| NotFound[NotFoundException]
    Catch -->|Business| Business[BusinessException]
    Catch -->|Other| Generic[RuntimeException]

    Valid --> Handler[@ControllerAdvice<br/>Exception Handler]
    NotFound --> Handler
    Business --> Handler
    Generic --> Handler

    Handler -->|400| Response400[400 Bad Request]
    Handler -->|404| Response404[404 Not Found]
    Handler -->|422| Response422[422 Unprocessable]
    Handler -->|500| Response500[500 Server Error]

    Response400 --> Log[Log Error]
    Response404 --> Log
    Response422 --> Log
    Response500 --> Log

    Log --> Client[Return to Client]
```

---

## Caching Strategy

```mermaid
flowchart TD
    Request[API Request] --> Cache{Check<br/>Cache}
    Cache -->|Hit| Return1[Return Cached<br/>Data]
    Cache -->|Miss| DB[(Database<br/>Query)]
    DB --> Store[Store in<br/>Cache]
    Store --> Return2[Return Fresh<br/>Data]

    Update[Update Operation] --> Evict[Evict Cache]
    Evict --> DBUpdate[(Update<br/>Database)]
    DBUpdate --> Complete[Complete]
```

**Cache Levels**:
1. **L1 - Caffeine (Local)**: 1000 entries, 10 min TTL
2. **L2 - Redis (Distributed)**: 10000 entries, 1 hour TTL

---

## Best Practices

1. **Keep diagrams simple**: Focus on one aspect per diagram
2. **Use consistent notation**: Follow standard diagram conventions
3. **Update regularly**: Keep diagrams in sync with code
4. **Add annotations**: Explain complex parts
5. **Version diagrams**: Track changes over time

---

## Tools

- **Mermaid**: Text-based diagrams (recommended)
- **PlantUML**: UML diagram tool
- **Draw.io**: Visual diagram editor
- **Lucidchart**: Online diagramming tool

---

**Last Updated**: 2025-10-08
