# Employee Management CRUD API (Spring Boot)

A simple, complete CRUD REST API — built to demo standard Java enterprise
project structure. No external database needed (uses H2 in-memory DB), so
it runs immediately on any machine with Java + Maven.

## Tech Stack
- Java 17
- Spring Boot 3 (Web, Data JPA, Validation)
- H2 in-memory database
- Maven
- Lombok

## How to Run

1. **Prerequisites**: Install JDK 17+ and Maven. Check with:
   ```
   java -version
   mvn -version
   ```
2. **Run the app** (from the project root folder):
   ```
   mvn spring-boot:run
   ```
3. App starts on: `http://localhost:8080`
4. Optional — view the database in browser:
   `http://localhost:8080/h2-console`
   (JDBC URL: `jdbc:h2:mem:employeedb`, username: `sa`, password: blank)

## API Endpoints

| Action              | Method | URL                                      |
|---------------------|--------|-------------------------------------------|
| Create employee     | POST   | `/api/employees`                          |
| Get all employees   | GET    | `/api/employees`                          |
| Get one employee    | GET    | `/api/employees/{id}`                     |
| Get by department   | GET    | `/api/employees/department/{dept}`        |
| Update employee     | PUT    | `/api/employees/{id}`                     |
| Delete employee     | DELETE | `/api/employees/{id}`                     |

### Sample requests (use curl, Postman, or Thunder Client)

**Create:**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{"name":"Sneha Rao","email":"sneha.rao@example.com","department":"IT","salary":58000}'
```

**Get all:**
```bash
curl http://localhost:8080/api/employees
```

**Get one:**
```bash
curl http://localhost:8080/api/employees/1
```

**Update:**
```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Aarav Sharma","email":"aarav.sharma@example.com","department":"IT","salary":70000}'
```

**Delete:**
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

3 sample employees are pre-loaded on startup (see `data.sql`), so you can
demo GET immediately without creating data first.

## Project Structure (Layered Architecture)

```
src/main/java/com/tcsdemo/employeeapi/
├── EmployeeApiApplication.java   # main() - starts the app
├── model/Employee.java           # Entity - maps to DB table
├── repository/EmployeeRepository.java  # Data access (extends JpaRepository)
├── service/EmployeeService.java  # Business logic
├── controller/EmployeeController.java  # REST endpoints (HTTP layer)
└── exception/                    # Custom errors + global handler
```

This is the **standard layered/N-tier architecture** used in almost every
Java enterprise codebase you'll encounter on a real project:

```
HTTP Request → Controller → Service → Repository → Database
                  ↓             ↓          ↓
              (validation)  (business   (JPA/Hibernate
               & routing)    logic)      auto-generates SQL)
```

## Talking Points for Your Demo

Use these to explain the project confidently, layer by layer:

1. **Entity (`Employee.java`)** — "This class maps directly to a database
   table using JPA annotations. `@Id` and `@GeneratedValue` handle the
   primary key automatically. I used validation annotations like
   `@NotBlank` and `@Email` so bad data gets rejected before it ever
   reaches the database."

2. **Repository** — "I extend `JpaRepository`, which gives me `save()`,
   `findAll()`, `findById()`, `deleteById()` for free — no SQL boilerplate.
   For anything custom, like `findByDepartment`, Spring Data JPA generates
   the query just from the method name."

3. **Service** — "This is where business logic lives. The controller never
   talks to the database directly — it always goes through the service.
   This separation makes the code easier to test and to extend later,
   e.g. adding rules like 'salary can't be reduced.'"

4. **Controller** — "This exposes REST endpoints and maps HTTP verbs to
   Java methods — POST for create, GET for read, PUT for update, DELETE
   for delete. It returns proper HTTP status codes (201 Created, 200 OK,
   404 Not Found, 204 No Content)."

5. **Exception Handling** — "I added a `@RestControllerAdvice` global
   handler so errors return clean JSON instead of stack traces — useful
   for both validation errors and 'employee not found' cases."

6. **Why H2** — "I used an in-memory H2 database so the whole project runs
   standalone with zero setup — perfect for a demo. In a real project,
   you'd just swap the datasource properties to point to MySQL/Oracle/
   PostgreSQL; the rest of the code doesn't change at all, since JPA
   abstracts the database engine."

## What to Study Next (if you have the full 2 days)

- **Day 1**: Get this running, understand each layer above, practice
  explaining the request flow (Controller → Service → Repository → DB)
  out loud. Try all 6 endpoints with curl/Postman.
- **Day 2**: 
  - Add a second entity (e.g. `Department`) with a `@OneToMany`
    relationship to `Employee`, to show you understand relational mapping.
  - Read up on `@Transactional`, DTOs (why you shouldn't expose entities
    directly in real projects), and basic exception handling patterns.
  - Skim Spring Boot basics: what auto-configuration means, what
    `@SpringBootApplication` does, dependency injection with `@Autowired`.

These are the exact concepts TCS interviewers commonly probe for in
Java/Spring Boot rounds, so being able to speak to *why* each layer
exists (not just that it works) will carry you further than the code
itself.
