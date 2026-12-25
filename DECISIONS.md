# Decisions

- Modular monolith: fastest safe structure for 140-minute limit.
- PostgreSQL: durable relational system of record.
- Tenant + member ID: logical member identity.
- Event time: prevents stale file order from overwriting newer data.
- Equal timestamps: ignored for idempotency.
- Opt-out normalization: y/yes/true/1 are true.
- Blank/unrecognized opt-out: false in this implementation.
- Claims uniqueness: tenant + member + code + service date.
- Fixture ingestion: supplied `.example` API was not reachable.
- Minimal admin UI: requirement satisfied without UI overengineering.
- Queue/DLQ: architectural only, intentionally cut.
- No Lombok.
- Java 17.
- Maven wrapper.
- Docker Engine via Colima.
