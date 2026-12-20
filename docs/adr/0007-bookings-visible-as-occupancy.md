# Bookings are visible as occupancy, not as their booker

_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): "signed in" means the Current User, and only Student and Staff Roles exist._

Any signed-in user can see every room and whether it is available. A booking that belongs to someone else appears only as "occupied" for its interval — no name, no role, no contact details; a user sees the full details of their own bookings, and credentials and personal information are never exposed. Resolving a specific dispute therefore happens through the people involved, not through the app.

## Considered Options

- **Show the booker's name and role to every signed-in user.** Rejected: it makes who goes where and when observable to everyone on campus, and the brief's "nobody knows who has a room" is already answered at the level of occupancy — you know whether the room is yours to take.
- **Public availability, names to signed-in users.** Rejected: two views of the same data and a privacy boundary to maintain, for the convenience of a visitor who cannot book anyway.

## Consequences

- The app deliberately cannot answer "who took my room?"; a Student who needs that asks Staff, and the answer comes from outside the app or from an administrator acting outside the booking screen.
- Availability is the only information the timetable carries for others' bookings, so any later "who is in room X" screen is a new decision with its own privacy trade-off, not a small tweak.
- Visibility does not vary by role: Staff and Administrators see other people's bookings the same way everyone else does, even though they can act on them.
