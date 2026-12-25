# Assignment Requirements

- deployed backend
- health/readiness
- minimal admin view
- public Git repo
- incremental commits
- Dockerfile
- tests
- README
- architecture note <=300 words
- AI usage note <=150 words
- strict 140-minute limit

Architecture note must address:
queue, backpressure, idempotency, DLQ, storage trade-offs, 5M-record scaling.

Business rules:
- opted-out members cannot be contacted
- deceased members cannot be contacted
- merge by event time
- ingestion must be idempotent
- tenant separation
