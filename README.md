# 🔐 Spring Boot JWT Authentication & Role-Based Authorization

A secure backend application built with **Spring Boot** implementing **JWT Authentication** and **Role-Based Authorization (RBAC)**.

---

## 🚀 Project Overview

This project demonstrates how to build a secure REST API using Spring Boot with JWT tokens and role-based access control. Only authenticated users can access protected endpoints, and access is further controlled based on their assigned roles.

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java + Spring Boot | Backend Framework |
| Spring Security | Security & Filter Chain |
| JWT (JSON Web Token) | Authentication |
| MySQL | Database |
| Hibernate / JPA | ORM |
| Postman | API Testing |

---

## 📁 Project Structure

```
src/main/java/
│
├── Auth_Config/
│   ├── JwtAuthFilter.java         # Intercepts requests & validates JWT
│   ├── JwtServices.java           # JWT generation & validation logic
│   └── WebSecurityConfig.java     # Spring Security configuration
│
├── Controller/
│   ├── AuthController.java        # Signup & Login endpoints
│   └── BasicController.java       # Protected endpoints
│
├── Model/
│   ├── Customer.java              # User entity
│   ├── LoginDto.java              # Login request body
│   └── Roles.java                 # Role entity
│
├── Repo/                          # JPA Repositories
│
├── Service/
│   ├── CrudService.java           # Business logic
│   └── JwtLoginService.java       # Login & token service
│
└── AuthApplication.java           # Main entry point
```

---

## ✨ Features

- ✅ User **Signup & Login** APIs
- ✅ **JWT Token** generation on successful login
- ✅ **Role-Based Access Control** (RBAC)
- ✅ Custom **JWT Auth Filter** to validate every request
- ✅ Secure endpoints — only accessible with valid token
- ✅ **MySQL** database integration
- ✅ Tested with **Postman**

---

## 🔄 How It Works

```
Client Request
     ↓
JwtAuthFilter  →  Extract & Validate Token
     ↓
Spring Security  →  Load User & Check Role
     ↓
Controller  →  Return Response
```

1. User sends login request with email & password
2. Server validates credentials and returns a **JWT token**
3. User sends the token in the `Authorization` header for every request
4. `JwtAuthFilter` intercepts and validates the token
5. Access is granted or denied based on the user's **role**

---

## 📬 API Endpoints

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/auth/signup` | Public | Register a new user |
| POST | `/auth/login` | Public | Login & get JWT token |
| GET | `/api/...` | Protected | Requires valid JWT |

---

## ⚙️ Setup & Run

### Prerequisites
- Java 17+
- JJWT 3.0.2
- MySQL
- Maven

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/your-username/your-repo-name.git

# 2. Configure MySQL in application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_db
spring.datasource.username=your_username
spring.datasource.password=your_password

# 3. Run the application
mvn spring-boot:run
```

---

## 🧪 Testing in Postman

1. Hit `POST /auth/login` with your credentials
2. Copy the `jwt` token from the response
3. Add it to the **Authorization** header as `Bearer <token>`
4. Access any protected endpoint ✅

---

## 📌 What I Learned

- How Spring Security filter chain works
- JWT token structure (Header, Payload, Signature)
- Implementing role-based access from scratch
- Connecting Spring Boot with MySQL using JPA

---

## 👨‍💻 Author

**Prajjaval Tiwari** — Day 4 of Java Cloud Engineer Roadmap 🚀

---

