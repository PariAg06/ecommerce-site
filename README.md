# 🛒 E-Commerce RESTful API

An enterprise-grade, layered e-commerce backend engine built with **Spring Boot**, **Spring Data JPA**, and **Jakarta Validation**.

Designed for **reliability**, **scalability**, and **maintainability**, this project implements strict separation of concerns, defensive input validation, centralized exception handling, and domain-driven business logic.

---

## 🚀 Features

- ✅ Layered Architecture (Controller → Service → Repository)
- ✅ Spring Data JPA & Hibernate ORM
- ✅ DTO-Based API Design
- ✅ Jakarta Bean Validation
- ✅ Global Exception Handling
- ✅ Cart & Order Management
- ✅ Category & Product Catalog
- ✅ Order Status Tracking
- ✅ Swagger/OpenAPI Documentation
- ✅ Clean Relational Database Design

---

# 🏗 System Architecture

```text
┌────────────────────────────────────────────────────────┐
│                   Client / Frontend                    │
└───────────────────────────┬────────────────────────────┘
                            │ HTTP JSON / Query Params
                            ▼
┌────────────────────────────────────────────────────────┐
│                   Controller Layer                     │
│  - REST Endpoints Mapping                              │
│  - Request Validation (@Valid, Jakarta Constraints)    │
└───────────────────────────┬────────────────────────────┘
                            │ DTOs
                            ▼
┌────────────────────────────────────────────────────────┐
│                    Service Layer                       │
│  - Core Business Rules & State Transitions             │
│  - Transaction Management & Entity-DTO Mapping         │
└───────────────────────────┬────────────────────────────┘
                            │ Domain Entities
                            ▼
┌────────────────────────────────────────────────────────┐
│                   Repository Layer                     │
│  - Spring Data JPA Repositories                        │
│  - Hibernate ORM / Relational Persistence              │
└───────────────────────────┬────────────────────────────┘
                            │ SQL Queries
                            ▼
┌────────────────────────────────────────────────────────┐
│                    Database Engine                     │
└────────────────────────────────────────────────────────┘
```

---

# 🔥 Engineering Highlights

### Strict Layered Architecture

Controllers handle HTTP transport, Services encapsulate business logic, and Repositories manage persistence.

### DTO Encapsulation

Entities never leave the persistence layer directly. Request and Response DTOs prevent:

- Cyclic serialization
- Over-fetching
- Sensitive data leakage

### Declarative Validation

Uses Jakarta Validation:

```java
@NotBlank
@Email
@Positive
@PositiveOrZero
@Size
```

to ensure invalid data never reaches the service layer.

### Global Exception Handling

Centralized error management using:

```java
@RestControllerAdvice
```

Returns consistent JSON responses for:

- 400 Bad Request
- 404 Not Found
- 500 Internal Server Error

### Business-Oriented Domain Logic

Implements:

- Cart → Order conversion
- Persistent purchase snapshots
- Dynamic quantity calculations
- Order lifecycle tracking

---

# 🛠 Tech Stack

| Component | Technology |
|------------|------------|
| Language | Java 17+ |
| Framework | Spring Boot |
| ORM | Hibernate |
| Persistence | Spring Data JPA |
| Validation | Jakarta Validation |
| API Documentation | Swagger / OpenAPI |
| Build Tool | Maven |

---

# 🗄 Database Schema

```text
    ┌──────────┐ 1        1 ┌──────────┐ 1        * ┌──────────────┐ *        1 ┌─────────────┐
    │   User   ├────────────┤   Cart   ├────────────┤   CartItem   ├────────────┤   Product   │
    └────┬─────┘            └──────────┘            └──────────────┘            └──────┬──────┘
         │ 1                                                                           │ *
         │                                                                             │
         │ *                                                                           │ 1
    ┌────┴─────┐ 1        * ┌──────────────┐ *                                  1 ┌────┴──────┐
    │  Order   ├────────────┤  OrderItem   ├──────────────────────────────────────┤ Category  │
    └──────────┘            └──────────────┘                                      └───────────┘
```

---

## 📦 Entities

### User

- Customer profile
- Credentials
- Roles (`USER`, `ADMIN`)

### Category

- Product grouping
- Inventory classification

### Product

- Name
- Description
- Price (`BigDecimal`)
- Stock Quantity
- Image URL

### Cart & CartItem

- One Cart per User
- Persistent Basket Storage

### Order & OrderItem

Stores:

- Purchase snapshots
- Historical transactions
- Order totals
- Status tracking

Statuses:

```text
PLACED
CONFIRMED
SHIPPED
DELIVERED
CANCELLED
```

---

# 🛡 Error Response Format

```json
{
  "status": 400,
  "message": "Validation Failed",
  "timestamp": "2026-09-01T12:00:00.000",
  "path": "/api/products",
  "errors": {
    "price": "Price must be greater than 0",
    "name": "Product name must not be empty"
  }
}
```

---

# 📖 API Endpoints

**Base URL**

```text
http://localhost:8080
```

**Content Type**

```http
Content-Type: application/json
```

---

## 👤 User Management

| Method | Endpoint |
|----------|----------|
| POST | `/api/users` |
| GET | `/api/users` |
| GET | `/api/users/{userId}` |
| PUT | `/api/users/{userId}` |
| DELETE | `/api/users/{userId}` |

---

## 📂 Category Management

| Method | Endpoint |
|----------|----------|
| POST | `/api/categories` |
| GET | `/api/categories` |
| GET | `/api/categories/{categoryId}` |
| PUT | `/api/categories/{categoryId}` |
| DELETE | `/api/categories/{categoryId}` |

---

## 🛍 Product Catalog

| Method | Endpoint |
|----------|----------|
| POST | `/api/products` |
| GET | `/api/products` |
| GET | `/api/products/{productId}` |
| PUT | `/api/products/{productId}` |
| DELETE | `/api/products/{productId}` |

---

## 🛒 Cart Management

| Method | Endpoint |
|----------|----------|
| POST | `/api/carts/{userId}/items` |
| GET | `/api/carts/{userId}` |
| PUT | `/api/carts/{userId}/items/{productId}` |
| DELETE | `/api/carts/{userId}/items/{productId}` |
| DELETE | `/api/carts/{userId}/items` |

---

## 📦 Order Management

| Method | Endpoint |
|----------|----------|
| POST | `/api/orders?userId={userId}` |
| GET | `/api/orders/user/{userId}` |
| GET | `/api/orders/{orderId}` |
| PUT | `/api/orders/{orderId}/status` |
| PUT | `/api/orders/{orderId}/cancel` |

Allowed status values:

```text
PLACED
CONFIRMED
SHIPPED
DELIVERED
CANCELLED
```

---

# ⚡ Getting Started

## 1. Clone Repository

```bash
git clone https://github.com/<your-username>/ecommerce-api.git

cd ecommerce-api
```

---

## 2. Configure Database

Update:

```properties
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## 3. Build Project

```bash
mvn clean install
```

---

## 4. Run Application

```bash
mvn spring-boot:run
```

---

## 5. Swagger Documentation

After startup:

```text
http://localhost:8080/swagger-ui.html
```

or

```text
http://localhost:8080/swagger-ui/index.html
```

---

# 📌 Future Enhancements

- JWT Authentication & Authorization
- Spring Security Role-Based Access Control
- Payment Gateway Integration
- Product Search & Filtering
- Pagination & Sorting
- Docker Deployment
- Unit & Integration Testing
- CI/CD Pipeline
- Redis Caching
- Email Notifications

---

# 👨‍💻 Author

**Ashwani Chaudhary**

Spring Boot Backend Developer • Java Enthusiast • Building Production-Grade REST APIs

---
⭐ If you found this project useful, consider starring the repository.


---

## 🌐 Full-stack storefront and Render deployment

The project now includes a responsive HTML/CSS/vanilla-JavaScript storefront in
`src/main/resources/static`. Spring Boot serves the site and its `/api/**` calls
from the same origin, so no separate frontend host or CORS setup is required.

### Storefront features
- Product catalogue, category filters and live search
- Customer registration and sign-in
- Persistent server-side cart (including item quantities)
- Checkout using the existing order API
- Customer order history
- Responsive editorial-style storefront

### Deploy to Render
1. Push this project folder to a GitHub repository.
2. Provision a **MySQL 8-compatible database** with a provider reachable from Render.
   This project uses MySQL; Render's native managed database is PostgreSQL and is
   not a drop-in replacement for this MySQL JDBC configuration.
3. In Render, choose **New → Blueprint** and connect the repository. Render reads
   `render.yaml` and builds the Dockerfile.
4. Set these environment variables on the `atelier-ecommerce` web service:
   - `SPRING_DATASOURCE_URL`: `jdbc:mysql://HOST:3306/DATABASE?useSSL=true&allowPublicKeyRetrieval=true&serverTimezone=UTC`
   - `SPRING_DATASOURCE_USERNAME`: database username
   - `SPRING_DATASOURCE_PASSWORD`: database password
5. Deploy. Open the generated `https://...onrender.com` URL.

The app listens on Render's `PORT` environment variable. Static frontend assets are
served from `/`, while the REST API remains under `/api`.

### Run locally
```bash
mvn spring-boot:run
```
Open `http://localhost:8080`. Configure `SPRING_DATASOURCE_URL`,
`SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` for your local MySQL
instance if they differ from the defaults.

### API additions
- `POST /api/auth/login` accepts `{ "email": "...", "password": "..." }`.
- Cart responses now include an `items` array with `id`, `productId`, and `quantity`,
  so the storefront can display and update the server-side cart.

Passwords created or changed through the API are BCrypt-hashed. Existing plaintext
passwords are upgraded to BCrypt after a successful login. This project still does
not implement session/JWT authorization for protected customer/admin operations;
add a production authentication/authorization layer before exposing administrative
APIs or relying on account IDs as access control.
