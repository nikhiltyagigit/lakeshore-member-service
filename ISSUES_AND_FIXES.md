# Issues and Fixes

## Maven unavailable
`mvn` was not installed. Used project wrapper:
`./mvnw`

## JUnit imports unresolved
Tests were under `src/main/java`. Moved them to `src/test/java`.

## Docker initially unavailable
Final environment used Docker Engine through Colima.

## Docker legacy builder warning
Ignored because the image built successfully; not worth spending assignment time on.

## .dockerignore risk
`target/` must not be ignored because Dockerfile copies the built JAR from `target/`.

## Git push failed
Initial remote used placeholder username and password auth failed. Fixed via GitHub CLI + SSH:
`git@github.com:nikhiltyagigit/lakeshore-member-service.git`

## ngrok unavailable
Installed with:
`brew install ngrok`
Then authenticated.

## Stale event during early validation
Reset members:
`TRUNCATE TABLE members CASCADE;`
Then re-ingested from a clean state.

## Duplicate ingestion concern
Solved with tenant + member identity and event-time comparison.

## Duplicate claims
Solved with tenant + member + code + service-date uniqueness/existence checking.
