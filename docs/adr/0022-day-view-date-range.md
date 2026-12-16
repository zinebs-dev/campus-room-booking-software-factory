# The day view spans today to the end of the Booking horizon

_Clarifies [ADR-0012](0012-daily-availability-view.md): which dates the day view offers._

The day view's selectable range begins on today — the campus date, on the campus clock — and
ends on the last date the **Booking horizon** still reaches. Earlier dates are not viewable;
later dates cannot be booked, so the view does not offer them either. The range is derived
from the horizon configuration, not fixed in the code, so changing the horizon moves its end
(ADR-0006).

A **Booking** that started before today and is still running is a different case from a past
date: today is in the range, and that Booking stays Occupied on today's view until its end
(ADR-0006), so the timetable never offers a room someone is sitting in.

## Considered Options

- **Every date, past included.** Rejected: a past day is a timetable nobody can act on, and
  it invites the reading that the room can still be taken.
- **A fixed window (today plus seven days, for instance).** Rejected: it is a second horizon
  that can disagree with the one the booking rule enforces, and the two would drift apart the
  first time either changed.
- **Dates beyond the horizon, refused only at submit.** Rejected: it offers a form that cannot
  succeed, which is the failure ADR-0012 already rejects for restricted rooms and silent
  interval adjustment.
- **A date picker with no range at all.** Rejected: "no range" means "no answer" — the user
  types a date outside the horizon and learns the rule from a refusal.

## Consequences

- Past occupancy is not browsable in the day view, so the timetable answers "what is free from
  now on" and nothing else; a User's own history is where the past is read (ADR-0008).
- The range moves by itself each day and whenever the horizon changes, with no screen to
  maintain, because it is computed rather than stored.
- A date outside the range must be refused by the server as well as absent from the picker, or
  the range would be advice rather than a rule.
- Because the range's start is "today" on the campus clock, the timezone check (ADR-0011,
  ADR-0017) also decides which day the timetable opens on.
