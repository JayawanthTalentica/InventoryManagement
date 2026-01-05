# E-commerce Inventory Management Service

## 1. Purpose

This Product Requirements Document (PRD) defines the requirements for a simple
E-commerce Inventory Management Service.

The solution is expected to be implemented as a **backend-only application**
using **Spring Boot** (or an equivalent backend framework) and REST APIs.

Authentication and authorization are **out of scope** for this assignment.

You can assume that the system is used by an **Admin** who has full access to
manage **Categories, Products, and SKUs**.

---

## 2. Entities & Relationships

### 2.1 Entities

- **Category**
    - Used to group products.
    - Example: Electronics, Apparel

- **Product**
    - Represents a general product concept.
    - Example: "iPhone 15"

- **SKU**
    - Represents a sellable variant of a product.
    - Example: "iPhone 15 - 128GB - Black"

---

### 2.2 Relationships

- A **Product** belongs to **one Category**
- A **Product** can have **multiple SKUs**
- A **SKU** belongs to **one Product**

---

## 3. Functional Requirements

### 3.1 Category APIs

The system must provide REST APIs to:

- Create a Category
- Retrieve a Category by ID
- Update a Category
- Delete a Category
- List all Categories

---

### 3.2 Product APIs

The system must provide REST APIs to:

- Create a Product
- Retrieve a Product by ID
- Update a Product
- Delete a Product
- List Products with:
    - Search by product name
    - Filter by Category
    - Pagination using `page` and `pageSize` parameters

Constraints:
- Each Product **must belong to an existing Category**

---

### 3.3 SKU APIs

The system must provide REST APIs to:

- Add SKUs to a Product
- Update SKUs of a Product
- Delete SKUs of a Product
- Retrieve all SKUs for a Product

Constraints:
- Each SKU **must belong to a valid Product**

---

## 4. Expectations & Quality Requirements

- The code must be **production-grade**
- Proper handling of:
    - Validations
    - Entity relationships
    - Edge cases
- Unit tests must be written
- A test coverage report must be generated and shared
- For **I3 and above**:
    - High code quality
    - Clean code structure
    - API documentation
    - Complete or near-complete test coverage

---

## 5. Deliverables

- A new **GitHub PRIVATE repository** created using the Talentica email ID
- Entire solution pushed to the repository
- Repository access shared with:
    - `odmistryTal`
    - `onileshmallick1606`
    - `Sachin-Salunke-Talentica`

The repository must contain:

- Entire source code
- `README.md`
    - Project overview
    - Setup instructions
    - Run instructions
- `PROJECT_STRUCTURE.md`
- `CHAT_HISTORY.md`
    - Export of the entire chat history
    - If multiple chat windows were used, merge and stitch all history into a
      single file
