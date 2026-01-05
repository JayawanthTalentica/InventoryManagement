# Inventory Management Backend

This is a backend-only Spring Boot application for managing categories, products, and SKUs in an e-commerce inventory system.

## Features
- Category, Product, and SKU management
- RESTful APIs with CRUD, search, filtering, pagination, and sorting
- Soft delete and status handling
- Validation and error handling
- H2 (dev) and PostgreSQL (prod) support
- OpenAPI/Swagger documentation

## Tech Stack
- Java 17+
- Spring Boot
- Spring Data JPA
- H2, PostgreSQL
- Lombok
- Maven

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven

### Running the Application

1. Clone the repository
2. Navigate to the project directory (`inventory-management`)
3. Build the project:
   ```
   mvn clean install
   ```
4. Run the application:
   ```
   mvn spring-boot:run
   ```
5. Access Swagger UI at: `http://localhost:8080/swagger-ui.html`

### Profiles
- `dev` (default): Uses H2 in-memory database
- `prod`: Uses PostgreSQL (configure credentials in `application-prod.properties`)

## Project Structure
- `src/main/java`: Application source code
- `src/test/java`: Unit and integration tests
- `src/main/resources`: Configuration files

## Documentation
- See `Docs/TECHNICAL_DESIGN.md` for technical design
- See `Docs/TASK_BREAKDOWN.md` for implementation plan

---

For more details, refer to the project documentation in the `Docs` folder.

