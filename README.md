# Hexagonal Architecture with Java and Spring

This is a base project implementing hexagonal architecture in Java with Spring framework.

## Overview

Hexagonal architecture, also known as ports and adapters architecture, is an architectural pattern used to build applications with a focus on separation of concerns and testability. It emphasizes organizing code around business logic and use cases, independent of external concerns such as UI, database, or external services.

This project demonstrates the application of hexagonal architecture using Java and Spring. It separates the core business logic from external concerns such as controllers, repositories, and infrastructure details.

## Structure

The project is designed to be modular, with each module representing a different approach using hexagonal architecture. Each module can be found in separate branches.
You can switch between branches to explore different approaches and implementations.

## Documentation

The API documentation is available using Swagger UI. After running the application locally, you can access the Swagger UI at `http://localhost:8080/swagger-ui.html`.

## Modules

hexagonal-architecture-v1

This module contains a simple project to start studying hexagonal architecture. It provides a basic implementation with minimal dependencies and functionality.

hexagonal-architecture-v2

This module contains a more complex project demonstrating a full-fledged implementation of hexagonal architecture. It includes multiple layers, such as adapters, application, domain, and infrastructure, and showcases various design patterns and best practices.


## Steps to Run the Project
1. git clone
2. point to jdk 22 in project and in environment variables
3. point to maven 3.9.11 in project
4. mvn clean install
5. mvn spring-boot:run
6. Open browser and hit `http://localhost:8080/swagger-ui.html`
7. Explore the API endpoints and test the functionality using postman or swagger UI.
8. login with default user: `admin` and password: `admin` on h2 console : http://localhost:8080/h2/
9. After postman or swagger UI hit, you can see the data in h2 console.
10. postman collection is available in the root folder of the project.

## References

- [Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [H2 Database](https://www.h2database.com/html/main.html)
- [Spring Web](https://spring.io/guides/gs/spring-boot/)
- [Swagger](https://swagger.io/)

## Authors

- Parag Tayade


## Contributions

Contributions are welcome! If you have any ideas for improvements or new features, feel free to open an issue or submit a pull request.
