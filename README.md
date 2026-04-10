# Hamlet Backend (Hexagonal Architecture)

## 📌 Overview

This project is a **Kotlin + Spring Boot backend** built using **Hexagonal Architecture (Ports & Adapters)**.

The goal of this architecture is to:

* Keep business logic independent of frameworks
* Improve testability
* Enable easy replacement of external systems (DB, APIs, UI)

---

## 🧱 Architecture

This project follows a **layered hexagonal structure**:

```
          ┌──────────────────────────┐
          │        Adapter           │
          │ (GraphQL / REST / JPA)   │
          └──────────┬───────────────┘
                     │
          ┌──────────▼───────────────┐
          │      Application         │
          │   (Use Cases / Ports)    │
          └──────────┬───────────────┘
                     │
          ┌──────────▼───────────────┐
          │        Domain            │
          │   (Pure Business Logic)  │
          └──────────────────────────┘
```

---

## 📂 Modules

### 1. `model` (Domain Layer)

* Contains core business entities
* No framework dependencies
* Example:

  * `User.kt`

✅ Pure Kotlin
❌ No Spring / DB / API logic

---

### 2. `application` (Use Cases Layer)

* Defines **ports (interfaces)** and **use cases**
* Contains application services implementing business logic

#### Ports:

* `port.in` → Use cases (input)
* `port.out` → External dependencies (output)

#### Services:

* `CreateUserService`
* `FindUserService`

---

### 3. `adapter` (Infrastructure Layer)

Implements the ports defined in the application layer.

#### Inbound Adapters:

* GraphQL endpoints
* REST controllers

#### Outbound Adapters:

* JPA repositories
* Persistence mappers

Example:

* `CreateUserEndpoint.kt`
* `JpaUserRepository.kt`

---

### 4. `bootstrap` (Application Entry Point)

* Spring Boot startup module
* Configuration & environment setup
* Flyway migrations
* Docker setup

Contains:

* `BootstrapApplication.kt`
* `application.yml`
* `db.migration/`

---

## 🔄 Request Flow

Example: **Create User**

1. Request hits GraphQL/REST controller (`adapter/in`)
2. Calls `CreateUserUseCase` (port.in)
3. `CreateUserService` executes business logic
4. Calls `UserRepository` (port.out)
5. JPA adapter persists data (`adapter/out`)
6. Response returned

---

## 🗃️ Database & Migrations

This project uses **Flyway** for database migrations.

Location:

```
bootstrap/src/main/resources/db.migration
```

Files:

* `V1__create_users_table.sql`
* `V2__create_posts_table.sql`
* `V3__add_email_index_to_users.sql`

---

## 🐳 Running Locally

### 1. Start Database

```
docker-compose -f bootstrap/src/main/resources/docker/docker-compose.dev.yml up
```

### 2. Run Application

```
./mvnw spring-boot:run -pl bootstrap
```

---

## ⚙️ Configuration

Profiles:

* `dev`
* `staging`
* `prod`

Config files:

```
application.yml
application-dev.yml
application-staging.yml
application-prod.yml
```

---

## 🧪 Testing

Each module contains its own test suite:

* Unit tests in `model`
* Application tests in `application`
* Integration tests in `adapter` and `bootstrap`

Run all tests:

```
./mvnw test
```

---

## 🎯 Key Benefits

* ✅ Framework-independent domain
* ✅ Clear separation of concerns
* ✅ Highly testable
* ✅ Easy to swap DB / APIs
* ✅ Scalable structure for large systems

---

## 🚀 Future Improvements

* Add authentication module
* Introduce event-driven architecture
* Add caching layer (Redis)
* Improve observability (logging + metrics)

---

## 👨‍💻 Author

Built with ❤️ using Kotlin & Spring Boot.
