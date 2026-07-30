# NutritionHub

NutritionHub is an enterprise-grade backend application built using Java 21 and Spring Boot.

## Technology Stack

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- MySQL
- Maven
- Swagger

## Current Features

### Infrastructure
- Health Check API
- Generic API Response Wrapper
- Base Entity
- Validation Utilities

### User Module
- Role Management
- Create Role API
- Repository Layer
- Service Layer
- DTO Pattern
- Manual Mapper Pattern

## API

### Health API

GET /api/v1/health

### Role API

POST /api/v1/roles

## Architecture

Controller
↓
Service
↓
Repository
↓
MySQL

## Project Status

🚧 Under Development

Current Milestone:
- ✅ Create Role API Completed
- ⏳ Bean Validation
- ⏳ Global Exception Handling
- ⏳ Auditing
- ⏳ Spring Security