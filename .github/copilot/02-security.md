# Security guidelines (Keycloak + Spring Boot)

## Authentication / Authorization
- Use Keycloak (OIDC) as the IdP; do not implement custom auth flows.
- Treat JWT as untrusted input: validate issuer, audience, signature, expiration.
- Enforce authorization at method level where appropriate (@PreAuthorize) AND at API gateway if present.

## Tokens & sessions
- Never log tokens, authorization headers, cookies, or PII.
- If token introspection is used, cache results with short TTL and handle outages safely.
- Prefer short-lived access tokens; use refresh tokens only where required.

## Input validation & output encoding
- Validate at API boundary using Bean Validation annotations.
- For persistence: use parameterized queries / JPA criteria; avoid string concatenation.
- For web output: avoid returning raw HTML; default to JSON.

## Data protection
- Classify data: PII, secrets, credentials, access tokens.
- Apply encryption at rest where required; use platform KMS/vault.
- Use strong password hashing only via standard libs (BCrypt/Argon2) when relevant.

## HTTP security
- Enforce HTTPS; never disable hostname verification.
- Set secure headers as per standards (HSTS, X-Content-Type-Options, etc.) if the service serves browsers.
- Use CSRF protection for browser-based sessions; for pure APIs with JWT, CSRF typically not needed.

## Logging & auditing
- Structured logs, no sensitive data, redact where necessary.
- Audit security-relevant actions (role changes, admin operations).
- Use rate limiting at edge when applicable.

## Dependency & supply chain
- Avoid new dependencies unless necessary.
- Prefer maintained libraries with good security posture.
