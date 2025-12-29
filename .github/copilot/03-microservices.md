# Microservices architecture guidelines

## Service boundaries
- A service owns its data store. No direct DB access from other services.
- APIs are contract-first. Keep DTOs stable; version endpoints if breaking.
- Prefer async messaging for cross-service workflows; design for eventual consistency.

## Resilience
- Use timeouts, retries with backoff, and circuit breakers for outbound calls.
- All outbound clients must set connect/read timeouts.
- Implement bulkheads where heavy load is expected.

## Observability
- Emit metrics for key operations (latency, errors, throughput).
- Use tracing propagation (W3C traceparent).
- Add meaningful spans around remote calls and critical business steps.

## Error handling
- Use RFC7807 Problem Details for HTTP errors.
- Return consistent error codes and include a correlationId.
- Do not leak internal exceptions/messages to clients.

## Testing
- Unit tests for business rules.
- Integration tests with Testcontainers for DB/message brokers.
- Contract tests for key APIs/events when feasible.
