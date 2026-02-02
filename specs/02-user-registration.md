# User Registration Specification

## Overview

Implement user registration functionality for the application.

## Functional Requirements

### POST /v1/users

Register a new user with email and password.

**Request Body:**
```json
{
  "email": "user@example.com",
  "password": "securePassword123"
}
```

**Response (201 Created):**
```json
{
  "id": "uuid",
  "email": "user@example.com",
  "token": "jwt-token"
}
```

### Validation Rules

- Email: Valid email format, unique in system
- Password: Minimum 8 characters, at least 1 uppercase, 1 lowercase, 1 number

### Error Responses

- 400 Bad Request: Validation errors
- 409 Conflict: Email already exists

## Non-Functional Requirements

- Password must be hashed before storage
- JWT token valid for 24 hours
- Rate limiting: 5 registration attempts per IP per hour

## Implementation Notes

Refer to project Decisions in sqlew for:
- Authentication method
- API style and versioning
- Validation library
- Password hashing algorithm
