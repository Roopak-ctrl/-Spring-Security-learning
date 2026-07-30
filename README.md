# Spring Security JWT Authentication

A Spring Boot backend implementing stateless authentication using **JWT (JSON Web Tokens)** and **Spring Security**, with user credentials persisted in **MySQL**.

## Features

- User registration with **BCrypt** password hashing
- Login endpoint that authenticates credentials and issues a JWT
- Stateless session management (no server-side sessions)
- Custom `JwtFilter` that validates the `Authorization: Bearer <token>` header on every request
- Public `/register` and `/login` routes; all other routes require a valid JWT
- Spring Data JPA integration with MySQL for user persistence

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 25 |
| Framework | Spring Boot 4.1.0 |
| Security | Spring Security |
| Auth | JWT (`jjwt` 0.13.0) |
| Persistence | Spring Data JPA + MySQL |
| Password Hashing | BCrypt |
| Build Tool | Maven |

## Project Structure

```
src/main/java/com/springSecurity/security/
├── config/
│   ├── SecurityConfig.java   # Security filter chain, auth provider, password encoder
│   └── JwtFilter.java         # Validates JWT on incoming requests
├── controller/
│   ├── UserController.java    # /register and /login endpoints
│   ├── StudentController.java
│   └── HelloController.java
├── model/
│   ├── Users.java             # User entity
│   ├── UserPrincipal.java     # UserDetails implementation
│   └── Student.java
├── repository/
│   └── UserRepo.java          # JPA repository for Users
├── service/
│   ├── UserService.java       # Registration & login/verification logic
│   ├── JWTService.java        # Token generation & validation
│   └── MyUserDetailsService.java
└── SecurityApplication.java   # Main application entry point
```

## Prerequisites

- Java 25
- Maven (or use the included `mvnw` wrapper)
- MySQL running locally with a database named `security`

## Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/Roopak-ctrl/YOUR-REPO-NAME.git
   cd YOUR-REPO-NAME
   ```

2. **Configure the database**

   Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/security
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

   The app starts on `http://localhost:8080` by default.

## API Endpoints

### Register a new user
```
POST /register
Content-Type: application/json

{
  "id": 1,
  "username": "john",
  "password": "password123"
}
```

### Login
```
POST /login
Content-Type: application/json

{
  "username": "john",
  "password": "password123"
}
```
Returns a JWT string on success.

### Access a protected route
```
GET /any-other-endpoint
Authorization: Bearer <token-from-login>
```

## Security Notes

- Passwords are hashed with **BCrypt** (strength 12) before being stored — plaintext passwords are never persisted.
- Sessions are **stateless**; authentication state is derived from the JWT on each request, not stored server-side.
- CSRF protection is disabled since this is a stateless, token-based API (standard practice for JWT auth).

## Roadmap / Possible Improvements

- Add role-based authorization (e.g., `USER`, `ADMIN`)
- Add refresh token support
- Move JWT secret and DB credentials to environment variables instead of `application.properties`
- Add global exception handling for auth failures

---

*Built as a hands-on project to learn Spring Security and JWT-based authentication.*
