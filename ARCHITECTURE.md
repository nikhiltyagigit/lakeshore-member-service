# Architecture

## Current
Modular monolith:
HTTP -> Controllers -> Services -> Repositories -> PostgreSQL

Supporting layers:
DTOs, fixture/API client, utilities, Actuator, minimal admin UI.

## Member flow
Member pages -> LakeshoreClient -> IngestionService -> MemberService.merge() -> PostgreSQL.

Merge invariant:
`incoming eventTime > stored lastEventTime`

## Production
Lakeshore API -> durable queue -> partitioned/tenant-aware bounded workers -> retry/backoff -> DLQ -> PostgreSQL.

Scaling to 5M+ records/tenant:
- queue partitioning
- horizontal workers
- bounded concurrency
- tenant-aware backpressure
- batch DB writes
- indexes
- source rate-limit awareness
- independently scalable read/admin APIs

The modular monolith was chosen specifically for the 140-minute assignment constraint. Queue/DLQ were architectural rather than implemented infrastructure.
