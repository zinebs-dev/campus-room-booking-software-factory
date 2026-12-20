# Overlapping bookings are refused; touching ones are allowed

_Superseded by [ADR-0026](0026-double-booking-per-room-lock.md)._

Two bookings on the same room overlap when each starts before the other ends, and the later request is refused. A booking that starts exactly as another ends is fine, and no buffer is required between them. The rule has no exceptions for any role, and it is enforced twice: the application refuses an overlapping request, and PostgreSQL enforces the same rule with an exclusion constraint, so two requests racing for the same interval cannot both be accepted. A cancelled booking no longer occupies its room and does not block a new one.

## Considered Options

- **A buffer between bookings.** Rejected: it silently shortens every room's usable day and needs its own rules for the first and last booking of the day.
- **An `ADMIN` override.** Rejected: it makes "a room has one holder" false precisely when someone is looking, and every availability query would have to ask who is asking.
- **Application check only.** Rejected: two people submitting the same room at the same moment would both pass the check and both be stored; the database has to be the last word.
- **One booking per room per day.** Rejected: it is far coarser than the brief, which is about hours, not days.

## Consequences

- The schema needs a range type and the `btree_gist` extension so the constraint can combine room equality with interval overlap.
- The constraint must exclude cancelled rows, or a cancelled booking would keep blocking the interval it released.
- An overlap rejection must reach the user as a clear, specific message, distinguishable from "the room is restricted" and from ordinary field validation.
- Overlap is only well-defined once the storage and comparison of times is settled, so the timezone decision is a prerequisite for this rule rather than a detail.
