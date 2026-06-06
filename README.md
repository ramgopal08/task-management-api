# Task Management REST API

A production-grade RESTful API built with **Spring Boot**, complete with **Swagger documentation**, **JUnit tests**, and proper exception handling.

## Features
- Full CRUD for tasks and categories
- Task priority levels (LOW, MEDIUM, HIGH, URGENT)
- Status tracking (TODO, IN_PROGRESS, DONE)
- Due date management and overdue detection
- Swagger UI for interactive API documentation
- JUnit + Mockito unit tests
- Global exception handling with proper HTTP status codes

## Tech Stack
| Component | Technology |
|-----------|-----------|
| Framework | Spring Boot 3.2 |
| Database | MySQL |
| Documentation | Swagger / OpenAPI 3 |
| Testing | JUnit 5, Mockito |
| Validation | Jakarta Bean Validation |
| Tools | Postman, Git |

## Getting Started

```bash
cd task-management-api
# Update DB credentials in src/main/resources/application.properties
mvn spring-boot:run
```

### Swagger UI
Visit `http://localhost:8080/swagger-ui.html` to explore all endpoints interactively.

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/tasks | Get all tasks (with filters) |
| GET | /api/tasks/{id} | Get task by ID |
| POST | /api/tasks | Create new task |
| PUT | /api/tasks/{id} | Update task |
| DELETE | /api/tasks/{id} | Delete task |
| GET | /api/tasks/status/{status} | Filter by status |
| GET | /api/tasks/priority/{priority} | Filter by priority |
| GET | /api/tasks/overdue | Get overdue tasks |
| PATCH | /api/tasks/{id}/status | Update status only |

## Running Tests

```bash
mvn test
```

## Author
**Mandala Ram Gopal** — [GitHub](https://github.com/ramgopal08)
