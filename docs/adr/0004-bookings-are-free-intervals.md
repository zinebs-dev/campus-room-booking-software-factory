# Bookings are free intervals on a 30-minute grid

_Clarified by [ADR-0026](0026-double-booking-per-room-lock.md): the overlap rule is enforced by the Room row lock, not by a PostgreSQL constraint._

A **Booking** is one **User** claiming one **Room** on a date, from a start time to an end time the user chooses; both sit on 30-minute boundaries, and the app computes the duration from them. There are no predefined packages: any length inside the permitted minimum and maximum can be taken. Two bookings on the same room conflict exactly when their intervals intersect.

## Considered Options

- **Fixed hourly (or half-hourly) slots** the user picks one or more of. Rejected: it puts every plan on the grid whether or not it fits, and a 50-minute booking either wastes a slot or is refused.
- **Half-day or whole-day blocks.** Rejected: too coarse for a study session, and it turns routine requests into competitions for a morning.
- **Arbitrary minute precision.** Rejected: it makes the form a free time picker, multiplies edge cases in the overlap rule, and answers no need the campus has.

## Consequences

- The double-booking rule is one interval-intersection predicate, which PostgreSQL can enforce declaratively rather than trusting every code path to remember it.
- Duration becomes derived data: it must never be stored or accepted as a separate input, or it can disagree with the start and end that define it.
- Minimum duration, maximum duration and how far ahead a booking may be made are policy layered on this model, not part of it; they are decided separately.
- Booking a room for a plan that crosses midnight is not expressible, because a booking carries one date.
