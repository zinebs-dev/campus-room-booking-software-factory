# The room catalogue is fixed data, not a feature

_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md) and [ADR-0025](0025-embedded-in-memory-h2.md): there is no Administrator Role, and the in-memory database is rebuilt empty at each start, so no row-preserving re-seed rule is needed._

Rooms arrive in the database through seed data or a migration: their name, building, capacity, equipment and whether they are restricted. The app offers no screen to create, edit, remove or reclassify a room, and no role — `ADMIN` included — can do so from inside it. Adding a room or changing its restricted status is a data change shipped with a release, and the seed data is the single place where "which rooms are special" is answered.

## Room fields

A room carries `name`, `building`, `capacity`, `equipment` and `restricted`. `name`, `building`, `capacity` and `equipment` are informational: they help a person choose a room and nothing more. No filter, search or ranking is implied by them, and the booking rules consult only `restricted` — a room is bookable by role, never by size or contents.

## Considered Options

- **`ADMIN` maintains rooms through a screen.** Rejected: it is a second admin surface the brief never asks for, and it competes for attention with the two things the brief does ask for — booking and staff-only rooms.
- **Rooms hardcoded in Java.** Rejected: the database is already the source of truth for bookings, and rooms living in code would split that truth in two; a room's name would change by deploy in a different way from every other piece of data.

## Consequences

- A reclassification waits for a release; there is no way to mark a room restricted during an incident from inside the app.
- Because nothing in the app deletes a room, removing a room from the seed must not delete its row, or existing bookings lose the room they refer to.
- Every environment — local, CI, production — must be seeded with the same catalogue, or a test's room exists in one database and not another.
- Restricted status is a property of seeded data, so a test that proves "students cannot book a restricted room" depends on that seed containing one.
- Reclassifying a room does not cancel bookings already made in it: the restriction governs who may create a booking, not who may keep one, and nothing in the app deletes a booking on the holder's behalf (ADR-0008).
