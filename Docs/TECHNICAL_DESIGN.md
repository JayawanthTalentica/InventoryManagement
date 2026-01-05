# TECHNICAL DESIGN DOCUMENT
E-commerce Inventory Management Service (Spring Boot, Backend-Only)

---

## 1. Overview

This document details the technical design for a backend-only Inventory Management Service, implemented using Spring Boot. The system manages Categories, Products, and SKUs, exposing RESTful APIs for CRUD operations, search, filtering, pagination, and sorting. The design ensures production-grade quality, robust validation, soft deletion, and comprehensive test coverage.

---

## 2. Architecture

- **Framework:** Spring Boot (Java 17+)
- **Persistence:** Spring Data JPA (Hibernate), H2/PostgreSQL (configurable)
- **API:** RESTful, JSON over HTTP
- **Testing:** JUnit 5, Spring Boot Test, Mockito
- **Documentation:** OpenAPI/Swagger

---

## 3. Entity Model

### 3.1 Category

| Field         | Type      | Constraints                        |
|---------------|-----------|------------------------------------|
| id            | UUID      | PK, auto-generated                 |
| name          | String    | Required, unique, 3–100 chars      |
| description   | String    | Required, max 500 chars            |
| status        | Enum      | ACTIVE/INACTIVE/DELETED, required  |
| createdAt     | DateTime  | Auto-set                           |
| updatedAt     | DateTime  | Auto-updated                       |

- **Soft delete:** status=DELETED

### 3.2 Product

| Field         | Type      | Constraints                        |
|---------------|-----------|------------------------------------|
| id            | UUID      | PK, auto-generated                 |
| name          | String    | Required, 3–100 chars              |
| description   | String    | Required, max 500 chars            |
| categoryId    | UUID      | FK to Category, required           |
| status        | Enum      | ACTIVE/INACTIVE/DELETED, required  |
| createdAt     | DateTime  | Auto-set                           |
| updatedAt     | DateTime  | Auto-updated                       |

- **Soft delete:** status=DELETED

### 3.3 SKU

| Field             | Type      | Constraints                        |
|-------------------|-----------|------------------------------------|
| id                | UUID      | PK, auto-generated                 |
| skuCode           | String    | Required, unique, alphanumeric+-,  |
|                   |           | 3–100 chars                        |
| price             | Decimal   | Required, >0                       |
| stockQuantity     | Integer   | Required, >=0                      |
| status            | Enum      | ACTIVE/INACTIVE/DISCONTINUED/DELETED, required |
| productId         | UUID      | FK to Product, required            |
| currency          | String    | Optional, ISO 4217                 |
| barcode           | String    | Optional                           |
| attributes        | JSON      | Optional, key-value pairs          |
| costPrice         | Decimal   | Optional                           |
| weight            | Decimal   | Optional                           |
| dimensions        | String    | Optional                           |
| lowStockThreshold | Integer   | Optional                           |
| createdAt         | DateTime  | Auto-set                           |
| updatedAt         | DateTime  | Auto-updated                       |

- **Soft delete:** status=DELETED

---

## 4. Relationships

- Product.categoryId → Category.id (Many-to-One)
- SKU.productId → Product.id (Many-to-One)
- Category.status affects visibility of Products/SKUs

---

## 5. API Design

### 5.1 Category APIs

| Endpoint                | Method | Description                |
|-------------------------|--------|----------------------------|
| /categories             | POST   | Create Category            |
| /categories/{id}        | GET    | Get Category by ID         |
| /categories/{id}        | PUT    | Update Category            |
| /categories/{id}        | DELETE | Soft Delete Category       |
| /categories             | GET    | List Categories (pagination, sorting) |

- **Sorting:** name, createdAt (asc/desc)
- **Pagination:** page, pageSize (default 10, max 100)

### 5.2 Product APIs

| Endpoint                | Method | Description                |
|-------------------------|--------|----------------------------|
| /products               | POST   | Create Product             |
| /products/{id}          | GET    | Get Product by ID          |
| /products/{id}          | PUT    | Update Product             |
| /products/{id}          | DELETE | Soft Delete Product        |
| /products               | GET    | List Products (search, filter, pagination, sorting) |

- **Search:** name (case-insensitive, partial)
- **Filter:** categoryId
- **Sorting:** name, createdAt (asc/desc)
- **Pagination:** page, pageSize (default 10, max 100)

### 5.3 SKU APIs

| Endpoint                                | Method | Description                |
|------------------------------------------|--------|----------------------------|
| /products/{productId}/skus               | POST   | Add SKU to Product         |
| /products/{productId}/skus/{skuId}       | PUT    | Update SKU                 |
| /products/{productId}/skus/{skuId}       | DELETE | Soft Delete SKU            |
| /products/{productId}/skus               | GET    | List SKUs for Product (pagination, sorting) |

- **Sorting:** price, createdAt (asc/desc)
- **Pagination:** page, pageSize (default 10, max 100)

---

## 6. Validation & Error Handling

- All required fields validated per entity rules.
- Uniqueness enforced for Category.name and SKU.skuCode.
- Field constraints (length, format, value ranges) enforced.
- 400 Bad Request for validation errors (field, message).
- 404 Not Found for missing entities.
- 400 Bad Request for invalid relationships (e.g., non-existent categoryId/productId).
- 409 Conflict for uniqueness violations (if needed).
- Error responses follow a standard format: timestamp, status, error, message, path, field (if applicable).

---

## 7. Soft Deletion & Status Handling

- All list/search APIs exclude entities with status=DELETED.
- Deletion sets status=DELETED and updates updatedAt.
- Entities with status=INACTIVE or DELETED are not considered active for business logic.

---

## 8. Transaction Management

- All create/update/delete operations are transactional.
- Multi-entity operations (if any) are atomic.
- Rollback on any failure.

---

## 9. Testing Strategy

- **Unit Tests:** Service, validation, and repository layers.
- **Integration Tests:** API endpoints, DB interactions.
- **Coverage:** Minimum 80% (measured via JaCoCo or similar).
- **Scenarios:** CRUD, validation failures, not found, pagination, sorting, filtering, transaction rollback.

---

## 10. Documentation

- OpenAPI/Swagger auto-generated docs.
- README with setup, run, and test instructions.
- PROJECT_STRUCTURE.md for codebase overview.
- CHAT_HISTORY.md for chat export.

---

## 11. Extensibility & Best Practices

- Layered architecture: Controller, Service, Repository, Domain, DTOs.
- DTOs for API requests/responses.
- Exception handling via @ControllerAdvice.
- Use of Lombok for boilerplate reduction (optional).
- Configuration via application.properties/yaml.

---

## 12. Out of Scope

- Authentication/authorization
- Bulk/batch APIs
- Partial updates (PATCH)
- Performance tuning for large datasets
- Concurrency handling

---

This design ensures clarity, maintainability, and alignment with the PRD and clarifications. No code will be written until further instruction.

