# User Service

Spring Boot REST service for creating and retrieving users, backed by an H2 in-memory database.

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/users` | Create a user |
| `GET` | `/api/users/{id}` | Get a user by id |

### Create user

```http
POST /api/users
Content-Type: application/json

{
  "name": "Alice",
  "email": "alice@example.com"
}
```

Response `201`:

```json
{
  "id": 1,
  "name": "Alice",
  "email": "alice@example.com",
  "createdAt": "2024-01-01T12:00:00Z"
}
```

### Get user

```http
GET /api/users/1
```

## Requirements

- JDK 17+ (JDK 21 recommended; Java 25 works with the Byte Buddy experimental flag already set in the Maven plugins)

## Run locally

```bash
mvn spring-boot:run
```

App listens on `http://localhost:8080`. H2 console: `http://localhost:8080/h2-console`  
(JDBC URL: `jdbc:h2:mem:userdb`, user: `sa`, blank password).

## Tests

### Unit + in-process integration tests

```bash
mvn test
```

Runs Mockito unit tests and in-process `@SpringBootTest` API tests. Post-deployment tests are not part of `mvn test` or `mvn install`.

### Post-deployment integration tests

These hit a **live** base URL with Rest Assured (tag: `post-deployment`). They are not bound to `mvn test` or `mvn install`.

1. Start or deploy the service.
2. Run:

```bash
mvn failsafe:integration-test failsafe:verify -DbaseUrl=http://localhost:8080
```

Or with an env var:

```bash
# PowerShell
$env:BASE_URL="http://localhost:8080"
mvn failsafe:integration-test failsafe:verify
```

```bash
# bash
BASE_URL=http://your-host:8080 mvn failsafe:integration-test failsafe:verify
```

## Build jar

```bash
mvn -DskipTests package
java -jar target/user-service-1.0.0-SNAPSHOT.jar
```
