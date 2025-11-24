# API Documentation Template

> Use this template to document individual API endpoints or groups of related endpoints.

## Endpoint: [Endpoint Name]

### Overview
Brief description of what this endpoint does and when to use it.

### HTTP Method and Path
```
[METHOD] /api/v1/[resource]
```

### Authentication
- **Required**: Yes/No
- **Type**: JWT Bearer Token
- **Roles**: ADMIN, CLIENT, AGENCY (or specific roles)

### Request

#### Headers
```http
Content-Type: application/json
Authorization: Bearer {jwt_token}
```

#### Path Parameters
| Parameter | Type | Required | Description | Example |
|-----------|------|----------|-------------|---------|
| id | Long | Yes | Resource identifier | 123 |

#### Query Parameters
| Parameter | Type | Required | Default | Description | Example |
|-----------|------|----------|---------|-------------|---------|
| page | Integer | No | 0 | Page number | 0 |
| size | Integer | No | 20 | Page size | 20 |
| sort | String | No | id,asc | Sort order | name,desc |

#### Request Body

**Content-Type**: `application/json`

```java
public record CreateResourceRequest(
    @NotBlank
    @Size(min = 2, max = 100)
    String name,

    @Email
    String email,

    @NotNull
    ResourceType type
) {}
```

**Example**:
```json
{
  "name": "Example Resource",
  "email": "example@example.com",
  "type": "TYPE_A"
}
```

### Response

#### Success Response (200 OK / 201 Created)

```java
public record ResourceResponse(
    Long id,
    String name,
    String email,
    ResourceType type,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
```

**Example**:
```json
{
  "id": 123,
  "name": "Example Resource",
  "email": "example@example.com",
  "type": "TYPE_A",
  "createdAt": "2025-10-08T10:30:00",
  "updatedAt": "2025-10-08T10:30:00"
}
```

#### Error Responses

**400 Bad Request** - Invalid input
```json
{
  "status": 400,
  "message": "Validation failed",
  "timestamp": "2025-10-08T10:30:00",
  "errors": [
    {
      "field": "email",
      "message": "Email must be valid"
    }
  ]
}
```

**401 Unauthorized** - Authentication required
```json
{
  "status": 401,
  "message": "Authentication required",
  "timestamp": "2025-10-08T10:30:00"
}
```

**403 Forbidden** - Insufficient permissions
```json
{
  "status": 403,
  "message": "Insufficient permissions",
  "timestamp": "2025-10-08T10:30:00"
}
```

**404 Not Found** - Resource not found
```json
{
  "status": 404,
  "message": "Resource not found with id: 123",
  "timestamp": "2025-10-08T10:30:00"
}
```

**422 Unprocessable Entity** - Business rule violation
```json
{
  "status": 422,
  "message": "Email already exists",
  "timestamp": "2025-10-08T10:30:00"
}
```

**500 Internal Server Error** - Server error
```json
{
  "status": 500,
  "message": "An unexpected error occurred",
  "timestamp": "2025-10-08T10:30:00"
}
```

### Examples

#### cURL Request
```bash
curl -X POST http://localhost:8080/api/v1/resources \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1..." \
  -d '{
    "name": "Example Resource",
    "email": "example@example.com",
    "type": "TYPE_A"
  }'
```

#### Java RestTemplate
```java
RestTemplate restTemplate = new RestTemplate();
HttpHeaders headers = new HttpHeaders();
headers.setContentType(MediaType.APPLICATION_JSON);
headers.setBearerAuth(jwtToken);

CreateResourceRequest request = new CreateResourceRequest(
    "Example Resource",
    "example@example.com",
    ResourceType.TYPE_A
);

HttpEntity<CreateResourceRequest> entity = new HttpEntity<>(request, headers);
ResponseEntity<ResourceResponse> response = restTemplate.postForEntity(
    "http://localhost:8080/api/v1/resources",
    entity,
    ResourceResponse.class
);
```

#### Spring WebClient
```java
WebClient webClient = WebClient.create("http://localhost:8080");

CreateResourceRequest request = new CreateResourceRequest(
    "Example Resource",
    "example@example.com",
    ResourceType.TYPE_A
);

ResourceResponse response = webClient.post()
    .uri("/api/v1/resources")
    .header("Authorization", "Bearer " + jwtToken)
    .bodyValue(request)
    .retrieve()
    .bodyToMono(ResourceResponse.class)
    .block();
```

### Validation Rules

- `name`: Required, 2-100 characters
- `email`: Required, valid email format, must be unique
- `type`: Required, must be valid ResourceType enum value

### Business Rules

- [List any business rules that apply to this endpoint]
- [Example: Email must be unique across the system]
- [Example: Only admins can create resources of type PREMIUM]

### Rate Limiting

- **Authenticated**: 1000 requests per hour
- **Unauthenticated**: 100 requests per hour

### Related Endpoints

- `GET /api/v1/resources/{id}` - Get resource by ID
- `PUT /api/v1/resources/{id}` - Update resource
- `DELETE /api/v1/resources/{id}` - Delete resource
- `GET /api/v1/resources` - List all resources

### Implementation Notes

- [Any important implementation details]
- [Performance considerations]
- [Caching behavior]
- [Transaction handling]

### Changelog

| Date | Version | Changes |
|------|---------|---------|
| 2025-10-08 | 1.0 | Initial version |

---

**Note**: This template should be adapted based on your specific API requirements.
