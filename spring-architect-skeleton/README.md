# Spring Architect Skeleton

This Maven project contains skeleton wiring for many architect-level patterns:
- Resilience4j (Circuit Breaker / Bulkhead / TimeLimiter)
- Redis rate limiting (Redisson)
- Kafka producer/consumer + DLQ pattern
- Outbox table + poller example
- JWT revocation (Redis) filter skeleton
- Async config and examples
- Quartz job skeleton
- Spring Batch dependency included for partitioning examples
- WebFlux SSE controller
- Streaming S3 upload example

NOTES:
- Replace placeholder addresses and secrets in application.yml before running.
- This skeleton is meant to accelerate implementation and contains minimal example code.
