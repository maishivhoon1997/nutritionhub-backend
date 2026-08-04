# NutritionHub

NutritionHub is an enterprise-grade backend application built using **Java 21** and **Spring Boot 4**.

The platform connects **Customers**, **Nutritionists**, and **Administrators** to manage nutrition consultations, diet plans, appointments, subscriptions, and payments.

The project is being developed as a **Modular Monolith** with the long-term goal of migrating to a **Microservices Architecture**, following enterprise software development practices.

---

# Technology Stack

- Java 21
- Spring Boot 4
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL 8
- Flyway
- Maven
- Swagger / OpenAPI

---

# Current Features

## Foundation

- ✅ Health Check API
- ✅ Generic API Response Wrapper
- ✅ Validation Utilities

---

## Persistence Layer

### Base Entity

- ✅ BaseEntity
- ✅ ID Generation
- ✅ createdAt
- ✅ updatedAt
- ✅ Spring Data Auditing
- ✅ Automatic Audit Timestamp Management

### Database

- ✅ Spring Data JPA
- ✅ Hibernate ORM
- ✅ Flyway Database Migration
- ✅ Versioned Schema Management
- ✅ Hibernate Schema Validation (`ddl-auto=validate`)

---

## User Module

### Role Management

- ✅ Role Entity
- ✅ Role Repository
- ✅ Role Service
- ✅ Create Role API
- ✅ Duplicate Role Validation
- ✅ RoleResponse DTO
- ✅ Manual Mapper Pattern

---

# API Endpoints

## Health API

```http
GET /api/v1/health
```

## Role APIs

```http
POST /api/v1/roles
```

Current Response DTO

```text
RoleResponse
```

---

# Database Migration

Flyway manages database schema versioning.

Migration scripts are located at

```text
src/main/resources/db/migration
```

Current migration

```text
V1__create_role_table.sql
```

Application startup flow

```text
Application Starts
        ↓
Flyway Executes Pending Migrations
        ↓
Hibernate Validates Schema
        ↓
Spring Boot Starts Successfully
```

---

# Architecture

```text
Controller
      ↓
Service
      ↓
Repository
      ↓
Spring Data JPA
      ↓
Hibernate
      ↓
MySQL
```

---

# Project Progress

## ✅ Phase 1 — Foundation

- Spring Boot Project Setup
- Java 21
- Maven
- MySQL
- Swagger / OpenAPI
- Health API
- Generic ApiResponse
- BaseEntity
- Validation Utilities

---

## ✅ Phase 2 — Persistence

- Spring Data JPA
- Hibernate
- Flyway
- Spring Data Auditing

---

## 🚧 Phase 3 — Role Management

### Completed

- Role Entity
- Role Repository
- Role Service
- Create Role API
- RoleResponse DTO

### In Progress

- Get Active Roles API
- Get All Roles API (Admin)

### Planned

- Get Role By ID API
- Activate Role API
- Deactivate Role API

---

# Project Status

🚧 Under Development

## Completed

- Spring Boot Foundation
- Health API
- Generic ApiResponse
- BaseEntity
- Validation Utilities
- Spring Data JPA
- Hibernate
- Flyway Integration
- Spring Data Auditing
- Role Module
- Create Role API
- RoleResponse DTO

## Upcoming

- Global Exception Handling
- Bean Validation
- User Management
- Authentication (JWT)
- Nutritionist Module
- Customer Module
- Appointment Module
- Diet Plan Module
- Payment Module
- Notification Module
- Reports
- Docker
- Microservices Migration

---

# Project Vision

NutritionHub aims to demonstrate enterprise-grade backend development using modern Java and Spring technologies while following:

- Clean Architecture
- Domain-Driven Design (DDD)
- Layered Architecture
- Database Versioning with Flyway
- Spring Data Auditing
- REST API Best Practices
- Production-Ready Engineering Practices
- Future Migration to Microservices