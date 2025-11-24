# API Examples

Complete examples for testing all API endpoints with cURL, HTTPie, and JavaScript.

## User Management API

### Base URL

```
http://localhost:8080/api/v1
```

## Create User

### cURL

```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "active": true
  }'
```

### HTTPie

```bash
http POST :8080/api/v1/users \
  name="John Doe" \
  email="john.doe@example.com" \
  active:=true
```

### JavaScript (Fetch API)

```javascript
fetch('http://localhost:8080/api/v1/users', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    name: 'John Doe',
    email: 'john.doe@example.com',
    active: true
  })
})
.then(response => response.json())
.then(data => console.log(data))
.catch(error => console.error('Error:', error));
```

### Request Body

```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "active": true
}
```

### Response (201 Created)

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "active": true,
  "createdAt": "2025-10-14T10:30:00",
  "updatedAt": "2025-10-14T10:30:00"
}
```

### Error Response (400 Bad Request)

```json
{
  "status": 400,
  "message": "Email already exists: john.doe@example.com",
  "timestamp": "2025-10-14T10:30:00"
}
```

## Get All Users

### cURL

```bash
curl -X GET http://localhost:8080/api/v1/users \
  -H "Accept: application/json"
```

### HTTPie

```bash
http GET :8080/api/v1/users
```

### JavaScript (Fetch API)

```javascript
fetch('http://localhost:8080/api/v1/users')
  .then(response => response.json())
  .then(data => console.log(data))
  .catch(error => console.error('Error:', error));
```

### Response (200 OK)

```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "active": true,
    "createdAt": "2025-10-14T10:30:00",
    "updatedAt": "2025-10-14T10:30:00"
  },
  {
    "id": 2,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "active": true,
    "createdAt": "2025-10-14T11:15:00",
    "updatedAt": "2025-10-14T11:15:00"
  }
]
```

## Get User by ID

### cURL

```bash
curl -X GET http://localhost:8080/api/v1/users/1 \
  -H "Accept: application/json"
```

### HTTPie

```bash
http GET :8080/api/v1/users/1
```

### JavaScript (Fetch API)

```javascript
const userId = 1;
fetch(`http://localhost:8080/api/v1/users/${userId}`)
  .then(response => {
    if (!response.ok) {
      throw new Error('User not found');
    }
    return response.json();
  })
  .then(data => console.log(data))
  .catch(error => console.error('Error:', error));
```

### Response (200 OK)

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "active": true,
  "createdAt": "2025-10-14T10:30:00",
  "updatedAt": "2025-10-14T10:30:00"
}
```

### Error Response (404 Not Found)

```json
{
  "status": 404,
  "message": "User not found: 1",
  "timestamp": "2025-10-14T10:30:00"
}
```

## Update User

### cURL

```bash
curl -X PUT http://localhost:8080/api/v1/users/1 \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "name": "John Smith",
    "email": "john.smith@example.com",
    "active": true
  }'
```

### HTTPie

```bash
http PUT :8080/api/v1/users/1 \
  name="John Smith" \
  email="john.smith@example.com" \
  active:=true
```

### JavaScript (Fetch API)

```javascript
const userId = 1;
fetch(`http://localhost:8080/api/v1/users/${userId}`, {
  method: 'PUT',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    name: 'John Smith',
    email: 'john.smith@example.com',
    active: true
  })
})
.then(response => response.json())
.then(data => console.log(data))
.catch(error => console.error('Error:', error));
```

### Request Body

```json
{
  "name": "John Smith",
  "email": "john.smith@example.com",
  "active": true
}
```

### Response (200 OK)

```json
{
  "id": 1,
  "name": "John Smith",
  "email": "john.smith@example.com",
  "active": true,
  "createdAt": "2025-10-14T10:30:00",
  "updatedAt": "2025-10-14T14:45:00"
}
```

## Delete User

### cURL

```bash
curl -X DELETE http://localhost:8080/api/v1/users/1 \
  -H "Accept: application/json"
```

### HTTPie

```bash
http DELETE :8080/api/v1/users/1
```

### JavaScript (Fetch API)

```javascript
const userId = 1;
fetch(`http://localhost:8080/api/v1/users/${userId}`, {
  method: 'DELETE'
})
.then(response => {
  if (response.status === 204) {
    console.log('User deleted successfully');
  }
})
.catch(error => console.error('Error:', error));
```

### Response (204 No Content)

No response body. HTTP status 204 indicates successful deletion.

### Error Response (404 Not Found)

```json
{
  "status": 404,
  "message": "User not found: 1",
  "timestamp": "2025-10-14T10:30:00"
}
```

## Pagination Examples

### Get Users with Pagination

```bash
# Get first page (20 users per page)
curl "http://localhost:8080/api/v1/users?page=0&size=20"

# Get second page
curl "http://localhost:8080/api/v1/users?page=1&size=20"

# Custom page size
curl "http://localhost:8080/api/v1/users?page=0&size=50"
```

### Response with Pagination

```json
{
  "content": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john.doe@example.com",
      "active": true,
      "createdAt": "2025-10-14T10:30:00",
      "updatedAt": "2025-10-14T10:30:00"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20,
    "sort": {
      "sorted": false,
      "unsorted": true,
      "empty": true
    },
    "offset": 0,
    "paged": true,
    "unpaged": false
  },
  "totalPages": 5,
  "totalElements": 100,
  "last": false,
  "first": true,
  "size": 20,
  "number": 0,
  "numberOfElements": 20,
  "empty": false
}
```

## Sorting Examples

### Sort by Name (Ascending)

```bash
curl "http://localhost:8080/api/v1/users?sort=name,asc"
```

### Sort by Name (Descending)

```bash
curl "http://localhost:8080/api/v1/users?sort=name,desc"
```

### Multiple Sort Fields

```bash
curl "http://localhost:8080/api/v1/users?sort=active,desc&sort=name,asc"
```

### Pagination + Sorting

```bash
curl "http://localhost:8080/api/v1/users?page=0&size=20&sort=createdAt,desc"
```

## Search/Filter Examples

### Find User by Email

```bash
curl "http://localhost:8080/api/v1/users/search?email=john.doe@example.com"
```

### Find Active Users

```bash
curl "http://localhost:8080/api/v1/users/search?active=true"
```

### Complex Search

```bash
curl "http://localhost:8080/api/v1/users/search?name=John&active=true&page=0&size=10"
```

## Batch Operations

### Create Multiple Users

```bash
curl -X POST http://localhost:8080/api/v1/users/batch \
  -H "Content-Type: application/json" \
  -d '[
    {
      "name": "User One",
      "email": "user1@example.com",
      "active": true
    },
    {
      "name": "User Two",
      "email": "user2@example.com",
      "active": true
    }
  ]'
```

### Bulk Delete

```bash
curl -X DELETE http://localhost:8080/api/v1/users/batch \
  -H "Content-Type: application/json" \
  -d '[1, 2, 3, 4, 5]'
```

## Health Check

### Actuator Health Endpoint

```bash
# Basic health check
curl http://localhost:8080/actuator/health

# Detailed health check
curl http://localhost:8080/actuator/health/details
```

### Response

```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP",
      "details": {
        "database": "PostgreSQL",
        "validationQuery": "isValid()"
      }
    },
    "diskSpace": {
      "status": "UP",
      "details": {
        "total": 500000000000,
        "free": 250000000000,
        "threshold": 10485760
      }
    }
  }
}
```

## Authentication Examples (with JWT)

### Login

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john.doe@example.com",
    "password": "password123"
  }'
```

### Response

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "expiresIn": 86400
}
```

### Authenticated Request

```bash
curl -X GET http://localhost:8080/api/v1/users \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

## Error Responses

### Validation Error (400)

```json
{
  "status": 400,
  "message": "Validation failed",
  "errors": [
    {
      "field": "email",
      "message": "Email must be valid"
    },
    {
      "field": "name",
      "message": "Name must be between 2 and 100 characters"
    }
  ],
  "timestamp": "2025-10-14T10:30:00"
}
```

### Unauthorized (401)

```json
{
  "status": 401,
  "message": "Unauthorized: Invalid or expired token",
  "timestamp": "2025-10-14T10:30:00"
}
```

### Forbidden (403)

```json
{
  "status": 403,
  "message": "Forbidden: Insufficient permissions",
  "timestamp": "2025-10-14T10:30:00"
}
```

### Not Found (404)

```json
{
  "status": 404,
  "message": "User not found: 99",
  "timestamp": "2025-10-14T10:30:00"
}
```

### Internal Server Error (500)

```json
{
  "status": 500,
  "message": "An unexpected error occurred",
  "timestamp": "2025-10-14T10:30:00"
}
```

## Postman Collection

### Import Collection

Save this as `spring-boot-api.postman_collection.json`:

```json
{
  "info": {
    "name": "Spring Boot API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Users",
      "item": [
        {
          "name": "Get All Users",
          "request": {
            "method": "GET",
            "url": "{{base_url}}/api/v1/users"
          }
        },
        {
          "name": "Get User by ID",
          "request": {
            "method": "GET",
            "url": "{{base_url}}/api/v1/users/{{user_id}}"
          }
        },
        {
          "name": "Create User",
          "request": {
            "method": "POST",
            "url": "{{base_url}}/api/v1/users",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"name\": \"John Doe\",\n  \"email\": \"john.doe@example.com\",\n  \"active\": true\n}"
            }
          }
        },
        {
          "name": "Update User",
          "request": {
            "method": "PUT",
            "url": "{{base_url}}/api/v1/users/{{user_id}}",
            "header": [
              {
                "key": "Content-Type",
                "value": "application/json"
              }
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"name\": \"John Smith\",\n  \"email\": \"john.smith@example.com\",\n  \"active\": true\n}"
            }
          }
        },
        {
          "name": "Delete User",
          "request": {
            "method": "DELETE",
            "url": "{{base_url}}/api/v1/users/{{user_id}}"
          }
        }
      ]
    }
  ],
  "variable": [
    {
      "key": "base_url",
      "value": "http://localhost:8080"
    },
    {
      "key": "user_id",
      "value": "1"
    }
  ]
}
```

## Testing Scripts

### Bash Script for Complete CRUD Test

```bash
#!/bin/bash

BASE_URL="http://localhost:8080/api/v1"

echo "1. Creating user..."
USER_ID=$(curl -s -X POST $BASE_URL/users \
  -H "Content-Type: application/json" \
  -d '{"name": "Test User", "email": "test@example.com", "active": true}' \
  | jq -r '.id')

echo "Created user with ID: $USER_ID"

echo "2. Getting user..."
curl -s $BASE_URL/users/$USER_ID | jq

echo "3. Updating user..."
curl -s -X PUT $BASE_URL/users/$USER_ID \
  -H "Content-Type: application/json" \
  -d '{"name": "Updated User", "email": "updated@example.com", "active": true}' \
  | jq

echo "4. Getting all users..."
curl -s $BASE_URL/users | jq

echo "5. Deleting user..."
curl -s -X DELETE $BASE_URL/users/$USER_ID

echo "Test completed!"
```

Save as `test-api.sh` and run:

```bash
chmod +x test-api.sh
./test-api.sh
```

## Related Documentation

- **[Getting Started Guide](../guides/getting-started.md)** - Build your first API
- **[API Documentation](../architecture/api.md)** - Complete API specification
- **[Authentication Guide](../architecture/security.md)** - JWT authentication

---

**Last Updated**: 2025-10-14
