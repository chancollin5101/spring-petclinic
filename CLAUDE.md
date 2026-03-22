# Spring PetClinic

A sample Spring Boot application demonstrating a veterinary clinic management system with owner, pet, visit, and vet management.

## Required Runtimes

- Java 17 (configured in pom.xml and build.gradle)
- Maven (wrapper included: `./mvnw`) or Gradle (wrapper included: `./gradlew`)

## Build Commands

### Compile (Maven)
```bash
./mvnw clean compile -DskipTests
```

### Run Tests (Maven)
```bash
./mvnw test
```

Tests: 56 total (2 skipped), all passing.

### Compile (Gradle)
```bash
./gradlew build -x test
```

### Run Tests (Gradle)
```bash
./gradlew test
```

## Database

Default: H2 (in-memory). Supports MySQL and PostgreSQL via Spring profiles (`-Dspring.profiles.active=mysql` or `postgres`). Docker Compose file included for MySQL 9.5 and PostgreSQL 18.1.

## Project Structure

- `src/main/java/org/springframework/samples/petclinic/` - Main application code
  - `owner/` - Owner and pet management (controllers, models, repositories)
  - `vet/` - Veterinarian management
  - `system/` - System-level controllers (crash, welcome)
  - `model/` - Base entity classes
- `src/main/resources/` - Configuration and templates
- `src/test/` - Test classes and JMeter test plans
