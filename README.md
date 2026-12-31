# Expense & Budget Tracker REST API

A RESTful backend service built with Java 21 and Spring Boot for tracking daily expenses, filtering by category, validating inputs, and calculating monthly budget summaries.

## Tech Stack
- **Java 21** & **Spring Boot 4**
- **Spring Web MVC** & **Jakarta Bean Validation**
- **Spring Data JPA** & **H2 In-Memory Database**
- **Springdoc OpenAPI (Swagger UI)**
- **JUnit 5 & MockMvc** for automated integration testing

## Quick Start
1. Clone the repository:
   ```bash
   git clone https://github.com<your-username>/Expense-Budget-Tracker.git
   cd Expense-Budget-Tracker
   ```
2. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Open **Swagger UI** in your browser to explore and test endpoints:
   `http://localhost:8080/swagger-ui/index.html`

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/expenses` | Create a new expense (validates title, category & positive amount) |
| `GET` | `/api/expenses` | Retrieve all expenses (supports optional `?category=` filter) |
| `PUT` | `/api/expenses/{id}` | Update an existing expense by ID |
| `DELETE` | `/api/expenses/{id}` | Delete an expense by ID |
| `GET` | `/api/expenses/summary?budget=10000` | Calculate total spent, remaining budget & budget status |
