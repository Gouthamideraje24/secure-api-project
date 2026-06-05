# Secure REST API with JWT Authentication

A production-grade secure REST API built with Java Spring Boot, JWT, and MySQL.

## 🚀 Tech Stack
- Java 17 + Spring Boot 3.2
- Spring Security + JWT Authentication
- MySQL 8.0 + Spring Data JPA
- Docker + Docker Compose
- Maven

## ✨ Features
- JWT-based authentication
- Role-based access control (USER, MODERATOR, ADMIN)
- BCrypt password hashing
- Stateless session management
- RESTful API design

## 📌 API Endpoints

| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /api/auth/signup | Public |
| POST | /api/auth/signin | Public |
| GET | /api/public/hello | Public |
| GET | /api/user/profile | USER, ADMIN |
| GET | /api/admin/dashboard | ADMIN only |

## 🔧 Setup & Run

### Prerequisites
- Java 17
- MySQL 8.0
- Maven 3.9+
- Docker (optional)

### Run Locally
```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/secure-api-project.git

# Configure MySQL in application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/secureapi_db
spring.datasource.username=root
spring.datasource.password=yourpassword

# Run
mvn spring-boot:run
```

### Run with Docker
```bash
docker-compose up
```

## 🔑 Testing the API

### Register
```bash
curl -X POST http://localhost:8081/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","email":"user1@email.com","password":"pass1234"}'
```

### Login
```bash
curl -X POST http://localhost:8081/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"pass1234"}'
```

### Access Protected Endpoint
```bash
curl http://localhost:8081/api/user/profile \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```