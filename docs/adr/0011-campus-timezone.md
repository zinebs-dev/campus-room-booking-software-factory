# One campus timezone; instants in the database

Every booking is entered, displayed and judged in the campus's local time, configured once for the whole app. Times are stored as absolute instants (`timestamptz`) so the database never holds two indistinguishable 02:30s on a clock-change night. The 30-minute grid, the 30-day horizon and the "must start in the future" rule are all evaluated on the campus clock, and there are no per-user timezone settings.

## Considered Options

- **Wall-clock times without a zone (`timestamp`).** Rejected: on the autumn clock change a local time occurs twice, so two different bookings become the same value, and "in the future" has no defined frame of reference.
- **Per-user timezones.** Rejected: "the same date" becomes "whose date?", and every availability question multiplies by the number of zones in use.
- **Store and display UTC.** Rejected: a user who enters 14:00 and later sees 13:00 has found a bug, and the campus timetable is local by definition.

## Consequences

- The zone is a configuration value per environment; set it wrong and every booking shifts silently, so it belongs beside the bootstrap administrator in the startup checks.
- No view may print a raw stored value: display converts instants to campus time, and the grid is laid out in campus time.
- Tests must pin the zone explicitly; a suite that depends on the machine's default passes in one city and fails in another.
- The date a booking belongs to is derived in campus time, which is what makes "same room, same date" a well-formed statement.
