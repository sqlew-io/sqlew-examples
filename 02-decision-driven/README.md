# 02-decision-driven: Decision Reference

## Overview

Demo showing sqlew auto-suggesting related Decisions when implementing new features.

## Features Demonstrated

- `decision:suggest` - Auto-suggesting related decisions
- Pre-registered Decisions reference
- Consistent implementation based on past decisions

## Story

1. Project already has multiple Decisions registered
2. Request: "Implement user registration"
3. Related Decisions (auth method, API style, etc.) are auto-suggested

## Pre-registered Decisions

| key                  | value             | reasoning                                                                       |
|----------------------|-------------------|---------------------------------------------------------------------------------|
| `auth/method`        | `JWT`             | No session management needed, suitable for microservices, issued by Logto Cloud |
| `api/style`          | `REST`            | Team lacks GraphQL experience, easy doc generation                              |
| `api/versioning`     | `URL path (/v1/)` | More explicit than headers, easier to debug                                     |
| `validation/library` | `zod`             | TypeScript compatibility, customizable error messages                           |
| `password/hashing`   | `bcrypt`          | Industry standard, adjustable cost factor                                       |

## Steps

### Step 1: Request Feature Implementation

Prompt:

```
With plan mode: Implement user registration according to ../specs/02-user-registration.md.
Check sqlew for project decisions first.
```

![Expected result](../img/02-expected.png)

You can see the suggestions are applied into plan.

Expected behavior:

- `decision:suggest` triggers during planning
- Related Decisions are suggested:
    - Auth: JWT
    - API: REST, /v1/
    - Validation: zod
    - Password: bcrypt
- AI confirms: "I'll implement following these policies"

### Step 2: Verify Implementation

Expected implementation:

- `POST /v1/users` endpoint
- Request validation with zod
- Password hashing with bcrypt
- JWT token returned

## Highlight

> **"No need to explain from scratch every time"**
>
> Project policies are stored in sqlew.
> Related Decisions are auto-referenced during new feature implementation,
> ensuring consistent implementation proposals.

## Initial Data

`sqlew.db` containing the 5 Decisions above (to be populated).
