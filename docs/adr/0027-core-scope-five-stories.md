# Core scope is five user stories; Personal overlap is dropped

_Supersedes [ADR-0013](0013-user-cannot-overlap-bookings.md), [ADR-0015](0015-out-of-scope.md) and [ADR-0021](0021-forgotten-password-out-of-scope.md)._

The product scope is five core user stories, matching the instructor constraint of about 4 to 6:

1. **View rooms and free slots** (S1): one day, every Room, its Occupied and Available intervals, building, Capacity, Equipment and the staff-only marking. Other Users' Bookings appear only as Occupied (ADR-0007, ADR-0012, ADR-0022).
2. **Book a slot** (S2): a Room, date, start and end on the 30-minute grid, with the Duration limit, Booking horizon and Campus timezone rules (ADR-0004, ADR-0005, ADR-0006, ADR-0011, ADR-0017).
3. **Refuse a Double booking** (S3): an overlap on the same Room is refused under the per-Room lock, touching intervals are allowed (ADR-0026).
4. **Cancel my own Booking** (S4): the booker cancels before the end, the released slot becomes Available, Cancelled and Ended are shown differently (ADR-0008).
5. **One restricted-room rule** (S5): a Student is refused with the restriction named, Staff may book, the Room stays visible and marked (ADR-0024).

Rules already decided hang inside those stories rather than forming further stories: the 30-minute grid, Duration limit, Booking horizon, Campus timezone, occupancy-only visibility, the own-Bookings screen split into upcoming and past, and the restricted-room rule. The spec may record that the ticket for S2 can be split by coverage if it outgrows one session, but the story stays single.

**Personal overlap is dropped.** ADR-0013's rule that a User may not hold overlapping Bookings in different Rooms is removed: a User may now hold overlapping Bookings in different Rooms. There is one overlap rule (Double booking), one refusal message, and exactly one lock (ADR-0026). Nothing else replaces it, and no role or screen enforces it.

## Out of Scope

Everything below is deliberately not built in this version; adding one reopens this ADR or the ADR named:

- Real accounts, sign-in, passwords, self-registration, Activation links, email, Campus email domains, role administration and the Administrator Role — replaced by the User switcher (ADR-0024). No credential recovery of any kind.
- Personal overlap — a User may hold overlapping Bookings in different Rooms (this ADR).
- Email notifications of any kind: booking confirmations, refusals, reminders. No mail is part of the stack (ADR-0024).
- Recurring or series Bookings; a weekly Booking is made week by week within the Booking horizon (ADR-0004, ADR-0006).
- Searching or filtering Rooms by Capacity, building or Equipment; the fields are shown, never queried (ADR-0009, ADR-0012).
- Managing the Room catalogue in the app — no create, edit or delete screen for any Role (ADR-0009).
- Editing the User roster or Roles in the app — Users are seed data (ADR-0024).
- Per-user timezones (ADR-0011, ADR-0017).
- Buffers between Bookings; touching Bookings are allowed (ADR-0026).
- Cancelling, editing or reassigning another User's Booking, including no-shows, by any Role including Staff (ADR-0008).
- Anonymous browsing — the day view always has a Current User, defaulting to the first Student in the seed order (ADR-0024).
- Bookings that cross midnight — a Booking carries one date (ADR-0004).
- Suggesting free gaps or adjusting a requested interval automatically (ADR-0012).
- Analytics, exports and reporting on room usage.
- Persistence across restarts — the in-memory database is empty at every start (ADR-0025).
- Deployment and hosting, payments, mobile apps and polished design (instructor constraints).

## Considered Options

- **Keep Personal overlap as a second overlap rule.** Rejected: it is the one rule not in the instructor's five core stories, it would need a second refusal message and a second concurrency guard under H2, and it is not required to demonstrate "a Room has one holder".
- **Treat Personal overlap as a story of its own.** Rejected: it would push the core count past the instructor's 4 to 6 without adding a distinct user goal.
- **Keep the old identity surface as out-of-scope-only ADRs.** Rejected: the decisions that survive are restated in the new ADRs, and the superseded ADRs keep the history.

## Consequences

- Five stories and seven tickets (T1 to T7) cover the delivered product; the spec's user stories are rewritten around S1 to S5.
- A single overlap rule makes the double-booking guarantee simple to explain and to test, and there is no second lock or second refusal message.
- A User can be booked into two Rooms at the same time; the app does not detect or forbid it.
- The exclusions above are as binding as the inclusions : removing one reopens this ADR or the named ADR, not a quiet addition.
- Dependencies between omitted items noted earlier still hold where relevant: a recurring Booking still lives inside the horizon, and a notification still depends on mail being added (ADR-0024).

## What it takes over from superseded ADRs

- **ADR-0013**: a User may hold as many non-overlapping Bookings on a day as they like, in different Rooms; a Booking touching their own other Booking is ordinary use; no Role exception exists. Also carries the acknowledgment that a double-submitted form or a second open tab must not leave the same Room with two holders — now covered solely by the Double booking rule's Room lock (ADR-0026).
- **ADR-0015**: the out-of-scope items that still apply — recurring or series Bookings, searching or filtering Rooms, managing the Room catalogue, per-user timezones, buffers between Bookings, cancelling or editing another User's Booking, Bookings that cross midnight, suggesting free gaps or adjusting an interval automatically, analytics, exports and reporting. Email notifications remain out of scope, now because no mail exists at all (ADR-0024). Deleting Users, password viewing/reset and minting Administrators leave the list because none of those concepts exist; anonymous browsing is restated as the day view always having a Current User.
- **ADR-0021**: no credential recovery of any kind exists; there are no credentials in the product to recover (ADR-0024). The operator-driven recovery paragraphs that assumed passwords are dropped with it.
