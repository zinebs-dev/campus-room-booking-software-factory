# PostgreSQL in Docker, configured from the environment

_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._

Persistent state lives in PostgreSQL, run as a service by Docker Compose with a named volume so the data outlives container restarts and recreation. Spring Boot reaches it through datasource settings supplied by the environment — host, database, user and password — so no credential appears in the source tree. Spring Data JPA remains the persistence approach: entities, repositories and services keep their shape, and only the database underneath changes. The bootstrap administrator rule is untouched by this move — it is created only when no `ADMIN` account exists, which now means "in this database", not "in this process".

## Considered Options

- **In-memory H2.** Rejected: it is scaffolding, not storage — accounts, roles, activation links and bookings vanish on restart, which contradicts the point of the app and makes "who has this room" unanswerable across a boot.
- **File-based H2.** Rejected as the destination: zero install, but a single-file developer database is not something two app instances or a campus deployment can share, and moving off it later is the same work postponed with data to migrate.
- **PostgreSQL with the connection string in `application.properties`.** Rejected: that commits a password to git and forces a rebuild to change a host. The database is configuration, so it belongs in the environment.

## Consequences

- Running the app now needs a database: `docker compose up` becomes part of the developer loop, and a machine without Docker cannot start it.
- Database credentials live in an environment file that must stay untracked, and the same values have to be reachable by both the Compose service and the application.
- The test suite cannot silently depend on a developer's daemon; how tests obtain a database is still an open decision.
- Two application instances booting against an empty database at the same time could both believe no administrator exists; the create-if-absent rule needs to be safe under that race.
