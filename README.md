## Engineering Standards (used by Copilot)
- API guidelines: docs/api-guidelines.md
- Security guidelines: .github/copilot/02-security.md
- Microservices conventions: .github/copilot/03-microservices.md
- Error model: RFC7807 Problem Details (see API guidelines)


# MLOFA Platform

Platforma mikroserwisowa oparta na Spring Boot 3.4.1 i Java 21 z autoryzacją Keycloak.

## OIDC / Keycloak: secret dla `api-gateway`

`api-gateway` jest klientem OIDC i do poprawnego logowania/wymiany tokenów musi użyć `client-secret` z Keycloak.
Ze względów bezpieczeństwa sekret nie jest trzymany w repozytorium  należy go dostarczyć jako zmienną środowiskową: `MLOFA_OIDC_CLIENT_SECRET` (np. w IntelliJ w Run/Debug > Environment variables).

## Struktura projektu

```
mlofa/
├── backend/                    # Mikroserwisy (artifactId: microservices)
│   ├── api-gateway/           # Spring Cloud Gateway - punkt wejścia do systemu
│   ├── config-server/         # Spring Cloud Config Server - centralna konfiguracja
│   ├── eureka-server/         # Netflix Eureka - service discovery
│   ├── home-service/          # Serwis domowy
│   └── todo-service/          # Serwis zadań (TODO)
├── config-repo/               # Repozutorium konfiguracji dla Config Server
├── docs/                      # Dokumentacja projektu
└── infra/                     # Infrastruktura (Docker Compose, Keycloak)
```
