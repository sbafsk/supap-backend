# Review Checklist

> Use this checklist before considering a feature or module complete.

## Code Review Checklist

### Code Quality

#### Functionality
- [ ] Code accomplishes intended functionality
- [ ] Edge cases are handled
- [ ] Error handling is comprehensive
- [ ] Business logic is in service layer, not controller
- [ ] No hard-coded values (use configuration)

#### Code Style
- [ ] Follows `standards/coding.md`
- [ ] Consistent naming conventions
- [ ] Proper indentation and formatting
- [ ] No commented-out code
- [ ] No debug statements or print statements

#### Design Patterns
- [ ] Follows layered architecture
- [ ] Uses appropriate design patterns from `standards/patterns.md`
- [ ] High cohesion, low coupling
- [ ] SOLID principles applied
- [ ] No code duplication (DRY principle)

#### Dependencies
- [ ] Uses constructor injection (not field injection)
- [ ] Proper use of Spring annotations
- [ ] No circular dependencies
- [ ] Dependencies are necessary and justified

### Documentation

#### Code Documentation
- [ ] All public classes have JavaDoc
- [ ] All public methods have JavaDoc
- [ ] Complex logic has explanatory comments
- [ ] JavaDoc includes @param, @return, @throws
- [ ] No outdated comments

#### API Documentation
- [ ] OpenAPI annotations complete (@Operation, @ApiResponse)
- [ ] Request/response schemas documented
- [ ] Authentication requirements specified
- [ ] Example requests/responses provided
- [ ] Error responses documented

#### Project Documentation
- [ ] README updated if needed
- [ ] Architecture docs updated if design changed
- [ ] API documentation updated
- [ ] Configuration changes documented
- [ ] Migration guide updated if breaking changes

### Testing

#### Test Coverage
- [ ] Unit tests for all service methods
- [ ] Integration tests for API endpoints
- [ ] Test coverage ≥ 80%
- [ ] Edge cases tested
- [ ] Error scenarios tested

#### Test Quality
- [ ] Tests follow AAA pattern (Arrange, Act, Assert)
- [ ] Clear test names that describe what's being tested
- [ ] Tests are independent (can run in any order)
- [ ] No test code duplication
- [ ] Mocks used appropriately

#### Test Execution
- [ ] All tests pass locally
- [ ] Tests pass in CI/CD pipeline
- [ ] No flaky tests
- [ ] Performance tests if applicable

### Security

#### Authentication & Authorization
- [ ] Endpoints have proper @PreAuthorize annotations
- [ ] Sensitive operations require authentication
- [ ] Role-based access control implemented
- [ ] No hardcoded credentials

#### Data Protection
- [ ] Input validation on all endpoints
- [ ] SQL injection prevention (parameterized queries)
- [ ] XSS prevention (output encoding)
- [ ] Sensitive data encrypted
- [ ] Passwords properly hashed (BCrypt)

#### Security Best Practices
- [ ] OWASP Top 10 considerations addressed
- [ ] CORS configured properly
- [ ] CSRF protection where needed
- [ ] No sensitive data in logs
- [ ] No stack traces in production responses

### Performance

#### Database
- [ ] Proper indexes on queried columns
- [ ] N+1 query problems avoided
- [ ] Pagination for large result sets
- [ ] Appropriate fetch strategies (LAZY/EAGER)
- [ ] Database transactions properly scoped

#### Caching
- [ ] Frequently accessed data cached
- [ ] Cache invalidation strategy implemented
- [ ] Cache keys are meaningful
- [ ] TTL configured appropriately

#### Resource Management
- [ ] No resource leaks (connections, streams, etc.)
- [ ] Async processing for long operations
- [ ] Thread pool configured if using @Async
- [ ] Appropriate timeout configurations

### Configuration

#### Application Properties
- [ ] Environment-specific configs separated
- [ ] Sensitive values externalized
- [ ] Default values provided
- [ ] Configuration properties documented
- [ ] Property validation where needed

#### Profiles
- [ ] Dev, staging, prod profiles configured
- [ ] Profile-specific properties correct
- [ ] No production configs in dev profile

### Database

#### Schema
- [ ] Migration scripts created (Flyway)
- [ ] Migration scripts versioned correctly
- [ ] Rollback scripts provided if needed
- [ ] Foreign keys defined properly
- [ ] Indexes created for performance

#### Entities
- [ ] JPA annotations correct
- [ ] Entity relationships properly mapped
- [ ] Cascade operations configured correctly
- [ ] No bidirectional relationships without @JsonIgnore
- [ ] Proper equals/hashCode implementation

### Error Handling

#### Exception Handling
- [ ] Custom exceptions for business errors
- [ ] Global exception handler (@ControllerAdvice)
- [ ] Consistent error response format
- [ ] Appropriate HTTP status codes
- [ ] User-friendly error messages

#### Logging
- [ ] Appropriate log levels (ERROR, WARN, INFO, DEBUG)
- [ ] Sensitive data not logged
- [ ] Exceptions logged with stack traces
- [ ] Correlation IDs for request tracking
- [ ] Structured logging format

### API Design

#### RESTful Conventions
- [ ] Proper HTTP methods (GET, POST, PUT, PATCH, DELETE)
- [ ] Correct HTTP status codes
- [ ] Proper resource naming (plural nouns)
- [ ] Consistent URL structure
- [ ] API versioning (/api/v1)

#### Request/Response
- [ ] Request validation (@Valid)
- [ ] DTOs used (not exposing entities)
- [ ] Proper content types (application/json)
- [ ] Pagination for list endpoints
- [ ] Sorting and filtering supported

### Deployment

#### Build
- [ ] Project builds without errors
- [ ] No deprecated API usage
- [ ] Dependencies up to date
- [ ] Maven/Gradle configuration correct

#### Docker
- [ ] Dockerfile optimized (if applicable)
- [ ] docker-compose.yml correct (if applicable)
- [ ] Environment variables configured
- [ ] Health check configured

#### CI/CD
- [ ] Pipeline passes
- [ ] Code quality checks pass
- [ ] Security scans pass
- [ ] Build artifacts created correctly

## Pre-Release Checklist

### Code Freeze
- [ ] All planned features implemented
- [ ] All critical bugs fixed
- [ ] Code review completed
- [ ] All tests passing

### Documentation
- [ ] User documentation complete
- [ ] API documentation up to date
- [ ] Release notes prepared
- [ ] Migration guide (if breaking changes)

### Testing
- [ ] All automated tests passing
- [ ] Manual testing completed
- [ ] Performance testing done
- [ ] Security testing completed

### Deployment
- [ ] Database migrations tested
- [ ] Environment configs verified
- [ ] Rollback plan prepared
- [ ] Monitoring configured

### Communication
- [ ] Stakeholders notified
- [ ] Changelog published
- [ ] Documentation published
- [ ] Team briefed

## Sign-Off

**Reviewed By**: ___________________

**Date**: ___________________

**Approved**: [ ] Yes [ ] No

**Comments**:
```
[Add any comments or concerns]
```

---

**Last Updated**: 2025-10-08
