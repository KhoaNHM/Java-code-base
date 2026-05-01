# ADR 001 — Template security defaults

## Status

Accepted (template baseline)

## Context

The cloneable template must start locally without secrets while still demonstrating Spring Security wiring. Actuator, OpenAPI, and sample APIs need to be reachable for smoke tests and onboarding.

## Decision

- Use a stateless `SecurityFilterChain` with **CSRF disabled** (JSON APIs, no session form posts).
- **Permit** `/actuator/**`, `/swagger-ui/**`, `/v3/api-docs/**`, `/api/**`, and `/error` explicitly.
- **Deny** all other paths so new surface area must be deliberately opened.

## Consequences

- Positive: predictable baseline; unknown paths fail closed.
- Negative: every new HTTP entry point needs a matcher (or a documented change to policy).
- Production services should replace permissive `/api/**` with authenticated routes, OAuth2/resource-server, or mutual TLS as appropriate.

## Follow-up

When adding real endpoints, update `SecurityConfig` and add integration tests for expected 401/403 behaviour.
