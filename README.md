# Java Spring Boot REST API Boilerplate

A production-ready Java Spring Boot boilerplate for building scalable REST APIs with enterprise-grade patterns, comprehensive security, and AI-friendly architecture.

## 🚀 Quick Start

```bash
# Clone the repository
git clone [repository-url]
cd backend-java-spring-boot

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# Access API documentation
open http://localhost:8080/swagger-ui.html
```

## ✨ Features

### Core Features
- ✅ **Layered Architecture**: Clean separation with Controller/Service/Repository/Model
- ✅ **RESTful API**: Complete REST API with best practices
- ✅ **Spring Security**: JWT authentication and role-based authorization
- ✅ **Data Persistence**: Spring Data JPA with PostgreSQL
- ✅ **API Documentation**: Interactive Swagger UI with Springdoc OpenAPI
- ✅ **Validation**: Bean Validation with custom validators
- ✅ **Exception Handling**: Global exception handling
- ✅ **Logging**: Structured logging with SLF4J and Logback

### Advanced Features
- ⚡ **Caching**: Redis (distributed) and Caffeine (local)
- 🔄 **Async Processing**: @Async support with custom thread pools
- 📨 **Message Queuing**: Kafka and RabbitMQ integration
- ⏰ **Scheduled Tasks**: @Scheduled tasks
- 📁 **File Handling**: File upload/download with validation
- ✉️ **Email Service**: Async email sending
- 🔌 **WebSockets**: Real-time communication patterns
- 📡 **Event-Driven**: Spring Events for decoupled communication

### Development Features
- 🧪 **Testing**: Unit, integration, and e2e test patterns
- 📊 **Monitoring**: Spring Boot Actuator with custom metrics
- 🐳 **Docker**: Docker and Docker Compose support
- 🔄 **Migrations**: Flyway for version-controlled schema changes
- 🌍 **Profiles**: Dev, staging, production configurations
- ✅ **Code Quality**: Checkstyle, SpotBugs, PMD

## 🛠️ Tech Stack

| Category | Technology |
|----------|-----------|
| **Runtime** | Java 21 LTS |
| **Framework** | Spring Boot 3.x |
| **Build Tool** | Maven |
| **Database** | PostgreSQL (default) |
| **ORM** | Spring Data JPA + Hibernate |
| **Authentication** | Spring Security + JWT |
| **API Docs** | Springdoc OpenAPI |
| **Testing** | JUnit 5, Mockito, Spring Boot Test |
| **Caching** | Redis, Caffeine |
| **Messaging** | Kafka, RabbitMQ |
| **Deployment** | Docker, Kubernetes |
| **Monitoring** | Actuator, Micrometer |

## 📋 Prerequisites

- **Java 21** or higher ([Download](https://adoptium.net/))
- **Maven 3.8+** ([Download](https://maven.apache.org/download.cgi))
- **PostgreSQL 14+** ([Download](https://www.postgresql.org/download/)) - Optional, H2 available for dev
- **Docker** (Optional) - For containerized deployment

## 🏗️ Building from Source

You don't need to build from source to use this boilerplate, but if you want to customize or contribute:

### Clone and Build

```bash
# Clone the repository
git clone [repository-url]
cd backend-java-spring-boot

# Build the project (skip tests for faster build)
mvn clean install -DskipTests

# Build with tests
mvn clean install

# Package as JAR
mvn clean package
```

### Run Locally

```bash
# Using Maven
mvn spring-boot:run

# Using Java directly
java -jar target/spring-boot-api-0.0.1-SNAPSHOT.jar

# With specific profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Verify Installation

```bash
# Check if application is running
curl http://localhost:8080/actuator/health

# Access Swagger UI
open http://localhost:8080/swagger-ui.html
```

## 🆘 Getting Help

Having trouble with the boilerplate? We're here to help!

### Documentation

- **[Getting Started Guide](docs/guides/getting-started.md)** - Step-by-step tutorial for first-time users
- **[Full Documentation](docs/index.md)** - Complete project documentation
- **[API Documentation](docs/architecture/api.md)** - API specifications and examples
- **[Troubleshooting Guide](docs/guides/troubleshooting.md)** - Common issues and solutions

### Community Support

- **Stack Overflow** - Tag your questions with `spring-boot` and `java`
- **GitHub Discussions** - [Ask questions and discuss features](discussions-url)
- **GitHub Issues** - [Report bugs and request features](issues-url)

### Before Asking for Help

1. **Search existing issues** - Your question might already be answered
2. **Check the documentation** - Especially the Getting Started and Troubleshooting guides
3. **Provide details** - Include Spring Boot version, Java version, and error messages
4. **Create a minimal reproducible example** - Helps us help you faster

### Reporting Issues

Found a bug? Please create an issue with:

- Clear description of the problem
- Steps to reproduce
- Expected vs actual behavior
- Environment details (Java version, OS, etc.)
- Stack traces or error messages

See our [Issue Template](.github/ISSUE_TEMPLATE.md) for more details.

## 📁 Project Structure

```
backend-java-spring-boot/
├── .ai/                    # AI-specific configuration
│   ├── context.yaml       # Project metadata
│   ├── mcp-config.json    # MCP server config
│   └── agent-instructions.md
├── .claude/                # Claude Code commands
│   ├── commands/          # Custom commands
│   └── output-style.md
├── docs/                   # Project documentation
│   ├── index.md           # Main documentation entry
│   ├── architecture/      # Architecture docs
│   ├── guides/            # Setup & deployment guides
│   ├── status/            # Current status tracking
│   ├── templates/         # Documentation templates
│   ├── session-management/ # AI session tracking
│   └── _working/          # Temporary work files
├── standards/              # Development standards
│   ├── coding.md          # Code conventions
│   ├── patterns.md        # Architectural patterns
│   ├── business-rules.md  # Domain logic
│   └── documentation.md   # Documentation standards
├── rules/                  # Spring Boot rules
│   ├── java-spring-boot-rules.md
│   └── questions.md
└── src/                    # Source code (to be created)
    ├── main/
    │   ├── java/
    │   └── resources/
    └── test/
```

## 🏗️ Architecture

This boilerplate follows a **layered architecture** pattern:

```
┌─────────────────────────────────────┐
│      Controller Layer (REST)        │  ← HTTP Requests/Responses
├─────────────────────────────────────┤
│         Service Layer               │  ← Business Logic
├─────────────────────────────────────┤
│       Repository Layer              │  ← Data Access
├─────────────────────────────────────┤
│         Model Layer                 │  ← Domain Entities
└─────────────────────────────────────┘
```

**Key Principles**:
- Single Source of Truth
- SOLID Principles
- High Cohesion, Low Coupling
- AI-Friendly Documentation

### Core Modules

| Module | Purpose | Example |
|--------|---------|---------|
| **config/** | Application configuration, security, caching | `SecurityConfig.java`, `CacheConfig.java` |
| **controller/** | REST API endpoints | `UserController.java` |
| **service/** | Business logic implementation | `UserService.java` |
| **repository/** | Data access layer | `UserRepository.java` |
| **model/entity/** | JPA domain entities | `User.java`, `Product.java` |
| **model/dto/** | Data transfer objects | `UserDTO.java`, `CreateUserRequest.java` |
| **security/** | Authentication & authorization | `JwtTokenProvider.java`, `SecurityFilter.java` |
| **exception/** | Custom exceptions & handlers | `GlobalExceptionHandler.java`, `UserNotFoundException.java` |
| **util/** | Utility classes | `DateUtil.java`, `ValidationUtil.java` |

## 📚 Documentation

| Document | Description |
|----------|-------------|
| [Project Overview](docs/index.md) | Complete project overview |
| [Setup Guide](docs/guides/setup.md) | Environment setup instructions |
| [Architecture](docs/architecture/overview.md) | System architecture details |
| [API Documentation](docs/architecture/api.md) | API specifications |
| [Coding Standards](standards/coding.md) | Code conventions |
| [Patterns](standards/patterns.md) | Architectural patterns |
| [Business Rules](standards/business-rules.md) | Domain logic |

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run with coverage
mvn verify

# Run specific test
mvn test -Dtest=UserServiceTest

# Run integration tests
mvn verify -P integration-tests
```

**Coverage Target**: 80%+

## 🚢 Deployment

### Docker

```bash
# Build image
docker build -t spring-boot-api .

# Run container
docker run -p 8080:8080 spring-boot-api

# Using docker-compose
docker-compose up
```

### Kubernetes

```bash
# Apply manifests
kubectl apply -f k8s/

# Check deployment
kubectl get pods
```

## 🔧 Configuration

Configuration files are located in `src/main/resources/`:

- `application.yml` - Main configuration
- `application-dev.yml` - Development profile
- `application-prod.yml` - Production profile

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `DB_HOST` | Database host | localhost |
| `DB_PORT` | Database port | 5432 |
| `DB_NAME` | Database name | myapp |
| `DB_USERNAME` | Database username | postgres |
| `DB_PASSWORD` | Database password | - |
| `JWT_SECRET` | JWT signing secret | - |
| `JWT_EXPIRATION` | Token expiration (ms) | 86400000 |

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Follow coding standards in `standards/coding.md`
4. Write tests for your changes
5. Ensure tests pass (`mvn test`)
6. Update documentation
7. Commit changes (`git commit -m 'feat: add amazing feature'`)
8. Push to branch (`git push origin feature/amazing-feature`)
9. Open a Pull Request

### Commit Message Format

Follow conventional commits:

```
<type>(<scope>): <subject>

feat: new feature
fix: bug fix
docs: documentation
style: formatting
refactor: code restructure
test: tests
chore: maintenance
```

## 📊 Status

- **Phase**: Documentation & Setup
- **Completion**: 20%
- **Next**: Core implementation

See [progress.yaml](docs/status/progress.yaml) for detailed status.

## 🤖 AI-Friendly

This boilerplate is designed for AI-assisted development:

- **MCP Integration**: Model Context Protocol for AI agents
- **Structured Documentation**: Machine-readable status tracking
- **Context Files**: AI behavior guidelines and project metadata
- **Clear Patterns**: Well-documented architectural patterns

## 📝 License

[MIT License](LICENSE)

## 🆘 Support

- **Documentation**: See [docs/index.md](docs/index.md)
- **Issues**: [GitHub Issues](issues-url)
- **Discussions**: [GitHub Discussions](discussions-url)

## 🙏 Acknowledgments

Built with:
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Spring Security](https://spring.io/projects/spring-security)
- [Springdoc OpenAPI](https://springdoc.org/)

---

**Made with ❤️ for the Java Spring Boot community**

**Last Updated**: 2025-10-08
