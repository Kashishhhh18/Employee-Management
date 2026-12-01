# Employee Management API

A Spring Boot REST API for managing employees, built to practise layered architecture.

## Tech stack
- Java 21, Spring Boot 4
- Spring Data JPA (Hibernate)
- Bean Validation
- H2 in-memory database
- Maven

## Architecture
Controller -> Service -> Repository -> Database

- **Entity:** `Employee` maps to the `employees` table
- **Repository:** `EmployeeRepository` with derived queries
- **DTOs:** `EmployeeRequest` (with validation rules) and `EmployeeResponse`
- **Service:** business rules such as duplicate email checks, with `@Transactional`
- **Controller:** REST endpoints under `/api/employees`
- **Exceptions:** custom exceptions plus a global handler for 400, 404 and 409 replies

## Endpoints

| Method | URL | Description | Success |
|---|---|---|---|
| POST | `/api/employees` | Create an employee | 201 |
| GET | `/api/employees` | List all, optional `?department=IT` | 200 |
| GET | `/api/employees/{id}` | Get one employee | 200 |
| PUT | `/api/employees/{id}` | Update an employee | 200 |
| DELETE | `/api/employees/{id}` | Delete an employee | 204 |

Errors: 400 (validation failed), 404 (employee not found), 409 (duplicate email).

## Sample request
```json
{
  "firstName": "Asha",
  "lastName": "Patil",
  "email": "asha.patil@example.com",
  "department": "IT",
  "salary": 85000.00,
  "hireDate": "2024-03-15"
}
```

## Run locally
```bash
./mvnw spring-boot:run
```
The app starts on `http://localhost:8080`. The H2 console is at `/h2-console` (JDBC URL `jdbc:h2:mem:employeedb`, user `sa`, empty password).

## Possible improvements
- Switch to MySQL
- Pagination and sorting
- Unit tests with JUnit and Mockito
- Swagger UI