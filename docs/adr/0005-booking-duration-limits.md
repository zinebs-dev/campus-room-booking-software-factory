# Booking duration is bounded by two configured limits

A booking lasts at least 30 minutes and at most 4 hours, and any length between the two is allowed as long as both ends sit on the 30-minute grid. Both numbers are configuration, not constants in the booking logic, so the campus can change policy without a code change. The limits belong to the app, not to a room: every room shares them.

## Considered Options

- **Per-room limits** (a lab may be held for 8 hours, a seminar room for 2). Rejected for now: it adds a second policy dimension to the room catalogue before the catalogue itself exists, and the brief describes one rule for campus rooms.
- **Limits hardcoded in the booking service.** Rejected: the numbers are policy and will be argued about; burying them in code makes every policy change a deploy.

## Consequences

- Changing the maximum is a configuration change and a restart, not a migration; existing bookings are not retroactively invalidated.
- The 30-minute minimum must stay equal to the grid step, or durations become expressible that the form cannot produce.
- Because the limits are global, an exception for a particular room or department will require a new decision rather than a catalogue field.
