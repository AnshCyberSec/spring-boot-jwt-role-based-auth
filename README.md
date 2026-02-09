# 🔐 Spring Boot JWT Authentication & Role-Based Authorization

A **production-grade Spring Boot application** implementing **JWT-based authentication** with **role-based authorization (USER / ADMIN)**.  
This project follows **clean architecture**, **best practices**, and includes **global exception handling**, **validation**, and **secure admin-only APIs**.

---

## 🚀 Features

- ✅ User Registration with password encryption (BCrypt)
- ✅ User Login with JWT token generation
- ✅ Stateless Authentication using JWT
- ✅ Role-Based Authorization (USER / ADMIN)
- ✅ Admin-only APIs (`@PreAuthorize`)
- ✅ Secure Admin Creation API
- ✅ Global Exception Handling (401 / 403 / 400)
- ✅ DTO Validation with clean error responses
- ✅ MySQL Database with JPA & Hibernate
- ✅ Clean layered architecture (Controller / Service / Repository)

---

## 🧠 Authentication & Authorization Flow

```aiignore
REGISTER
  |
  |-- Client sends username + password
  |
  v
SPRING BOOT APPLICATION
  |
  |-- Password encrypted using BCrypt
  |-- User saved in database with role = USER
  |
  v
LOGIN
  |
  |-- AuthenticationManager verifies credentials
  |
  |-- JWT generated
  |     ├── subject   = username
  |     └── claim     = role (USER / ADMIN)
  |
  v
CLIENT REQUEST TO PROTECTED API
  |
  |-- Authorization Header
  |     Bearer <JWT_TOKEN>
  |
  v
JWT FILTER
  |
  |-- Token validation
  |-- Token expiry check
  |-- Role extraction
  |
  v
SPRING SECURITY CONTEXT
  |
  |-- Authentication object set
  |-- Role converted to authority (ROLE_USER / ROLE_ADMIN)
  |
  v
ACCESS DECISION
  |
  |-- Allowed  → API executed
  |-- Denied   → 403 Forbidden
```
🏗️ Project Structure
```aiignore
src/main/java/com/example/jwtsecurity
│
├── controller
│   ├── AuthController.java        # Register & Login APIs
│   ├── UserController.java        # USER role protected APIs
│   └── AdminController.java       # ADMIN role protected APIs
│
├── dto
│   ├── request
│   │   ├── LoginRequest.java      # Login payload
│   │   └── RegisterRequest.java   # Register payload + validation
│   │
│   └── response
│       └── AuthResponse.java      # JWT token response
│
├── entity
│   ├── User.java                  # User entity
│   └── Role.java                  # USER / ADMIN enum
│
├── repository
│   └── UserRepository.java        # JPA repository
│
├── security
│   ├── JwtUtil.java               # JWT generation & validation
│   ├── JwtFilter.java             # JWT authentication filter
│   └── SecurityConfig.java        # Spring Security configuration
│
├── service
│   ├── AuthService.java
│   ├── CustomUserDetailsService.java
│   └── impl
│       ├── AuthServiceImpl.java
│       └── CustomUserDetailsServiceImpl.java
│
├── exception
│   ├── ErrorResponse.java         # Standard error response DTO
│   └── GlobalExceptionHandler.java# Centralized exception handling
│
└── JwtSecurityApplication.java    # Main Spring Boot class
```


---

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot**
- **Spring Security**
- **JWT (jjwt 0.11.x)**
- **Spring Data JPA**
- **MySQL**
- **Lombok**
- **Maven**

---

## 🔐 API Endpoints

### 🔓 Public APIs

| Method | Endpoint | Description |
|------|---------|------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login & get JWT token |

---

### 🔒 Protected APIs (JWT Required)

| Method | Endpoint | Role |
|------|---------|------|
| GET | `/api/user/hello` | USER |
| GET | `/api/admin/hello` | ADMIN |
| POST | `/api/admin/create` | ADMIN |

---

## 🧪 Sample cURL Requests

### 🔑 Login

```bash
curl --location 'http://localhost:8080/api/auth/login' \
--header 'Content-Type: application/json' \
--data '{
  "username": "ansh",
  "password": "12345"
}'
```
Response:
```aiignore
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```
👤 Access USER AP
```aiignore
curl --location 'http://localhost:8080/api/user/hello' \
--header 'Authorization: Bearer <JWT_TOKEN>'
```
🛡️ Create ADMIN (Admin Only)
```aiignore
curl --location 'http://localhost:8080/api/admin/create' \
--header 'Authorization: Bearer <ADMIN_TOKEN>' \
--header 'Content-Type: application/json' \
--data '{
  "username": "admin2",
  "password": "admin123"
}'
```
⚠️ Error Handling (Examples)
❌ Validation Error (400)
```aiignore
{
  "status": 400,
  "error": "Bad Request",
  "message": "Password must be at least 5 characters"
}
```
❌ Unauthorized (401)
````
{
  "error": "Unauthorized",
  "message": "JWT token is invalid or expired"
}
````
❌ Forbidden (403)
```aiignore
{
  "status": 403,
  "error": "Forbidden",
  "message": "You do not have permission to access this resource"
}
```
▶️ How to Run

1. Clone the repository

2. Create MySQL database:
```aiignore
CREATE DATABASE jwt_db;
```
3. Update application.properties

4. Run the application:

```
mvn spring-boot:run
```


5. Test APIs using Postman / cURL

🎯 Key Learnings

* Stateless authentication using JWT

* Role-based authorization with Spring Security

* Clean separation of concerns

* Global exception handling

* Secure admin-only operations

👨‍💻 Author

Anshuman Dalabehera
Backend Developer | Java | Spring Boot | JWT | Security

This project is interview-ready, scalable, and follows industry best practices.
Feel free to fork, star ⭐, and enhance it further.