# Testing History

Member ingestion: 115 records processed.

Member idempotency:
- first run created records
- second run processed same source without duplicates
- equal event time ignored
- stale event ignored
- newer event applied

Consent:
- opted-out excluded
- deceased excluded

Final observed:
- 115 members
- 107 eligible
- 8 opted out
- 0 deceased

Claims:
- 4 processed
- duplicate claims prevented
- 2 claims verified for SYN-M-311399

Outcomes:
- 1 stored and retrieved

Health:
- `/api/v1/health` UP
- `/api/v1/ready` READY
- `/actuator/health` UP

Recommended final test command:
`./mvnw clean test`
