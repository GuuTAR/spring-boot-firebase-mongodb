# spring-boot-firebase-mongodb
Project template for reusable Spring Boot backends using Firebase Authentication and MongoDB.

## Stack

- Java 25 (Gradle toolchain)
- Spring Boot 4.1 (Gradle, Kotlin DSL)
- MongoDB
- Firebase 

## Project Structure

```
src/main/java/com/guutar/spring_boot_template/
├── SpringBootTemplateApplication.java  # Main entry point
├── config/      # Global configuration (Security, Firebase init, OpenAPI)
├── controller/  # REST endpoints
├── dto/         # Request/response payloads
└── service/     # Business logic (Firebase auth)
```

`exception/`, `model/`, and `repository/` will be added once there's actual content for them (custom exceptions, Mongo entities/repositories).

## Setup

### 1. Configure secrets

Create `src/main/resources/secrets.properties`:
```properties
spring.mongodb.uri=
spring.mongodb.database=

firebase.project-id=
firebase.private-key-id=
firebase.private-key=
firebase.client-email=
firebase.client-id=
firebase.web-api-key=
```
### 2. Run

#### Linux / MacOS

```bash
./gradlew bootRun
```

#### Windows

```bash
gradlew.bat bootRun
```

App listens on `:8080`.

## API docs

Swagger UI: `:8080/docs`
Raw OpenAPI spec: `:8080/v3/api-docs`
