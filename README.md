# Blog Application API

A RESTful backend API for a Blog Application built using **Spring Boot, Spring Security, Hibernate, and MySQL**.  
This project provides APIs for managing users, posts, categories, and comments with authentication.

## 🚀 Features

- User Registration & Login
- JWT Authentication
- Create / Update / Delete Blog Posts
- Category Management
- Comment System
- Pagination & Sorting
- Exception Handling
- Swagger API Documentation

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Security
- Hibernate / JPA
- MySQL
- Maven
- Swagger
- REST API

---

## 📁 Project Structure
src/main/java/com/blog
│
├── config
├── controller
├── model
├── repository
├── service
├── serviceImpl
├── exceptions
└── payloads

---

# 🔑 API Endpoints

## Auth APIs

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/auth/login | Login user |
| POST | /api/auth/register | Register user |

---

## User APIs

| Method | Endpoint | Description |
|------|------|------|
| GET | /api/users | Get all users |
| GET | /api/users/{id} | Get user by ID |
| POST | /api/users | Create user |
| PUT | /api/users/{id} | Update user |
| DELETE | /api/users/{id} | Delete user |

---

## Category APIs

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/category | Create category |
| GET | /api/category | Get all categories |
| GET | /api/category/{id} | Get category by ID |
| PUT | /api/category/{id} | Update category |
| DELETE | /api/category/{id} | Delete category |

---

## Post APIs

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/user/{userId}/category/{categoryId}/posts | Create post |
| GET | /api/posts | Get all posts |
| GET | /api/posts/{postId} | Get post by ID |
| PUT | /api/posts/{postId} | Update post |
| DELETE | /api/posts/{postId} | Delete post |

---

## Comment APIs

| Method | Endpoint | Description |
|------|------|------|
| POST | /api/post/{postId}/comments | Create comment |
| DELETE | /api/comments/{commentId} | Delete comment |

---

## ⚙️ How to Run

1. Clone repository
git clone https://github.com/CodeWithHarshad01/blog-app-api.git

2. Open project in **Spring Tool Suite / IntelliJ**

3. Configure database in `application.properties`
spring.datasource.url=jdbc:mysql://localhost:3306/blog_app
spring.datasource.username=root
spring.datasource.password=yourpassword

4. Run project
mvn spring-boot:run

---

## 👨‍💻 Author

**CodeWithHarshad01**

Java Developer | Spring Boot Developer
