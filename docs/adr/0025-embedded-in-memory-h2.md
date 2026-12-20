# Embedded in-memory H2 for the app and the tests

_Supersedes [ADR-0002](0002-postgresql-via-docker-compose.md), [ADR-0003](0003-tests-run-on-postgresql-testcontainers.md) and [ADR-0023](0023-pinned-postgresql-version.md)._

State lives in an embedded H2 database opened in memory (`jdbc:h2:mem:booking`), configured in `application.properties`, for the running app and for the tests alike. The H2 version is the one Spring Boot's dependency management pins (currently 2.5.252); it is not written into the project, so the application and the tests always use the same version. No database server, Docker daemon, Compose service, container, datasource credential or environment file is needed to start the app or run `./mvnw verify`.

The schema (`schema.sql`) and the seed (`data.sql`) sit in the source tree and run against the empty in-memory database at every start. `schema.sql` creates the tables; `data.sql` inserts the Room catalogue (and, once the User switcher exists, the User roster) with plain `INSERT` statements. Nothing survives a restart, and nothing needs to: the database starts empty and is rebuilt by the same scripts that ship with the code, so the schema and the seed always match the code and the demo always starts from a clean timetable. Because no row survives a start, there is no upsert rule and no rule protecting existing Bookings from a change in the seed: a Room removed from the seed or reclassified as Restricted simply takes effect on the next start.

Tests use the same engine. Every test context opens its own fresh in-memory database, so plain seed `INSERT`s never collide between contexts and no test can see another's rows.

**Accepted limitation:** Bookings do not survive an application restart. Restarting the app loses every Booking. This is deliberate, not an oversight: the schema grows ticket by ticket and a persistent file would go stale on each pull, the demo must start from a clean timetable, and H2 file mode locks the database to one process.

## Considered Options

- **File-based embedded H2.** Rejected: the data directory goes stale as the schema changes ticket by ticket, the demo would not start clean, and file mode locks the database to one process.
- **Keeping PostgreSQL, Docker Compose and Testcontainers.** Rejected by the instructor constraint: the stack requires embedded H2.
- **H2 for tests, PostgreSQL for the app.** Rejected: it keeps the Docker dependency and two database dialects for a project whose persistence rules are small.
- **Datasource URL and credentials from the environment.** Rejected as unnecessary: embedded H2 needs no credentials, and the in-memory URL is a plain setting in `application.properties`.

## Consequences

- `./mvnw verify` needs no Docker daemon; CI runs it without Docker, and `compose.yaml`, the PostgreSQL driver, Testcontainers and the `DB_*` environment variables are removed.
- Data is lost on every restart. Any restart is a fresh timetable; nothing in the app may assume a Booking outlives a boot.
- `schema.sql` and `data.sql` use plain H2 2.5.252 syntax and plain `INSERT`s; `spring.jpa.hibernate.ddl-auto=validate` must pass on H2, so no PostgreSQL-only type, SQL or Hibernate column definition remains.
- Tests must pin the engine the app uses: each test context gets a unique in-memory URL (for example a per-context `jdbc:h2:mem:` name), so the seed runs independently per context and tests stay isolated.
- One database process only; two instances cannot share state. Deployment is out of scope, so this costs nothing here.
- The consequences of ADR-0009 about re-seeding never deleting a Room row, and reclassifying a Room not touching existing Bookings, no longer apply; ADR-0004's consequence that PostgreSQL enforces the overlap rule declaratively no longer applies. ADR-0009 points here, ADR-0004 points to ADR-0026.

## What it takes over from superseded ADRs

- **ADR-0002**: Spring Data JPA remains the persistence approach (entities, repositories and services keep their shape); schema and seed data live in the source tree; no database credential appears in the source tree (now there is none at all).
- **ADR-0003**: tests run against the same database engine as the app; each test run's data is isolated so no test depends on another's leftovers; the suite needs no external daemon; `./mvnw verify` gates every commit.
- **ADR-0023**: one database version, pinned in one place that both the app and the tests read (now the Spring Boot BOM), so the two cannot drift and no version is duplicated in the project.
