# Lakeshore Member Ingest-and-Merge Service — Complete Project Context

## Project
Innovaccer take-home assignment: **idempotent ingest-and-merge service for Lakeshore member exports**.

Stack: Java 17, Spring Boot 4.0.11, Spring Data JPA, PostgreSQL, Maven, Docker/Colima.

Required deliverables included a deployed backend, health/readiness endpoints, minimal admin view, public Git repo, Dockerfile, tests, README, architecture note <=300 words, AI-usage note <=150 words, with a strict 140-minute limit.

## Core requirements
- Ingest member exports.
- Merge golden member records by **event time**, not file order.
- Make ingestion idempotent.
- Respect `outreach_opt_out` and `deceased_date`.
- Ingest recent claims.
- Persist outreach outcomes.
- Provide health/readiness and minimal admin statistics.
- Document queue, backpressure, idempotency, DLQ, storage trade-offs, and scaling to 5M records/tenant.

## Source API
Base URL supplied:
`https://api.lakeshore-health-partners-aco.example/v1`

Endpoints supplied:
- `GET /v1/members?page=N`
- `GET /v1/claims/recent`
- `POST /v1/outcomes`
- `GET /v1/metadata`

Pagination size: 50. Rate limit: 3 req/sec. HTTP 429 provides `Retry-After`. The `.example` endpoint was not externally reachable in the assignment environment, so local fixtures were used.

## Member rules
Members contain identity/contact/risk/gap fields plus:
- `outreach_opt_out`
- `deceased_date`
- `last_contact_at`
- `last_contact_outcome`

Opt-out input was inconsistent (`N`, `0`, `no`, `TRUE`, empty). Implementation treats `y/yes/true/1` as true and other/blank values as false.

A member may be contacted only when:
- outreach opt-out is false
- deceased date is null

## Architecture
A **modular monolith** was intentionally chosen because of the 140-minute limit.

Logical packages:
- controller
- service
- repository
- entity
- dto
- client
- config
- util

PostgreSQL is the system of record.

Production architecture was described as:
source API -> durable queue -> bounded tenant-aware workers -> retries/backoff -> DLQ -> PostgreSQL.

Queue/DLQ infrastructure was intentionally not implemented separately due to time.

## Member merge
Logical identity:
`tenantId + mbrId`

Rule:
- no existing member -> create
- incoming event time newer than stored -> update
- incoming event time equal -> ignore
- incoming event time older -> ignore

This protects the golden record from stale files and repeated snapshots.

## Main implementation
Member entity stores:
- UUID internal id
- tenantId
- mbrId
- name/sex/birth year/language/phone
- careManager
- riskLevel
- openGaps
- lastContactAt
- lastContactOutcome
- outreachOptOut
- deceasedDate
- lastEventTime

`openGaps` uses JPA `@ElementCollection(fetch = EAGER)`.

No Lombok was used.

## Member ingestion
Fixtures:
`src/main/resources/fixtures/members/page_1.json`
`page_2.json`
`page_3.json`

`LakeshoreClient` reads the JSON fixtures from the classpath. `IngestionService` follows `next_page` and converts `snapshot_date` to UTC `OffsetDateTime`.

Endpoint:
`POST /api/v1/ingest/members`

Header:
`X-Tenant-Id: lakeshore`

Observed:
`processed = 115`

## Idempotency validation
The members table was reset with:
```bash
docker exec -it lakeshore-postgres psql -U postgres -d lakeshore -c "TRUNCATE TABLE members CASCADE;"
```

Ingestion processed 115 records. Re-ingestion processed the same source records without creating duplicates. Equal event times were ignored.

Example member:
`SYN-M-311399`

Final event time observed:
`2026-12-12T00:00:00Z`

## Claims
Implemented entity/repository/service/ingestion/controller/DTO.

Endpoint:
`POST /api/v1/ingest/claims`

Observed:
`processed = 4`

Retrieval:
`GET /api/v1/claims/{mbrId}`

Duplicate protection uses:
`tenant_id + mbr_id + code + service_date`

For `SYN-M-311399`, two claims were verified:
- 80053 / 2026-12-02 / Laboratory panel
- 99213 / 2026-12-01 / Office visit

## Outcomes
Implemented outcome entity/repository/service/controller/DTO.

Endpoint:
`POST /api/v1/outcomes`

Example:
```json
{
  "mbr_id": "SYN-M-311399",
  "outcome": "contacted",
  "notes": "Member reached successfully"
}
```

Retrieval:
`GET /api/v1/outcomes/{mbrId}`

One outcome was verified.

## Health/readiness
- `GET /api/v1/health` -> `{"service":"lakeshore-member-service","status":"UP"}`
- `GET /api/v1/ready` -> `{"service":"lakeshore-member-service","status":"READY"}`
- `GET /actuator/health` -> overall UP; DB, disk, liveness, readiness, ping and SSL were observed.

## Admin
Endpoint:
`GET /api/v1/admin/stats`

Observed:
```json
{
  "tenantId": "lakeshore",
  "totalMembers": 115,
  "totalClaims": 4,
  "totalOutcomes": 1,
  "eligibleCallList": 107,
  "optedOut": 8,
  "deceased": 0
}
```

Minimal dashboard:
`http://localhost:8080/admin.html`

## Tests
Tests were initially placed under `src/main/java`, causing JUnit import errors. They were moved to `src/test/java`.

Member tests:
- create member
- ignore stale event
- ignore equal event
- update newer event
- exclude opted-out members

Claim tests:
- create claim
- reject duplicate claim

Recommended validation:
```bash
./mvnw clean test
```

## Docker
Docker Engine ran through **Colima**; Docker Desktop was not required.

PostgreSQL:
```bash
docker run --name lakeshore-postgres   -e POSTGRES_DB=lakeshore   -e POSTGRES_USER=postgres   -e POSTGRES_PASSWORD=postgres   -p 5432:5432   -d postgres:16
```

Dockerfile:
```dockerfile
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/lakeshore-member-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build:
```bash
./mvnw clean package -DskipTests
docker build -t lakeshore-member-service .
```

Do not ignore `target/` in `.dockerignore`, because the Dockerfile copies the JAR from it.

## Maven
System `mvn` was unavailable. Maven wrapper was used:
`./mvnw`

JAR:
`target/lakeshore-member-service-0.0.1-SNAPSHOT.jar`

## GitHub
Final SSH remote:
`git@github.com:nikhiltyagigit/lakeshore-member-service.git`

Public repository:
`https://github.com/nikhiltyagigit/lakeshore-member-service`

`git push -u origin main` succeeded.

## ngrok / submission
ngrok was installed using:
`brew install ngrok`

Public submission URL:
`https://whimsical-wake-usher.ngrok-free.app`

Health:
`https://whimsical-wake-usher.ngrok-free.app/api/v1/health`

Assignment form was submitted successfully.

## Scope cut
Not implemented as production infrastructure:
- durable queue
- actual DLQ broker
- production retry worker
- advanced tracing/metrics
- admin authentication
- rich admin UI
- production batching/partitioning
- live external API connectivity

These were documented as production improvements.

## Future improvements
- real API client and Bearer token configuration
- 429/Retry-After handling
- durable queue + DLQ
- exponential backoff
- batch writes
- DB indexes
- count queries instead of `findAll()` for admin statistics
- integration tests/Testcontainers
- admin authentication
- structured logging/correlation IDs
- metrics/tracing
- full Docker Compose deployment
- source API concurrency control

## Important distinction
Future discussions must distinguish between:
1. features actually implemented and verified,
2. architecture that was proposed,
3. scope intentionally cut because of the 140-minute constraint.
