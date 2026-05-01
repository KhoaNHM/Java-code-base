# Using this repository as a template

This repo is a **golden template**: each new service should be a **fresh clone** with its own Git remote, then renamed.

## Quick flow

1. **Clone** (or GitHub **Use this template** if enabled).
2. **Run the rename script** (see below) with your coordinates.
3. **Move Java packages** if the script reports manual steps (or use your IDE refactor after text replace).
4. **Verify**: `mvn -B clean verify`.
5. **Set remote**: `git remote set-url origin <your-new-repo-url>`.

## Placeholders (must be replaced)

| Concept | Template value |
|--------|----------------|
| Maven `groupId` | `com.example.template` |
| Root `artifactId` / project name | `service-template` |
| Base Java package | `com.example.template` |
| `spring.application.name` default | `service-template` |

## Rename scripts

From the repository root:

**Windows (PowerShell):**

```powershell
.\scripts\rename-template.ps1 `
  -NewGroupId com.acme.orders `
  -NewRootArtifactId orders-service `
  -NewBasePackage com.acme.orders `
  -NewAppName orders-service
```

**macOS / Linux (bash):**

```bash
chmod +x scripts/rename-template.sh
./scripts/rename-template.sh com.acme.orders orders-service com.acme.orders orders-service
```

Arguments order (bash): `NEW_GROUP_ID` `NEW_ROOT_ARTIFACT_ID` `NEW_BASE_PACKAGE` `NEW_APP_NAME`

The scripts will:

- Replace placeholder strings across `pom.xml`, `*.java`, `*.yml`, `*.md`, `Dockerfile`, and CI workflow.
- Attempt to move `com/example/template` under `src/main/java` and `src/test/java` to the new package path.

## After rename

1. Delete or replace `SampleController` and its tests when you add real APIs.
2. Update `README.md` service description.
3. Confirm `.github/workflows/ci.yml` still matches your default branch name (`main` vs `master`).
4. Run `mvn -B clean verify` and start the app: `mvn spring-boot:run`.
5. Optional: mark the GitHub repository as a **Template repository** in repository settings.

## Docker

```bash
mvn -B clean package
docker build -t your-registry/orders-service:dev .
```

The `Dockerfile` copies root `src/` and expects `target/<artifactId>-*.jar` from the root `pom.xml`.

## What to keep vs delete

| Keep | Usually delete / replace |
|------|---------------------------|
| `api` error types (`ErrorResponse`, …) | `SampleController`, `SampleControllerIT` |
| `GlobalExceptionHandler`, `CorrelationIdFilter` | Demo DTOs under `web.dto` |
| `SecurityConfig` (after hardening) | Placeholder strings in docs |
