# Product specification: campus room booking

Derived from `docs/brief.md`, `GLOSSARY.md`, `docs/instructor-constraints.md` and the
ADRs that still apply: ADR-0004 to ADR-0009, ADR-0011, ADR-0012, ADR-0017, ADR-0018,
ADR-0022 and ADR-0024 to ADR-0027. `docs/instructor-constraints.md` overrides this
document and the ADRs; the ADRs are authoritative wherever this document and they
disagree. Vocabulary is the glossary's, exactly, including the terms it says to avoid.

## Problem Statement

Rooms on campus are double-booked because there is no shared answer to "what is
Available and whether it is mine to take". A Student or Staff who wants a Room has to
ask around, arrives to find it Occupied, and has no way to give a Room back when plans
change. Some Rooms are Restricted rooms meant for Staff only, and nothing enforces that:
whoever asks loudest claims the Room.

## Solution

A small web app around one day view and a fixed Room catalogue. Every page carries the
User switcher; the Current User is chosen there, defaulting to the first Student in the
seed order, and every action is attributed to that User. Picking a User is a client
choice, not a credential: the app treats it as the whole of identity and does not
describe it as secure.

The home screen is a day view for a date from today through the end of the Booking
horizon. It shows every Room with its Occupied and Available intervals, building,
Capacity, Equipment and the staff-only marking for a Restricted room. Another User's
Booking appears only as Occupied, with no name, Role or contact details. From the day
view a User chooses a Room and enters a start and an end on the 30-minute grid. A
Booking is refused for field validation, for a Restricted room when the Current User is
a Student, or for a Double booking; checks run in that order, every refusal is distinct,
and the requested date and times stay in the form. A User sees their own Bookings on one
screen, split into upcoming and past, and may cancel a Booking of theirs at any moment
before its end. Cancellation stops the Booking occupying its Room and marks the Booking
Cancelled; a Booking left to run is an Ended booking and is final. There are two Roles,
Student and Staff: Students may create Bookings in any Room that is not a Restricted
room, and Staff may create Bookings in any Room, including a Restricted room.

## User Stories

Five stories (S1 to S5). The numbered lines are the rules inside each story, not separate stories.

- S1 — View Rooms and Available intervals: one day of every Room, with its Occupied and
  Available intervals, building, Capacity, Equipment and the staff-only marking.
- S2 — Create a Booking: one Room, one date, and a start and an end on the 30-minute
  grid, within the Duration limit and Booking horizon.
- S3 — Refuse a Double booking: an overlapping Booking on the same Room is refused under
  the per-Room lock; touching intervals are accepted.
- S4 — Cancel my own Booking: the User who made a Booking cancels it before its end;
  Cancelled and Ended bookings are shown differently on My Bookings.
- S5 — One Restricted room rule: a Student is refused with the restriction named, Staff
  may book, the Room stays visible and marked staff only.

### S1 — View Rooms and Available intervals

1. As a User, I want the home screen to be a day view of every Room, so that I can see
   what is Available without asking around.
2. As a User, I want to choose a date from today through the end of the Booking horizon,
   so that I only look at days on which I can act.
3. As a User, I want every Room in the Room catalogue listed with its Occupied and
   Available intervals, so that I can choose a Room around my plans.
4. As a User, I want to see each Room's building, Capacity and Equipment, so that I can
   choose a Room that fits the people and the work.
5. As a User, I want a Restricted room to stay visible and marked staff only, so that I
   know the Room exists and why I may not book it.
6. As a User, I want another User's Booking to appear only as Occupied, so that I learn
   whether the Room is Available without learning who holds it.
7. As a User, I want a Booking that started earlier and is still running to stay Occupied
   until its end, so that I never arrive at a Room someone is using.
8. As a User, I want the day view to have a Current User from the first page load, so
   that I can act without first choosing one.
9. As a User, I want to choose a Room on the day view and enter a start and an end
   there, so that no search form stands between me and the timetable.
10. As a User, I want a date outside the day view's range to be absent from the picker
    and refused by the server, so that the range is a rule rather than advice.
11. As a User, I want the day view to start on today in the Campus timezone, so that
    "today" means the same day for every User.

### S2 — Create a Booking

12. As a User, I want to create a Booking for one Room, one date, a start and an end, so
    that I claim exactly the interval I need.
13. As a User, I want both ends on 30-minute boundaries, so that the timetable stays
    readable and comparable.
14. As a User, I want the duration calculated from my start and end rather than entered,
    so that what I hold cannot disagree with itself.
15. As a User, I want a Booking to carry one date and stay inside it, so that a Booking
    always belongs to a day I can see.
16. As a User, I want a Booking outside the Duration limit refused, so that one Room is
    not held for less than 30 minutes or more than 4 hours.
17. As a User, I want the start to be strictly in the future, so that I never claim an
    interval that has already begun.
18. As a User, I want the start to be within the Booking horizon, so that Rooms are not
    claimed beyond what the campus can plan.
19. As a User, I want every time entered, displayed and judged in the Campus timezone, so
    that the timetable means the same thing to every User.
20. As a User, I want a successful Booking to confirm what I now hold, so that I know the
    Room is mine.
21. As a User, I want the app to refuse my requested interval rather than adjust it, so
    that I never leave believing I hold an interval I do not.
22. As a User, I want to choose every interval myself, so that the app never books a
    nearest Available interval or a suggested gap on my behalf.
23. As a User, I want field validation, the Restricted room rule and the Double booking
    rule checked in that order, so that a refusal names the first thing I must fix and
    never reveals occupancy.

### S3 — Refuse a Double booking

24. As a User, I want a Booking whose interval overlaps another Booking on the same Room
    refused, so that one User holds the Room.
25. As a User, I want a Booking that starts exactly as another ends accepted, so that
    back-to-back use needs no buffer.
26. As a User, I want the Double booking rule to apply to every Role, so that no User can
    hold the same Room twice.
27. As a User, I want a Cancelled booking to stop blocking its interval, so that a
    released Room becomes Available again.
28. As a User, I want the Double booking refusal to name the interval that occupies the
    Room, so that I know which interval to avoid.
29. As a User, I want the requested date and times to stay in the form with that Room's
    Occupied intervals beside it after a refusal, so that I can retry without retyping.
30. As a User, I want the Double booking refusal to be distinct from field validation and
    from the Restricted room refusal, so that I know which rule stopped me.
31. As a User, I want two simultaneous requests for the same Room to leave exactly one
    User holding it, so that a double-submitted form or a second tab cannot create a
    Double booking.

### S4 — Cancel my own Booking

32. As the User who made a Booking, I want to cancel it at any moment before its
    scheduled end, so that the Room is released when plans change.
33. As the User who made a Booking, I want to cancel after it has started, so that a
    meeting that finishes early gives the Room back.
34. As the User who made a Booking, I want nobody else, including a User with the Staff
    Role, to cancel, edit or reassign my Booking, so that my claim stays mine.
35. As the User who made a Booking, I want a Cancelled booking to stop occupying its
    Room, so that another User can book the released interval.
36. As the User who made a Booking, I want a Cancelled booking to be final and not
    cancellable again, so that the record stays truthful.
37. As a User, I want a Booking left to run to become an Ended booking at its end, so
    that the record shows the Room was held.
38. As a User, I want a Booking whose end has passed to be final, so that nobody can
    change the record after the fact.
39. As a User, I want my own Bookings to show their full details on the My Bookings
    screen, so that I can recognise what I hold.
40. As a User, I want my own Bookings on one screen split into upcoming and past, so that
    I can see what I still hold and what I once held.
41. As a User, I want the cancel action only on the upcoming group, so that I cannot try
    to cancel an Ended booking.
42. As a User, I want the past group to show a Cancelled booking differently from an
    Ended booking, so that the two outcomes are distinguishable.
43. As a User, I want past Bookings to remain visible, so that the record of a Room once
    held is not erased.

### S5 — One Restricted room rule

44. As a Student, I want a Booking attempt in a Restricted room refused with the
    restriction named, so that I know why and what to do instead.
45. As a Student, I want the Restricted room refusal to be distinct from field validation
    and from the Double booking refusal, so that I can tell the rules apart.
46. As a Student, I want my requested date and times to stay in the form after a
    Restricted room refusal, so that I can retry in another Room without retyping.
47. As a User with the Staff Role, I want to create a Booking in any Room including a
    Restricted room without ceremony, so that my Role is enough.
48. As a User, I want a Restricted room to stay visible and marked staff only, so that
    the Room catalogue is never silently smaller.
49. As a User, I want only the restricted flag and the Current User's Role to decide who
    may create a Booking, so that Capacity and Equipment never gate a Room.
50. As a Student, I want the Restricted room rule checked before the Double booking rule,
    so that a refusal never reveals who or what occupies the Room.

## Implementation Decisions

### Identity and the User switcher

- The app knows who is booking through the User switcher: a control on every page that
  lists the seeded Users and stores the choice in the HTTP session as the Current User. A
  User has a name and exactly one Role, either Student or Staff (ADR-0024).
- The roster is seed data: three Students and one User with the Staff Role in a fixed
  seed order, identical in every environment and every test. Until somebody picks a User,
  the Current User is the first Student in the seed order (ADR-0024).
- No screen creates, edits, deletes or changes the Role of a User; User rows are never
  deleted, and a Role change never rewrites existing Bookings (ADR-0024).
- Picking a User affects that session only; another session is unaffected. The pick is a
  client choice, not a credential: nothing proves that the User named is the User at the
  keyboard, and the app treats the choice as the whole of identity and does not describe
  it as secure (ADR-0024).
- Every authorisation decision is a Role check on the Current User, never a check against
  a particular User. Booking code receives the Current User from the identity boundary
  (ADR-0024).
- No credential exists in the product: no password, no email address, no registration, no
  mail and no Role administration (ADR-0024).

### Rooms

- The Room catalogue is fixed seed data: the eight Rooms recorded in ADR-0018, three of
  them Restricted rooms, identical in every environment (ADR-0009, ADR-0018, ADR-0025).
- A Room carries name, building, Capacity, Equipment and the restricted flag. Equipment
  is one plain comma-separated text value, printed as it is stored; nothing parses,
  counts, validates or queries it. Name, building, Capacity and Equipment are
  informational; only the restricted flag is consulted by a booking rule (ADR-0009,
  ADR-0018).
- No screen, for any Role, creates, edits, removes or reclassifies a Room; adding,
  renaming, reclassifying or removing a Room is a seed or migration change shipped with a
  release (ADR-0009).
- No filter, search or ranking exists by Capacity, building or Equipment (ADR-0009,
  ADR-0012).

### Bookings and time

- A Booking is one User's claim on one Room for one date, from a start to an end on the
  30-minute grid. Duration is derived from start and end and is never stored or accepted
  as input. A Booking carries one date and cannot cross midnight (ADR-0004).
- Validation on creation, in the Campus timezone: both ends on the 30-minute grid;
  duration within the configured Duration limit, at least 30 minutes and at most 4 hours,
  shared by every Room; start strictly in the future; start within the configured Booking
  horizon of 30 days. The horizon is checked at creation only, so a Booking never becomes
  invalid by ageing, and an in-progress Booking is never treated as Available (ADR-0005,
  ADR-0006, ADR-0011, ADR-0017).
- Bookings store absolute instants so two identical wall-clock times on a clock-change
  night stay distinguishable; the Booking's date is derived in the Campus timezone
  (ADR-0011).
- The Campus timezone is `Africa/Casablanca`, supplied as configuration, one for every
  User. The grid, the Duration limit, the Booking horizon, "the start must be strictly in
  the future" and the day-view range are evaluated on that clock. No view prints a raw
  stored instant; display converts to Campus time and the grid is laid out in Campus
  time. Because a wrong zone shifts every Booking silently, the Campus timezone is
  checked at startup (ADR-0011, ADR-0017, ADR-0022).
- Cancellation writes a marker on the existing Booking row; the row keeps its original
  interval and is not removed. Whether a Booking has ended is decided by the clock, not
  by a stored transition: an Ended booking is an un-cancelled Booking whose end has
  passed (ADR-0008).

### Double booking enforcement

- A Double booking is two Bookings on the same Room whose intervals overlap: each starts
  before the other ends. The later request is refused. A Booking that starts exactly as
  another ends is accepted, with no buffer, and the rule has no exception for any Role. A
  Cancelled booking no longer occupies its Room and does not block a new Booking
  (ADR-0026).
- The rule is enforced once, in the application, inside a per-Room serialized
  transaction. Creating a Booking runs one transaction that first takes a write lock on
  the Room's row, then queries the Room's un-cancelled Bookings for an overlapping
  interval, then inserts. Two requests racing for the same Room serialize on that row:
  the second waits for the first to commit, then sees its Booking and is refused. The
  overlap query and the lock live in the same transaction (ADR-0026).
- All creations for one Room serialize on the Room row; Rooms do not contend with each
  other. Every creation path must go through the locked service; a raw insert into the
  booking table that bypasses the service can still store a Double booking (ADR-0026).
- The overlap query excludes Cancelled bookings, or a released interval would keep
  blocking new Bookings (ADR-0026).
- There is one overlap rule and one lock (ADR-0026, ADR-0027).
- The guarantee assumes READ_COMMITTED isolation and is proven on the H2 version the
  project uses (ADR-0026).

### Day view, reads and messages

- The day view is a read model: for each Room, the day's Occupied intervals derived from
  all un-cancelled Bookings, the Current User's own included, with nothing identifying the holder,
  plus building, Capacity and Equipment, and a staff-only marking for each Restricted
  room. Withholding everything else about those Bookings is a property of the read model,
  not of the template's discretion (ADR-0007, ADR-0012, ADR-0024).
- The day view's dates run from today on the Campus timezone to the last date the Booking
  horizon reaches. Past dates are not viewable, the range is derived from the Booking
  horizon configuration rather than fixed, and a date outside it is refused by the server
  as well as absent from the picker (ADR-0022).
- A Booking that started earlier and is still running stays Occupied on today's view
  until its end (ADR-0006, ADR-0022).
- The Booking form is on the day view. On a Double booking refusal the response names the
  occupying interval and re-renders the form with the requested date and times intact and
  that Room's Occupied intervals beside it. The app never adjusts a requested interval,
  never books the nearest Available interval and never suggests Available gaps; every
  retry is a new, explicit request by the User (ADR-0012, ADR-0026).
- Refusals are distinct and specific: field validation; a Restricted room refusal that
  names the restriction; and a Double booking refusal that names the occupying interval
  (ADR-0024, ADR-0026).
- Configuration values, all outside the booking logic: the Campus timezone
  (`Africa/Casablanca`), the Duration limit minimum (30 minutes) and maximum (4 hours),
  and the Booking horizon (30 days). The Room catalogue and User roster are fixed seed
  data, not configuration (ADR-0005, ADR-0006, ADR-0011, ADR-0017, ADR-0024).

### Persistence

- State lives in an embedded in-memory H2 database for the running app and for the tests
  alike. The schema and the seed sit in the source tree and run against the empty
  database at every start: the schema creates the tables and the seed inserts the Room
  catalogue and the User roster (ADR-0025).
- The H2 version is the one Spring Boot's dependency management pins, so the app and the
  tests always use the same version and no version is written into the project
  (ADR-0025).
- Nothing survives a restart. Bookings do not survive an application restart; any
  restart is a fresh timetable, and nothing in the app assumes a Booking outlives a boot
  (ADR-0025).
- Each test context opens its own fresh in-memory database, so the seed never collides
  between contexts and no test sees another's rows (ADR-0025).
- The app and the tests need no external database process; `./mvnw verify` needs no
  database daemon (ADR-0025).

## Testing Decisions

- Good tests assert observable behaviour: an HTTP request and the page or refusal it
  produces, and the availability a later request sees; not internal method calls, SQL
  fragments or template structure (ADR-0026).
- Tests run against the same embedded in-memory H2 engine as the app. Each test context
  opens its own fresh in-memory database, so the seed runs independently per context and
  tests stay isolated; the Campus timezone is pinned to `Africa/Casablanca` (ADR-0025).
- Seam 1 — the whole application over HTTP with MockMvc, against the seeded Room
  catalogue and User roster. It covers what a User can and cannot do end to end: the
  Restricted room refusal, Occupied-only visibility, the Double booking refusal naming
  the occupying interval, field validation, the day-view range and cancellation
  (ADR-0022, ADR-0024, ADR-0026).
- Seam 2 — plain unit tests of the booking rules with no database: the 30-minute grid,
  the Duration limit, the Booking horizon, "the start must be strictly in the future" and
  the overlap predicate (touching intervals allowed, Cancelled bookings ignored), all
  evaluated on the Campus clock. It also tests that only the restricted flag and the
  Current User's Role decide access (ADR-0005, ADR-0006, ADR-0018, ADR-0026).
- Seam 3 — a deterministic concurrency test for the Double booking rule: red against a
  check-only implementation and green with the Room row lock, verified on the H2 version
  the project uses. If the concurrency test cannot be made deterministic and reliable, it
  is reported rather than kept flaky (ADR-0026).
- There is no database-constraint seam: H2 has no exclusion constraint and no range type
  (ADR-0026).
- Tests pin `Africa/Casablanca` explicitly rather than inheriting the machine default,
  and tests that lean on the Booking horizon or Duration limit read the configured values
  rather than hardcoding them (ADR-0006, ADR-0011, ADR-0017).
- Tests that depend on the Room catalogue or User roster use the same seed every
  environment uses: eight Rooms, three of them Restricted rooms; three Students and one
  User with the Staff Role in a fixed seed order (ADR-0018, ADR-0024).
- Tests are written before the code, and `./mvnw verify` gates every commit (AGENTS.md,
  ADR-0025).

## Out of Scope

Everything not in S1 to S5 is deliberately not built in this version. Adding any item
below reopens the ADR named or ADR-0027:

- A User holding overlapping Bookings in different Rooms — the app does not detect or
  forbid it (ADR-0027).
- Notifications of any kind: Booking confirmations, refusals, reminders; no mail is part
  of the app (ADR-0024, ADR-0027).
- Recurring or series Bookings; a weekly Booking is made week by week within the Booking
  horizon (ADR-0004, ADR-0006).
- Searching or filtering Rooms by Capacity, building or Equipment; those fields are
  shown, never queried (ADR-0009, ADR-0012).
- Managing the Room catalogue in the app — no create, edit or delete screen for any Role
  (ADR-0009).
- Editing the User roster or Roles in the app — Users are seed data (ADR-0024).
- Per-User timezones (ADR-0011, ADR-0017).
- Buffers between Bookings; touching Bookings are allowed (ADR-0026).
- Cancelling, editing or reassigning another User's Booking, including no-shows, by any
  Role including Staff (ADR-0008, ADR-0024).
- Any view without a Current User — the day view always has a Current User, defaulting to
  the first Student in the seed order (ADR-0024, ADR-0027).
- Bookings that cross midnight — a Booking carries one date (ADR-0004).
- Browsing past dates in the day view; a User's own history is where the past is read
  (ADR-0008, ADR-0022).
- Suggesting Available gaps or adjusting a requested interval automatically (ADR-0012).
- Analytics, exports and reporting on Room usage (ADR-0027).
- Persistence across restarts — the in-memory database is empty at every start
  (ADR-0025).
- Any identity mechanism beyond the User switcher: no password, no credential, no
  registration, no email address, no Role administration and no Administrator Role. The
  User switcher is a client choice, not a credential, and the app must not describe it as
  secure (ADR-0024, ADR-0027).
- Deployment and hosting, payments, mobile apps and polished design (instructor
  constraints).

## Further Notes

- Issue #1 is the spec of record and stays the spec; this file is its working copy. No
  new issue is created for this rewrite.
- ADR-0027 fixes five stories and notes that the ticket for S2 may be split by coverage
  if it outgrows one ticket, while the story stays single.
- The lifecycle outcomes are a Cancelled booking and an Ended booking; use those terms
  exactly. The rule's name is Double booking; use that term exactly in code, messages and
  tests.
- Layout and styling stay deliberately minimal: polished design is out of scope (instructor constraints).
