# Project Structure: Inventory Management Backend

```
InventoryManagement/
├── Docs/                  # Project documentation, PRD, design, task tracking
├── inventory-management/  # Main Spring Boot application source
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/inventory/
│   │   │   │   ├── controller/   # REST controllers (API layer)
│   │   │   │   ├── dto/          # DTOs for requests/responses
│   │   │   │   ├── exception/    # Custom exceptions & global error handler
│   │   │   │   ├── mapper/       # DTO/entity mappers
│   │   │   │   ├── model/        # JPA entities
│   │   │   │   ├── repository/   # Spring Data JPA repositories
│   │   │   │   ├── service/      # Service interfaces
│   │   │   │   ├── service/impl/ # Service implementations
│   │   │   │   ├── util/         # Utility classes (pagination, etc.)
│   │   │   ├── resources/        # application.properties, db config
│   │   ├── test/                 # Unit & integration tests
├── README.md
├── PROJECT_STRUCTURE.md
├── CHAT_HISTORY.md
```

## Layer Responsibilities
- **controller/**: Exposes REST APIs, delegates to service layer, handles HTTP specifics
- **dto/**: Defines request/response models, validation annotations, OpenAPI schemas
- **exception/**: Custom exceptions and global error handling (@ControllerAdvice)
- **mapper/**: Maps between entities and DTOs (manual or MapStruct)
- **model/**: JPA entities, enums, auditing, soft delete
- **repository/**: Spring Data JPA interfaces, custom queries
- **service/**: Business logic contracts (interfaces)
- **service/impl/**: Business logic implementations, transaction boundaries
- **util/**: Reusable helpers (pagination, etc.)

## Docs Folder
- **Docs/PRD.md**: Product requirements
- **Docs/TECHNICAL_DESIGN.md**: Technical design
- **Docs/TASK_BREAKDOWN.md**: Implementation task list
- **Docs/TASK_PROGRESS.md**: Task status tracking

