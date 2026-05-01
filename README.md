# service-template (Spring Boot)

Cloneable **Java 21** + **Spring Boot 3** + **Maven** single-module project: **`pom.xml` at the repo root** and **`src/main/java`** / **`src/test/java`** in the standard layout (REST, validation, Actuator, Spring Security baseline, springdoc OpenAPI, structured logging + correlation id, global exception handling).

## Prerequisites

- JDK 21 (`JAVA_HOME` set)
- Maven 3.9+ on your `PATH` (or run the same command as CI in a container that has Maven)

## Build and test

```bash
mvn -B clean verify
```

## Run locally

```bash
mvn spring-boot:run
```

With dev profile (human-readable logs):

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

- Health: `http://localhost:8080/actuator/health`
- OpenAPI UI: `http://localhost:8080/swagger-ui/index.html` (or `/swagger-ui.html` redirect)
- Sample API: `GET http://localhost:8080/api/v1/hello`

## Clone → rename → own repo

See **[TEMPLATE.md](TEMPLATE.md)** for placeholders (`com.example.template`, `service-template`), rename scripts, and what to delete after bootstrap.

## Error JSON shape

Failed requests return a stable envelope (`com.example.template.api`):

```json
{
  "success": false,
  "error": {
    "code": "VALIDATION_FAILED",
    "message": "Request validation failed",
    "requestId": "correlation-or-null"
  }
}
```

## Security note

Default matchers are documented in **[docs/adr/001-security-defaults.md](docs/adr/001-security-defaults.md)**. Treat `/api/**` as **permit-all for the template only**; harden before production.

## Docker

```bash
mvn -B clean package
docker build -t service-template:local .
```

The image expects the root artifact jar: `target/service-template-*.jar` (matches root `artifactId`).

## CI

GitHub Actions runs `mvn -B -ntp clean verify` on push/PR to `main` or `master` (adjust branch names in `.github/workflows/ci.yml` if needed).
