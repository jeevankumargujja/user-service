# User Service — Hashclick Microservices

> **Training Program | Week 5**
> Java Developer — Jeevan Kumar Gujja

---

## Overview

The User Service is an independent Spring Boot microservice responsible for user registration, authentication, and user management. It issues JWT tokens that are shared across all services in the system.

---

## Tech Stack

| Layer        | Technology                          |
|--------------|-------------------------------------|
| Language     | Java 17                             |
| Framework    | Spring Boot 3.2.5                   |
| Security     | Spring Security + JWT (JJWT 0.11.5) |
| Database     | H2 (default) / MySQL (via env vars) |
| ORM          | Spring Data JPA / Hibernate         |
| Build Tool   | Maven                               |
| API Docs     | Swagger / OpenAPI 3 (springdoc)     |
| Deployment   | Docker                              |

---

## Port

```
http://localhost:8081
```

---

## API Endpoints

### Authentication (Public)

| Method | Endpoint               | Description                        |
|--------|------------------------|------------------------------------|
| POST   | `/api/auth/register`   | Register a new user, returns JWT   |
| POST   | `/api/auth/login`      | Login and receive JWT token        |

### User Lookup (Authenticated — also called by task-service)

| Method | Endpoint                      | Description              |
|--------|-------------------------------|--------------------------|
| GET    | `/api/users/{id}`             | Get user by ID           |
| GET    | `/api/users/email/{email}`    | Get user by email        |

### Admin (ADMIN role only)

| Method | Endpoint                          | Description            |
|--------|-----------------------------------|------------------------|
| GET    | `/api/admin/users`                | List all users         |
| PATCH  | `/api/admin/users/{id}/role`      | Change user role       |
| DELETE | `/api/admin/users/{id}`           | Delete a user          |
| GET    | `/api/admin/stats`                | Total user count       |

---

## How to Run Locally

```bash
mvn clean package -DskipTests
java -jar target/user-service-1.0.0.jar
```

| URL | Description |
|-----|-------------|
| `http://localhost:8081/swagger-ui.html` | Swagger API Docs |
| `http://localhost:8081/h2-console`      | H2 Database Console |

### H2 Console Settings
```
JDBC URL:  jdbc:h2:mem:userdb
Username:  sa
Password:  (leave empty)
```

### Make a user Admin
```sql
UPDATE users SET role = 'ROLE_ADMIN' WHERE email = 'your@email.com';
```

---

## Docker

```bash
docker build -t user-service .
docker run -p 8081:8081 user-service
```

---

## Inter-Service Communication

This service is called internally by **task-service** via REST:

- `GET /api/users/email/{email}` — task-service fetches user details (id, role) for RBAC decisions
- `GET /api/users/{id}` — task-service fetches assignee details

Both services share the same JWT secret so tokens issued here are validated by task-service locally without a network call.

---

## Related Service

- **task-service** → https://github.com/jeevankumargujja/task-service

---

## Author

**Jeevan Kumar Gujja**
Java Developer
Hashclick Solutions LLC
