# Hexagonal Architecture with Spring Boot

A comprehensive implementation of the Hexagonal Architecture (Ports and Adapters) pattern using Spring Boot. This project demonstrates clean architecture principles with clear separation of concerns between domain logic, application services, and infrastructure.

## Architecture Overview

This project follows the hexagonal architecture pattern with three main layers:

### 1. Domain Layer (Core)
- **Entities**: `User` - Contains business logic and invariants
- **Value Objects**: `UserId`, `Email`, `UserStatus` - Immutable objects with validation
- **Domain Ports**: `UserRepository` - Interfaces defining contracts for external dependencies

### 2. Application Layer
- **Use Cases**: `UserUseCase` - Defines application operations
- **Application Services**: `UserService` - Orchestrates domain objects and coordinates with infrastructure
- **DTOs**: `CreateUserCommand`, `UserResponse` - Data transfer objects for input/output

### 3. Infrastructure Layer
- **Adapters**: 
  - `UserRepositoryAdapter` - JPA implementation of domain repository
  - `UserController` - REST API adapter
- **Entities**: `UserEntity` - JPA entity for persistence
- **Configuration**: `ApplicationConfig` - Dependency injection setup

## Features

- Complete user management (CRUD operations)
- Domain-driven design with rich domain model
- Clean separation of concerns
- Comprehensive validation
- RESTful API
- In-memory H2 database
- Unit and integration tests
- Proper error handling and HTTP status codes

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository:
```bash
git clone <repository-url>
cd hexagonal-architecture-spring
```

2. Build the project:
```bash
mvn clean compile
```

3. Run tests:
```bash
mvn test
```

4. Start the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Database Console
H2 Console is available at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

## API Endpoints

### Create User
```http
POST /api/users
Content-Type: application/json

{
  "email": "john.doe@example.com",
  "firstName": "John",
  "lastName": "Doe"
}
```

### Get All Users
```http
GET /api/users
```

### Get User by ID
```http
GET /api/users/{id}
```

### Get User by Email
```http
GET /api/users/by-email?email={email}
```

### Activate User
```http
PUT /api/users/{id}/activate
```

### Deactivate User
```http
PUT /api/users/{id}/deactivate
```

### Delete User
```http
DELETE /api/users/{id}
```

## Example Usage

### Create a new user:
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "email": "jane.smith@example.com",
    "firstName": "Jane",
    "lastName": "Smith"
  }'
```

### Get all users:
```bash
curl -X GET http://localhost:8080/api/users
```

### Deactivate a user:
```bash
curl -X PUT http://localhost:8080/api/users/{user-id}/deactivate
```

## Project Structure

```
src/main/java/com/hexagonal/
├── domain/
│   ├── model/           # Domain entities and value objects
│   └── port/            # Domain interfaces (ports)
├── application/
│   ├── port/            # Application ports (input/output)
│   └── service/         # Application services (use cases)
├── infrastructure/
│   ├── adapter/         # Infrastructure adapters
│   │   ├── persistence/ # JPA implementation
│   │   └── web/         # REST controllers
│   └── config/          # Configuration classes
└── HexagonalArchitectureApplication.java
```

## Key Principles Demonstrated

1. **Dependency Inversion**: Domain layer doesn't depend on infrastructure
2. **Single Responsibility**: Each class has one clear purpose  
3. **Open/Closed**: Easy to extend with new adapters without modifying core logic
4. **Interface Segregation**: Small, focused interfaces
5. **Separation of Concerns**: Clear boundaries between layers

## Testing

The project includes:
- **Unit Tests**: Domain entity tests (`UserTest`)
- **Integration Tests**: Full application context tests
- **API Testing**: Manual testing via curl commands

Run all tests:
```bash
mvn test
```

## Benefits of This Architecture

- **Testability**: Easy to test business logic in isolation
- **Flexibility**: Easy to swap implementations (e.g., different databases)
- **Maintainability**: Clear separation makes code easy to understand and modify
- **Technology Independence**: Core business logic is independent of frameworks
- **Scalability**: Can easily add new interfaces (GraphQL, messaging, etc.)
