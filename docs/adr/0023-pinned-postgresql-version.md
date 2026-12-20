# Pinned PostgreSQL version is 17, read from Compose

_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._

PostgreSQL is pinned to major version 17 through the image `postgres:17` in `compose.yaml`.
Docker Compose reads that image directly, and the Testcontainers suite reads the same image
from `compose.yaml`, so the local database and the test database cannot drift to different
versions. Changing the pinned version is a change to `compose.yaml`, and every environment
and the test suite follow it together (ADR-0003).

## Considered Options

- **Duplicating the version in Compose and in the test code.** Rejected: two declarations
  can drift silently, which is exactly the failure ADR-0003 rules out.
- **Reading the image from the untracked environment file.** Rejected: the environment file
  holds datasource credentials and is absent from a clean checkout, while the pinned version
  must be in the source tree for CI and every developer.
- **Using a floating `postgres` tag.** Rejected: it would change the database under
  Compose and the tests without a commit.

## Consequences

- `compose.yaml` is the single place where the PostgreSQL version is declared.
- The Testcontainers suite does not hardcode an image; it starts `postgres:17` by reading
  `compose.yaml`.
- Upgrading PostgreSQL is a deliberate change to `compose.yaml` accompanied by new schema
  migrations and a test run.
