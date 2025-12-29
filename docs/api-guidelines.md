# API Guidelines
These guidelines define how we design and implement HTTP APIs across all services.

## Goals
- Consistency across services (URLs, errors, pagination, auth).
- Backward compatibility and clear versioning rules.
- Secure-by-default behavior.
- Observable and operable APIs (metrics, tracing, correlation IDs).

---

## 1. API Style
### 1.1 REST conventions
- Use resource-oriented URLs (nouns), not verbs.
    - ✅ `GET /customers/{customerId}`
    - ✅ `POST /orders`
    - ❌ `POST /createOrder`
- Prefer plural resource names: `/orders`, `/customers`.
- Use hierarchy only when it reflects ownership/containment:
    - ✅ `/customers/{id}/addresses`
    - ❌ deep nesting beyond 2 levels unless necessary.

### 1.2 HTTP methods
- `GET` = read (must be safe and idempotent)
- `POST` = create / commands / non-idempotent operations
- `PUT` = full replace (idempotent)
- `PATCH` = partial update (idempotent if designed so)
- `DELETE` = delete (idempotent)

### 1.3 Content types
- Requests/Responses use JSON:
    - `Content-Type: application/json`
    - `Accept: application/json`
- For errors use **Problem Details**:
    - `application/problem+json` (RFC 7807)

---

## 2. Versioning & Compatibility
### 2.1 Compatibility rules
- Backward-compatible changes:
    - add optional fields
    - add new endpoints
    - widen enum values (clients must tolerate unknown values)
- Breaking changes:
    - rename/remove fields or endpoints
    - change semantics of existing fields
    - tighten validation in a way that rejects previously valid requests

### 2.2 Versioning approach
- Prefer **URI versioning** for breaking changes:
    - `/api/v1/...`, `/api/v2/...`
- Avoid versioning for internal-only endpoints unless necessary.
- Deprecations:
    - keep old versions available for an agreed deprecation window
    - document deprecation in changelog/release notes

---

## 3. Authentication & Authorization (Keycloak)
- All endpoints must define required auth level:
    - public / authenticated / role-based / scope-based
- JWT must be validated:
    - issuer, signature, expiration
    - audience (if applicable in our setup)
- Authorization should be enforced in code at method level when appropriate:
    - `@PreAuthorize(...)` for business rules
- Never log:
    - `Authorization` header
    - access/refresh tokens
    - cookies
    - credentials or secrets

---

## 4. Request Validation
- Validate at the API boundary using Bean Validation (`jakarta.validation`).
- Fail fast with meaningful, consistent errors.
- Do not rely solely on DB constraints for user-facing validation.
- Reject unknown/invalid values with `400 Bad Request`.
- Use `422 Unprocessable Entity` only if the team explicitly adopts it; otherwise use `400` consistently.

---

## 5. Response Model
### 5.1 Naming and formats
- Use `camelCase` JSON fields.
- Use ISO-8601 for date/time:
    - `2025-12-29`
    - `2025-12-29T12:34:56Z`
- Money:
    - use a structured object (recommended):
        - `{ "amount": "12.34", "currency": "PLN" }`
    - avoid floating point for money
- IDs:
    - use stable string identifiers (UUID/ULID/etc.) as strings.

### 5.2 Create semantics
- On successful create:
    - return `201 Created`
    - include `Location` header with resource URL when applicable
    - response body should contain created representation or at least `id`

---

## 6. Error Handling (RFC 7807)
All services must return errors as **Problem Details** with:
- `Content-Type: application/problem+json`
- a stable `type` (URI-like identifier)
- a concise `title`
- proper `status`
- a user-facing `detail` when safe
- a `traceId` (or `correlationId`) for debugging

### 6.1 Standard error schema
Example:
```json
{
  "type": "https://example.com/problems/validation-error",
  "title": "Validation error",
  "status": 400,
  "detail": "Request validation failed",
  "instance": "/api/v1/orders",
  "traceId": "4bf92f3577b34da6a3ce929d0e0e4736",
  "errors": [
    { "field": "customerId", "message": "must not be blank" }
  ]
}
