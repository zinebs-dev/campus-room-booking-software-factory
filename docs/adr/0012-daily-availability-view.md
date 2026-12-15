# The main screen is one day of availability across all rooms

The home screen takes a date and shows every room with its occupied and available intervals for that day, alongside the room's building, capacity and equipment. A user chooses a room there and enters a start and end time; the day's list is the answer to "what is free?", so no search form stands between the user and the timetable. Other users' bookings appear only as occupied bands, never as names. Which rooms a user may actually book follows their role, not the view: a restricted room stays visible to everyone, marked as staff only, and a booking attempt by a student is refused with a message that names the reason.

## Considered Options

- **A search form first** (enter date and interval, get free rooms). Rejected: a user who has not fixed a time has nothing to type, and the whole landscape hides behind a form that answers a narrower question.
- **A room-first timetable.** Rejected: it answers "when is this room free?", not "which rooms are free?", and the brief asks the second.
- **A separate availability page and a separate booking page.** Rejected: it makes the user carry a room and a date across a navigation and then retype them into a form.
- **Silently booking the nearest free interval when the request collides.** Rejected: the user would leave believing they hold 14:00–16:00 while the app stored 14:00–15:00 — a wrong answer delivered confidently.
- **One-click free-gap alternatives beside the form.** Deferred rather than rejected: it can be built on the same availability data later, and refusing with the conflict named is the smaller first step.

## Booking form

A colliding request is refused with the conflict named — which interval occupies the room — and the user's date and times stay in the inputs, with the room's occupied bands shown beside the form. The app never adjusts a requested interval on the user's behalf; the user's next attempt is a new, explicit request.

## Consequences

- The view must render, per room, the day's occupied bands from other people's bookings while withholding everything else about them; that constraint lives in the read model, not in the template's discretion.
- Showing building, capacity and equipment turns the day view into the place a room is chosen, so those fields are part of the screen even though no rule uses them.
- Because the day is the unit, a booking that crosses midnight cannot be shown, which matches the model in ADR-0004.
- Every room's restriction is visible in this list — a restricted room is shown, marked staff only, and never hidden — or the view would invite a booking the server then silently refuses.
