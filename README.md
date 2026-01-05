# Inventory Management Backend
- [CHAT_HISTORY.md](CHAT_HISTORY.md)
- [PROJECT_STRUCTURE.md](PROJECT_STRUCTURE.md)
## Project Documentation

- Open [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) or `/swagger-ui/index.html`
- Start the application
## Viewing Swagger UI

- Coverage report: `target/site/jacoco/index.html`
- Integration tests: `mvn verify`
- Unit tests: `mvn test`
## Running Tests

   ```
   mvn spring-boot:run
   ```sh
4. Run the application:
   ```
   mvn clean install
   ```sh
3. Build the project:
2. Configure your database in `src/main/resources/application-*.properties`
1. Clone the repository
## Setup Instructions

- Maven 3.8+
- Java 17 or higher
## Prerequisites

- JaCoCo (test coverage)
- JUnit 5, Mockito
- Springdoc OpenAPI/Swagger
- Lombok
- H2 (dev/test), PostgreSQL (prod)
- Spring Data JPA
- Spring Boot
- Java 17+
## Tech Stack

A production-grade, backend-only Spring Boot application for managing categories, products, and SKUs with robust REST APIs, validation, soft delete, and comprehensive documentation.


