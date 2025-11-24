# API Documentation Command

> Rationale: Comprehensive API documentation is critical for Java Spring Boot REST APIs.

## When to Use
- After creating new REST endpoints
- When API contracts change
- Before external API releases
- During API versioning

## Step-by-Step
1. Endpoint Inventory: list all REST endpoints with HTTP methods
2. Request/Response: document request bodies, response formats, status codes
3. Authentication: document security requirements (JWT, OAuth2, etc.)
4. Examples: provide curl examples and response samples
5. Error Handling: document error responses and codes
6. OpenAPI: ensure Springdoc annotations are complete

## Example Invocation
- "/api-docs: generate documentation for UserController endpoints"
- "/api-docs: update API docs for authentication changes"

## Output
Generate or update `docs/architecture/api.md` with:
- Complete endpoint reference
- Request/response schemas
- Authentication details
- Example requests (curl, Postman)
- Error response catalog
- OpenAPI/Swagger link
