# The campus timezone is Africa/Casablanca

_Clarifies [ADR-0011](0011-campus-timezone.md): the value of the one configured zone._

The campus timezone is `Africa/Casablanca`, supplied as configuration like the rest of the
environment's settings. One zone applies to the whole app: the 30-minute grid, the Booking
horizon and "the start must be in the future" are evaluated on this clock, and times are
entered and displayed on it. Nothing changes in how instants are stored — `timestamptz`, as
ADR-0011 decided.

## Considered Options

- **A zone compiled into the code.** Rejected for the same reason ADR-0011 gives for the
  grid and the horizon: policy and locale come from the environment, and a fixed zone would
  also make the startup check in ADR-0011 impossible to exercise.
- **UTC as the campus clock.** Rejected: the campus reads a local timetable, and ADR-0011
  already rejected displaying UTC.
- **A zone per User.** Already rejected by ADR-0011 and not reopened here.

## Consequences

- A deployment whose configuration names a different zone is not the campus deployment, and
  every Booking it stores shifts silently — which is why the zone is checked at startup
  alongside the bootstrap administrator (ADR-0011).
- Tests pin `Africa/Casablanca` explicitly rather than inheriting the machine's default
  (ADR-0011); the value is now known, so the suite no longer needs to leave it open.
- The value belongs to each environment's configuration, so every environment — local, CI,
  production — must carry `Africa/Casablanca`, or two deployments disagree about what "today"
  and "in the future" mean.
