# What this version deliberately does not do

_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._

The app is scoped to seeing availability, booking a room and cancelling your own booking, with three roles and a staff-only room rule. Everything below was considered during design and left out on purpose, not forgotten. Each is a candidate for a later iteration, and adding one reopens the ADR named in brackets.

- **Email notifications** (booking confirmations, reminders). Mail exists only to deliver activation links. [0001]
- **Recurring or series bookings** — a weekly lab slot is booked week by week, within the 30-day horizon. [0004, 0006]
- **Searching or filtering rooms** by capacity, building or equipment; the fields are shown, never queried. [0009, 0012]
- **Managing the room catalogue in the app** — no create, edit or delete screens, for any role. [0009]
- **Deleting users, or resetting and viewing passwords** — revocation is demotion to `STUDENT`. [0001, 0014]
- **Minting additional administrators** — one administrator, the bootstrap account. [0001, 0014]
- **Per-user timezones** — one campus timezone for everyone. [0011]
- **Buffers between bookings** — touching bookings are allowed. [0010]
- **Administrators cancelling or editing other people's bookings**, including no-shows. [0008]
- **Anonymous browsing** — the day view requires signing in. [0007]
- **Bookings that cross midnight** — a booking carries one date. [0004]
- **Suggesting free gaps** or adjusting a requested interval automatically. [0012]
- **Analytics, exports or reporting on room usage.**

## Consequences

- Some of these are prerequisites for others: notifications would be needed before anyone could be told their booking was refused, and recurring bookings would need their own conflict rule.
- The explicit no-s are as load-bearing as the yes-s: removing one of these lines should require reopening its ADR, not a quiet addition.
