# Research Findings

> Document research findings and technical investigations here.

## Research Topics

### Java 21 Features for Spring Boot

**Date**: 2025-10-08

**Summary**: Investigated Java 21 features that can improve Spring Boot development

**Key Features**:

1. **Records**:
   - Perfect for DTOs (immutable by default)
   - Reduces boilerplate
   - Built-in equals/hashCode/toString

```java
public record UserResponse(Long id, String name, String email) {}
```

2. **Pattern Matching for switch**:
   - Cleaner conditional logic
   - Type-safe switching

```java
return switch (status) {
    case PENDING -> "Awaiting approval";
    case APPROVED -> "Ready";
    case REJECTED -> "Denied";
};
```

3. **Text Blocks**:
   - Multi-line strings
   - Perfect for SQL queries, JSON, etc.

```java
@Query("""
    SELECT u FROM User u
    WHERE u.active = true
    ORDER BY u.name
    """)
```

4. **Sealed Classes**:
   - Controlled inheritance
   - Better domain modeling

```java
public sealed interface PaymentMethod permits CreditCard, PayPal, BankTransfer {}
```

**Resources**:
- [Java 21 Release Notes](https://openjdk.org/projects/jdk/21/)
- [Spring Boot 3.x Java 21 Support](https://spring.io/blog)

**Conclusions**:
- Adopt records for all DTOs
- Use text blocks for JPQL queries
- Consider sealed classes for domain hierarchies

---

### Spring Boot 3.x New Features

**Date**: 2025-10-08

**Summary**: Key Spring Boot 3.x features and changes

**Major Changes**:

1. **Jakarta EE Migration**:
   - javax.* → jakarta.*
   - Affects imports across codebase

2. **Native Compilation**:
   - GraalVM native image support
   - Faster startup, lower memory

3. **Observability**:
   - Improved Micrometer integration
   - Better metrics and tracing

4. **HTTP Interface Clients**:
   - Declarative HTTP clients
   - Alternative to RestTemplate

**Resources**:
- [Spring Boot 3.0 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide)
- [What's New in Spring Boot 3](https://spring.io/blog)

**Conclusions**:
- Use jakarta.* imports
- Consider native compilation for production
- Leverage new observability features

---

### PostgreSQL vs MySQL for Spring Boot

**Date**: 2025-10-08

**Summary**: Comparison for choosing default database

**Comparison**:

| Feature | PostgreSQL | MySQL |
|---------|-----------|-------|
| ACID Compliance | ✅ Full | ✅ Full (InnoDB) |
| JSON Support | ✅ Excellent | ⚠️ Basic |
| Full-Text Search | ✅ Native | ⚠️ Limited |
| Window Functions | ✅ Yes | ✅ Yes |
| Common Table Expressions | ✅ Yes | ✅ Yes |
| Extensibility | ✅ Excellent | ⚠️ Limited |
| Performance (Read) | ✅ Good | ✅ Excellent |
| Performance (Write) | ✅ Excellent | ✅ Good |
| Spring Boot Support | ✅ Excellent | ✅ Excellent |

**Decision**: PostgreSQL
- Better for complex queries
- Superior JSON support
- More extensible
- Industry standard for modern apps

---

### JWT vs Session Authentication

**Date**: 2025-10-08

**Summary**: Authentication strategy evaluation

**JWT Advantages**:
- ✅ Stateless (no server-side storage)
- ✅ Scalable (works across multiple servers)
- ✅ Mobile-friendly
- ✅ Microservices-ready
- ✅ Contains user data (reduces DB queries)

**JWT Disadvantages**:
- ❌ Can't revoke before expiration (without additional infrastructure)
- ❌ Token size larger than session ID
- ❌ Need to handle token refresh

**Session Advantages**:
- ✅ Easy revocation
- ✅ Smaller payload
- ✅ Simpler implementation

**Session Disadvantages**:
- ❌ Requires server-side storage
- ❌ Harder to scale
- ❌ Sticky sessions needed for load balancing

**Decision**: JWT
- Better for REST APIs
- Easier to scale
- Modern standard
- Can add refresh token for revocation

---

## Research Template

```markdown
### [Research Topic]

**Date**: YYYY-MM-DD

**Summary**: Brief summary

**Key Findings**:
1. Finding 1
2. Finding 2

**Resources**:
- [Resource 1](url)
- [Resource 2](url)

**Conclusions**:
- Conclusion 1
- Conclusion 2
```

---

**Last Updated**: 2025-10-08
