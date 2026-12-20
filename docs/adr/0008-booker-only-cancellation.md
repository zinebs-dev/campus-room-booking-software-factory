# Only the booker may cancel, any time before the end

_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): Staff alone has no power over another User's Booking, and there is no Administrator._

A booking may be cancelled by the user who made it, at any moment before its scheduled end — including after it has started, so a meeting that finishes early gives the room back. Once the end time passes, the booking ends normally and nothing can change it afterwards. Staff and administrators have no power over another user's booking: no cancellation, no editing, no reassignment. The lifecycle therefore distinguishes a cancelled booking from one that ended normally.

## Considered Options

- **Cancel only before the start.** Rejected: a session that ends early leaves the room idle for the rest of its interval with no way to release it, and "plans change" does not stop applying once the clock starts.
- **Administrators can cancel anyone's booking** (to clear a no-show). Rejected: the app cannot tell a no-show from an occupant, so the power would mostly be used against people who are in the room; it also makes administrators moderators of other people's plans.
- **Delete the row on cancellation.** Rejected: a deleted row cannot be distinguished from one that ended normally, which erases exactly the difference this decision exists to keep.

## Consequences

- A cancelled booking frees its room for the remainder of its interval in practice, because no new booking can start in the past; the record still spans the original interval and is marked cancelled.
- Whether a booking has ended is decided by the clock, not by a stored transition: only cancellation changes the record, and an ended booking is simply one that was never cancelled.
- A room booked and never used stays occupied until its end, and no one inside the app can release it; the campus absorbs that cost rather than granting a moderation power.
- Cancelling and letting a booking run out must remain visibly different wherever a user's own history is shown, or the two states were distinguished only in the database.

## Where the user sees it

A user's own bookings are shown on one screen, split into upcoming and past. The cancel action exists only on the upcoming group, and the past group carries the distinction this decision created: cancelled versus ended normally. Past bookings are not hidden, because the record of a room once held is the only thing that makes a cancellation meaningful.
