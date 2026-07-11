# 🔐 Spring Boot JWT Authentication

A Spring Boot project that demonstrates JWT (JSON Web Token) Authentication and Role-Based Authorization using Spring Security.

## 🚀 Features

- User Registration
- User Login
- Password Encryption using BCrypt
- JWT Token Generation
- JWT Token Validation
- Custom JWT Filter
- Stateless Authentication
- Role-Based Authorization
- Spring Security Integration

## 🛠️ Technologies Used

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT (io.jsonwebtoken)
- MySQL
- Maven
- Postman

## 📂 Project Structure

```
src
 ├── controller
 ├── dao
 ├── entity
 ├── Filter
 ├── payload
 ├── service
 ├── jwtToken.java
 ├── securityConfig.java
```

## 🔑 User Roles

| Role | Access |
|------|--------|
| ROLE_ADMIN | `/api/admin` |
| ROLE_MEMBER | `/api/member` |

---

## 📌 API Endpoints

### Register User

```
POST /api/register
```

Example Request

```json
{
    "username":"nitin",
    "password":"12345",
    "role":"ROLE_MEMBER"
}
```

---

### Login

```
POST /api/login
```

Example Request

```json
{
    "username":"nitin",
    "password":"12345"
}
```

Response

```json
{
   "token":"JWT_TOKEN"
}
```

---

### Access Member API

```
GET /api/member
```

Header

```
Authorization: Bearer JWT_TOKEN
```

---

### Access Admin API

```
GET /api/admin
```

Header

```
Authorization: Bearer JWT_TOKEN
```

---

## 🔄 Authentication Flow

```
Client
   │
   ▼
Login Request
   │
   ▼
AuthenticationManager
   │
   ▼
UserDetailsService
   │
   ▼
BCrypt Password Verification
   │
   ▼
JWT Generation
   │
   ▼
Client Stores JWT
   │
   ▼
Client Sends JWT in Authorization Header
   │
   ▼
JWT Filter
   │
   ▼
Token Validation
   │
   ▼
SecurityContextHolder
   │
   ▼
Role Authorization
   │
   ▼
Controller
```

---

## 📷 Screenshots

(Add screenshots of Postman Register, Login and Protected APIs here.)

---

## 👨‍💻 Author

Nitin Bisht
