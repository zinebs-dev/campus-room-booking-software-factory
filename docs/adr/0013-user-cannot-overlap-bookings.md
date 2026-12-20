# A user cannot be in two rooms at once

_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._

A user may hold as many bookings on a day as they like, in different rooms, provided no two of their bookings overlap; a booking that starts exactly as another of theirs ends is allowed. A booking is refused when it overlaps an existing un-cancelled booking of the same user, in any room, and the rule applies to every role without exception. Cancelled bookings no longer count towards it.

## Considered Options

- **Allow a user to hold overlapping bookings.** Rejected: the opposite room stays held by someone who is not in it, and ADR-0008 leaves nobody able to release it — the one failure the app cannot repair.
- **One booking per user per day.** Rejected: a lecture room in the morning and a study room in the afternoon is ordinary use.
- **Check in the application only.** Rejected for the same reason as the room rule: a double-submitted form or two open tabs would both pass the check, and the database is the only place that sees both writes.

## Consequences

- Every creation path now checks two overlaps — the room's and the user's — and the two refusals need different messages: "that room is taken then" versus "you already have a booking then".
- The user-level check is a second constraint of the same shape as the room-level one, keyed on the user rather than the room, and it excludes cancelled rows for the same reason.
- One person cannot reserve two rooms for a single event; a group needing two rooms needs two people to book them, because booking is personal and booker-only.
- Cancelling one of two clashing bookings is the only in-app remedy, and it is available only to the user who holds them.
