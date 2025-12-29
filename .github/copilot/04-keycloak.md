# Keycloak integration specifics

- Resource server: validate JWT using Spring Security OAuth2 resource server.
- Map roles/authorities consistently:
    - realm roles -> ROLE_<name>
    - client roles -> ROLE_<client>_<name> (if used)
- Avoid reading roles from non-standard claims unless configured.
- Prefer fine-grained permissions via scopes/claims when possible.
- Enforce audience and issuer checks; do not accept tokens from unknown realms.
