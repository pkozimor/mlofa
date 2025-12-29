# Copilot Instructions (Project-wide)

You are working in a Java 21 + Spring Boot microservices repository with Keycloak-based auth.

## Non-negotiables
- Prefer secure-by-default solutions.
- No secrets in code, logs, configs, tests. Use env vars / vault placeholders.
- No custom crypto. Use standard libs and recommended algorithms.
- Never disable TLS/hostname verification or security checks "for convenience".
- Avoid introducing new dependencies unless requested; prefer existing stack.

## Code style & quality
- Write idiomatic Java 21, prefer records for DTOs, sealed types where useful.
- Use constructor injection. Avoid field injection.
- Favor immutability. Minimize side effects.
- Keep methods small and focused; avoid deep nesting.
- Validate inputs at API boundary (Bean Validation). Fail fast with clear errors.
- Use Optional carefully (not in entities). Avoid returning null.
- Use SLF4J logging, structured logs (key=value), no sensitive data.

## Spring Boot conventions
- Use @ConfigurationProperties for configs; no scattered @Value.
- Use `@ControllerAdvice` for error handling. Use Problem Details (RFC7807) for APIs.
- Transactions: annotate service-layer boundaries, avoid transactions in controllers.
- Use test slices appropriately (@WebMvcTest, @DataJpaTest), and Testcontainers for integration.

## Microservices conventions
- Every service must expose: /actuator/health, /actuator/info, metrics, tracing.
- Propagate correlation IDs (traceId) and include them in logs.
- Use idempotency for message handlers and external calls where needed.
- Avoid distributed transactions. Use outbox/saga patterns.

## Deliverables for any change
- Add/adjust tests (unit/integration) and update docs if behavior changes.
- Provide a short rationale in comments/commit message when adding new patterns.