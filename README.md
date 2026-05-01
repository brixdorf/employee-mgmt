# Employee Management System
A Spring Boot web application to manage **Departments** and **Employees** with full Create, Read, and Update operations.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot 3.2.0, Spring MVC |
| ORM | Spring Data JPA, Hibernate |
| Database | H2 (In-Memory) |
| View | JSP, JSTL, EL |
| Validation | Jakarta Bean Validation |
| Testing | JUnit 5, Mockito |
| Build Tool | Maven |
| Language | Java 17 |

---

## Project Structure

```
employee-mgmt/
├── src/main/java/com/app/
│   ├── EmployeeManagementApplication.java
│   ├── DataInitializer.java
│   ├── entity/
│   │   ├── Department.java
│   │   ├── Employee.java
│   │   └── EmployeeDetails.java
│   ├── repository/
│   │   ├── DepartmentRepository.java
│   │   └── EmployeeRepository.java
│   ├── service/
│   │   ├── DepartmentService.java
│   │   └── EmployeeService.java
│   └── controller/
│       ├── HomeController.java
│       ├── DepartmentController.java
│       └── EmployeeController.java
├── src/main/webapp/WEB-INF/views/
│   ├── home.jsp
│   ├── department/
│   │   ├── list.jsp
│   │   ├── add.jsp
│   │   └── edit.jsp
│   └── employee/
│       ├── list.jsp
│       ├── add.jsp
│       └── edit.jsp
├── src/main/resources/
│   └── application.properties
├── src/test/java/com/app/service/
│   ├── DepartmentServiceTest.java
│   └── EmployeeServiceTest.java
└── pom.xml
```

---

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+

### Run the Application

```bash
# Clone the repository
git clone https://github.com/brixdorf/employee-mgmt.git

# Navigate into the project
cd employee-mgmt

# Build and run
mvn spring-boot:run
```

Open your browser and go to: **http://localhost:8080**

---

## Database

The app uses an **H2 in-memory database**. It is automatically created and populated with 10 departments and 10 employees on startup via `DataInitializer.java`.

Access the H2 console at: **http://localhost:8080/h2-console**

| Field | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:employeedb` |
| Username | `sa` |
| Password | *(leave blank)* |

---

## API Endpoints

| Operation | URL | Method |
|---|---|---|
| Home | `/` | GET |
| List Departments | `/departments` | GET |
| Add Department Form | `/departments/add` | GET |
| Save Department | `/departments/add` | POST |
| Edit Department Form | `/departments/edit/{id}` | GET |
| Update Department | `/departments/edit/{id}` | POST |
| List Employees | `/employees` | GET |
| Add Employee Form | `/employees/add` | GET |
| Save Employee | `/employees/add` | POST |
| Edit Employee Form | `/employees/edit/{id}` | GET |
| Update Employee | `/employees/edit/{id}` | POST |

---

## Entity Relationship

```
Department (1) ────── (Many) Employee
    - id                    - id
    - name (unique)         - name
    - location              - email (unique)
    - managerName           - designation
                            - salary
                            - department (FK)
```

---

## Running Tests

```bash
mvn test
```

Tests cover all service methods using Mockito mocks — no real database is touched during testing.

---

## Features

- Auto-populated database with 10 departments and 10 employees on startup
- Server-side form validation with error messages shown inline
- Duplicate detection for department name and employee email
- Employee list fetched via a custom JPQL **INNER JOIN** query
- Flash messages for successful create/update operations
- Clean, dark-themed responsive UI