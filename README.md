# Employee Management API

REST API for employee management, developed for the Java Senior technical assessment.

## Technology stack

- Java 17
- Spring Boot 2.7.18
- Spring Web and Spring Data JPA / Hibernate
- H2 in-memory database
- Bean Validation
- Lombok (boilerplate reduction)
- Java Records for immutable request/response models
- JUnit 5, Mockito and Spring Boot Test
- Swagger UI / OpenAPI
- Spring Boot Actuator
- Docker (multi-stage build)
- Postman collection
- HTTP request-header logging with sensitive values masked
El proyecto utiliza Git Flow para organizar el desarrollo:

- main: contiene la versión estable del proyecto.
- develop: integra los cambios antes de publicarlos.
- feature/*: ramas destinadas al desarrollo de nuevas funcionalidades.

Los cambios se integran mediante Pull Requests para facilitar su revisión.
## Requirements

For local execution:

- JDK 17
- Maven 3.6+

For container execution:

- Docker Engine / Docker Desktop

## Build and test

Run all unit and integration tests:

```bash
mvn clean test
```

Package the application:

```bash
mvn clean package
```

Run the application locally:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Docker (optional)

A Dockerfile is included as an optional deliverable. Docker is not required to run or demonstrate the API; the application can be started locally with Maven and tested from Postman. No Docker image needs to be built for the assessment evidence.

If you want to build the image later, run this command from the project root (the folder containing the Dockerfile):

```bash
docker build -t employee-management-api:1.0 .
```

Run the container:

```bash
docker run --name employee-management-api -p 8080:8080 employee-management-api:1.0
```

Stop and remove the container:

```bash
docker stop employee-management-api
docker rm employee-management-api
```

The image uses a multi-stage build: Maven compiles, tests and packages the application in the build stage; the final image contains only the Java runtime and executable JAR. H2 is configured in memory, so its data is temporary and is lost when the application/container is stopped.

## Useful URLs

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 Console: http://localhost:8080/h2-console
- Health: http://localhost:8080/actuator/health

H2 console connection:

- JDBC URL: `jdbc:h2:mem:employeesdb`
- User: `sa`
- Password: leave empty

## Postman collection

Import `postman/Employee-management-API.postman_collection.json` into Postman.

The collection uses the collection variables:

- `baseUrl`: defaults to `http://localhost:8080`.
- `employeeId`: populated automatically by the create request after a successful response.

Run the requests in order:

1. Create employee
2. Get all employees
3. Get employee by ID
4. Search employees by partial name
5. Partially update employee
6. Delete employee

The create request includes a Postman test that stores the generated employee ID for the following requests.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/employees` | List employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create one or more employees |
| PUT | `/employees/{id}` | Update all or selected fields |
| DELETE | `/employees/{id}` | Delete employee |
| GET | `/employees/search?name=ana` | Search by partial name |

### Create employees

POST accepts an array. Include one object to create one employee or multiple objects to create several employees in a single request.

```json
[
  {
    "firstName": "Ana",
    "middleName": "Maria",
    "paternalSurname": "Lopez",
    "maternalSurname": "Garcia",
    "age": 29,
    "sex": "Female",
    "birthDate": "15-04-1997",
    "position": "Backend Developer"
  }
]
```

`createdAt` is generated automatically by the application. `active` defaults to `true` when omitted. `birthDate` must use `dd-MM-yyyy`.

### Partial update

PUT accepts only the fields that should change:

```json
{
  "position": "Senior Backend Developer",
  "active": false
}
```

### Search

```http
GET /employees/search?name=ana
```

Search is case-insensitive and checks first name, middle name and both surnames.

## Logging

`HttpHeadersLoggingFilter` logs the HTTP method, request URI and incoming request headers. Sensitive headers are masked as `[REDACTED]`, including `Authorization`, `Proxy-Authorization`, `Cookie`, `Set-Cookie` and `X-API-Key`. Query-string values and request bodies are not logged by this filter.

## Project structure

```text
src/main/java/com/example/employees
├── config          # HTTP request-header logging filter
├── constants       # API paths, messages and domain constants
├── controller      # REST endpoints
├── dto             # Java records for API input/output
├── entity          # JPA entity
├── exception       # Custom exceptions and global error handling
├── mapper          # DTO/entity mapping
├── repository      # Spring Data JPA repository
└── service         # Business logic

postman/
└── Employee-management-API.postman_collection.json

.github/workflows/ci.yml  # GitHub Actions: build, tests and OWASP scan
docs/GIT-FLOW.md          # Branching workflow
evidencias/               # Real screenshots and evidence checklist
Dockerfile
.dockerignore
```

## Design decisions

- Java Records are used for request and response DTOs because these objects carry data and do not need mutable setters.
- The JPA entity remains a regular class. Lombok generates getters, setters and the no-argument constructor required by JPA. `@Data` is intentionally avoided on entities to prevent generated `equals`, `hashCode` and `toString` methods from causing persistence or relationship issues.
- Constants centralize endpoint paths, reusable messages, date format and domain validation limits. Framework metadata and JPQL syntax remain close to the declarations they describe instead of creating constants for every incidental string.
- The service layer owns business operations and transaction boundaries. The mapper keeps conversion logic out of the controller and service.
- Global exception handling returns consistent JSON errors and appropriate HTTP status codes.
- The HTTP logging filter records request headers while masking credential and session headers to avoid exposing secrets in logs.
- Docker uses a multi-stage build to separate compilation/testing from the smaller runtime image.

## Tests

The test suite includes:

- Service unit tests with JUnit 5 and Mockito: retrieval, not-found behavior, batch creation, validation, update, deletion and search.
- Controller integration tests with MockMvc and the H2 test database: successful creation, automatic fields, request validation, invalid date format and not-found response.

Run the suite with `mvn clean test`.

## HTTP responses

- `200 OK`: successful read or update
- `201 Created`: employee records created
- `204 No Content`: employee deleted
- `400 Bad Request`: invalid request or validation errors
- `404 Not Found`: employee does not exist

## CI/CD and DevSecOps basics

The repository includes a GitHub Actions workflow at `.github/workflows/ci.yml`. On pushes to the documented Git Flow branches and on pull requests to `main` or `develop`, it runs:

- Maven `clean verify` using Java 17, including the automated test suite.
- OWASP Dependency-Check against Maven dependencies, producing HTML and JSON reports.
- Uploads test and OWASP reports as workflow artifacts for 14 days. Download important reports and save real screenshots in `evidencias/` before the artifacts expire.

The OWASP scan is configured to report findings without failing the workflow based on the CVSS threshold; findings must still be reviewed and addressed. This is a basic security check, not a guarantee that the application is vulnerability-free. GitHub Actions must be run from a GitHub repository to generate actual results.

Git Flow is documented in `docs/GIT-FLOW.md`. It is a branching convention that uses Git; it does not replace Git or the CI pipeline. Create the branches in the remote repository as part of the practical demonstration.

## Scope notes

- H2 is configured in memory; data is cleared when the application stops.
- The project includes basic CI automation and dependency vulnerability scanning. It does not include authentication/authorization with Spring Security, a deployment pipeline, or infrastructure provisioning.
- Docker execution is not required for this assessment; the Dockerfile is supplied as an optional deliverable.
- Store actual evidence screenshots in `evidencias/`. Do not include credentials, tokens or fabricated results.
- All source code, identifiers and API documentation are written in English, as required by the assessment.
