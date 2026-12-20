# Integration tests run against PostgreSQL via Testcontainers

_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._

Integration tests obtain their database from Testcontainers: each run starts a PostgreSQL container using the same image and version as the Compose service, points Spring Boot's datasource at it, and throws it away afterwards. Test data is isolated per run, so no test depends on another's leftovers. The booking overlap rule is proven against real PostgreSQL — the same engine, locking and range behaviour that will enforce it in production — rather than a stand-in. Docker must therefore be running to execute the integration suite.

## Considered Options

- **In-memory H2 in tests.** Rejected: the overlap rule lives in SQL semantics, timestamp handling and locking, which is exactly where H2 and PostgreSQL diverge; a green suite would prove nothing about the rule that matters most.
- **H2 for unit and slice tests, Testcontainers for repository tests.** Rejected: two database dialects in one build, and every red run begins with "which database failed?". The fast tests it protects are not the slow ones.
- **One long-lived shared test database.** Rejected: tests order-depend on each other's rows, and a leftover booking silently changes whether the overlap test passes.

## Consequences

- `./mvnw verify` requires a Docker daemon, and CI must provide one; a machine without Docker can no longer run the full gate.
- The PostgreSQL version must be pinned in one place and used by both Compose and the tests, or the two drift and the suite stops proving what production runs.
- Container startup makes the suite slower than a plain unit run, so tests that need no database should not pay for one.
