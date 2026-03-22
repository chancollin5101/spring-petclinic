# Spring PetClinic

A sample Spring Boot application that demonstrates CRUD operations for a pet clinic management system using Spring MVC, Thymeleaf, JPA, and an embedded H2 database.

## Build and Test Commands

### Build (Maven)

```bash
./mvnw clean compile
```

### Run Tests

```bash
./mvnw test
```

Tests: 56 total (54 pass, 2 skipped). Uses JUnit 5 with Spring Boot Test, MockMvc, and Testcontainers for integration tests.

### Run Application

```bash
./mvnw spring-boot:run
```

The application starts on port 8080 by default.

### Alternative Build (Gradle)

```bash
./gradlew build -x test
./gradlew test
```

## Required Runtime

- Java 17 (OpenJDK Temurin 17.0.13 verified)
- Maven wrapper included (`./mvnw`), no separate Maven install needed
- Gradle wrapper included (`./gradlew`), no separate Gradle install needed

## Database Profiles

- **Default (H2):** In-memory, no setup required
- **MySQL:** Activate with `spring.profiles.active=mysql` (requires MySQL instance, see `docker-compose.yml`)
- **PostgreSQL:** Activate with `spring.profiles.active=postgres` (requires PostgreSQL instance, see `docker-compose.yml`)

## Project Structure

- `src/main/java/org/springframework/samples/petclinic/` - Application source
  - `owner/` - Owner, Pet, Visit controllers and repositories
  - `vet/` - Vet controller and repository
  - `model/` - Base entity classes
  - `system/` - Web configuration, cache, welcome/crash controllers
- `src/main/resources/` - Templates (Thymeleaf), static assets, SQL schemas, config
- `src/test/` - Unit and integration tests

## Code Style

The project enforces Spring Java Format and checkstyle. Format validation runs during the `validate` phase. To format code:

```bash
./mvnw spring-javaformat:apply
```
