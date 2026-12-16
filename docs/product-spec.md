# Product specification: campus room booking

Derived from `docs/brief.md`, `GLOSSARY.md` and ADR-0001 to ADR-0015. The ADRs are
authoritative wherever this document and they disagree. Vocabulary is the glossary's,
exactly, including the terms it says to avoid.

## Problem Statement

Rooms on campus are double-booked because there is no shared answer to "what is free and
whether it is mine to take". A student or staff member who wants a room has to ask around,
arrives to find it taken, and has no way to give a room back when plans change. Some rooms
are meant for staff only, and today nothing enforces that: whoever asks loudest takes the
room.

## Solution

A signed-in web app around one shared timetable. The home screen shows one day, every
Room, and each Room's Occupied and Available intervals, so "what is free?" is answered
before the user types anything. From that view a user picks a Room and enters a start and
end on the 30-minute grid; the app refuses a Double booking or a Personal overlap with the
conflict named, and otherwise records the Booking. A user sees their own Bookings on one
screen, split into upcoming and past, and may cancel any Booking of theirs before its end.
Everyone else's Bookings appear only as Occupied. Three Roles separate what a user may
book: Students may not take a Restricted room, Staff and Administrators may. An
Administrator creates Users and assigns Roles, but never sees a password and never
touches another person's Booking.

## User Stories

### Registration and Activation

1. As a visitor with an address on `etu.uae.ac.ma`, I want to self-register with nothing
   but my email address, so that I can become a User without waiting for an Administrator.
2. As a visitor whose address is not exactly on `etu.uae.ac.ma`, I want registration to
   refuse me — never a suffix match — so that only campus people can register.
3. As a newly created User, I want an Activation link mailed to my address, so that I prove
   the address is mine and set my own password.
4. As a newly created User, I want the Activation link to work once and to expire, so that a
   forwarded email is not standing access to my User record.
5. As a newly created User, I want the link to live 24 hours unless the app is configured
   otherwise, so that I have a realistic window to act.
6. As a newly created User, I want the app to tell me the link is dead once it has been used
   or has expired, and to let me register again with the same address for a fresh link that
   replaces the old one, so that I can still join without an Administrator.
7. As a person who has not activated, I want to be unable to sign in or book, so that
   nobody can act under my address before I have proven it.
8. As a User, I want to sign in with my email address and password, so that the app knows
   who is booking.
9. As a User, I want to change my own password, so that I control my credential alone.
10. As a User, I want my password stored only as a hash, so that a database leak does not
    hand out credentials.

### Bootstrap administrator

11. As an operator, I want the Bootstrap administrator's email and password supplied by
    environment configuration, so that no credential is committed to the source tree.
12. As an operator, I want the Bootstrap administrator created only when the database holds
    no Administrator, so that ordinary startups do not disturb it.
13. As the Bootstrap administrator, I want later startups to leave my User record untouched — no
    re-creation and no reset — so that the password I set survives a restart.
14. As the Bootstrap administrator, I want to change my own password after the first sign-in,
    so that the seeded value does not live forever.
15. As an operator, I want startup refused when no Administrator exists and the environment
    variables for the Bootstrap administrator are missing, so that a deployment cannot quietly
    run with nobody able to administer it.

### Roles and administration

16. As an Administrator, I want to create a User on `uae.ac.ma` or `etu.uae.ac.ma` from an
    email address plus a Role, so that Staff Users can exist.
17. As an Administrator, I want the person I create to activate through an Activation link,
    so that I never choose or learn their password.
18. As an Administrator, I want to see a list of every User with their email address, Role
    and activation status, so that I can tell who exists before acting.
19. As an Administrator, I want to search that list by email address, so that a typo does
    not create a second User for the same person.
20. As an Administrator, I want to change a User's Role between Student and Staff, so that a
    person's access follows their job.
21. As an Administrator, I want a promotion to keep the existing User, their password and
    their Booking history, so that nothing is lost when someone becomes Staff.
22. As an Administrator, I want a promotion to send no email, so that a person with a
    working password is not given a second way in.
23. As an Administrator, I want to resend the Activation email to a User I created that
    was never activated, so that an expired link is not a dead end.
24. As an Administrator, I want resending to be repeatable without two live links existing,
    so that only the newest link can be used.
25. As an Administrator, I want to demote a Staff member to Student instead of deleting
    them, so that revocation keeps the record and their Bookings still refer to a real
    person.
26. As an Administrator, I want to see activation status in the list, so that "did they get
    in yet?" is a fact rather than a guess.
27. As an Administrator, I want my own powers to be a Role, so that "may appoint Staff" and
    "may book a Restricted room" are never granted by the same switch.
28. As a User, I want no registration path to grant Administrator, so that privilege cannot
    be taken from outside.

### Room catalogue and Restricted rooms

29. As a User, I want the app to offer a fixed Room catalogue, so that every deployment
    offers the same Rooms.
30. As an operator, I want Rooms to arrive as seed data or a migration, so that a Room's
    name, building, Capacity, Equipment and Restricted status ship with a release.
31. As an operator, I want no screen — for any Role, Administrator included — to create,
    edit, remove or reclassify a Room, so that the catalogue stays single-sourced.
32. As a Student, I want to book any Room that is not a Restricted room, so that ordinary
    rooms are open to me.
33. As a Staff member, I want to book any Room, including a Restricted room, so that
    staff-only space is available to me.
34. As an Administrator, I want to book everything a Staff member can, so that administering
    the app does not cost me the ability to use it.
35. As a Student, I want a clear refusal that names the restriction when I attempt a
    Restricted room, so that I understand it is not a mistake I can fix in the form.
36. As a User, I want each Room's building, Capacity and Equipment shown in the day view, so
    that I can choose a Room that suits the session.
37. As a User, I want Capacity and Equipment to be informational only, so that the size or
    contents of a Room never decide who may book it.
38. As a User, I want a Restricted room to stay visible in the day view marked staff only,
    so that the timetable never hides a Room and then refuses me for asking.

### Booking rules

39. As a User, I want to enter a date, a start time and an end time, so that I claim exactly
    the interval I need.
40. As a User, I want both ends to fall on 30-minute boundaries, so that the grid is the same
    for everyone and overlaps stay decidable.
41. As a User, I want the duration calculated from my start and end rather than entered, so
    that the length can never disagree with the interval.
42. As a User, I want any length from 30 minutes to 4 hours, so that a 50-minute session is
    neither padded nor refused.
43. As a User, I want a Booking outside the Duration limit refused, so that the rule is
    enforced rather than advised.
44. As an operator, I want the shortest and longest permitted Booking to be configuration,
    so that policy changes without a code change.
45. As an operator, I want one Duration limit for every Room, so that no Room needs its own
    exception before the catalogue is even maintained.
46. As a User, I want to book only a start still in the future, so that I am claiming a Room
    I can actually walk into.
47. As a User, I want a start no more than 30 days away, so that "what is free" keeps
    meaning something.
48. As an operator, I want the Booking horizon to be configuration, so that the campus can
    change it without a deploy.
49. As a User, I want a Booking that has already started to keep occupying its Room until its
    end, so that an in-progress Booking is never treated as free.
50. As a User, I want to enter, see and have judged every time in the Campus timezone, so that
    the time I typed is the time I get.
51. As a User, I want no per-user timezone setting, so that "the same date" means one thing
    for the whole campus.
52. As a User, I want a Booking to carry one date and to stay inside it, so that I never
    believe I hold a Room across midnight.

### The two conflict rules

53. As a User, I want a Double booking refused, so that a Room has one holder.
54. As a User, I want a Booking that starts exactly when another ends to be accepted, so that
    back-to-back sessions need no gap.
55. As a User, I want no buffer required between Bookings, so that a Room's day is not
    silently shortened.
56. As a User, I want a Personal overlap refused in any Room, so that I am never booked into
    two places at once.
57. As a User, I want my own touching Bookings allowed, so that moving from one Room to the
    next is ordinary use.
58. As a User, I want to hold as many non-overlapping Bookings on a day as I like, so that a
    morning lecture and an afternoon study session both fit.
59. As a User, I want the two refusals to say different things — that the Room is taken then,
    versus that I already have a Booking then — so that I know which one to change.
60. As a User, I want the room rule enforced by the database as well as the app, so that two
    requests racing for the same interval cannot both be stored.
61. As a User, I want the personal rule enforced the same way, so that a double-submitted
    form or a second open tab cannot leave me in two rooms.
62. As a User, I want neither rule to admit an exception for any Role, so that availability
    never depends on who is asking.

### Cancellation and the two lifecycle outcomes

63. As the User who made the Booking, I want to cancel my Booking at any moment before its scheduled end,
    including after it has started, so that a meeting that finishes early gives the Room
    back.
64. As the User who made the Booking, I want a Cancelled booking to stop occupying its Room, so that the
    released interval can be taken by someone else.
65. As the User who made the Booking, I want a cancelled Booking to be impossible to cancel again, so that the
    record stays honest.
66. As the User who made the Booking, I want my Booking to end normally once its end time passes, so that a
    session I used stays as the record that the Room was held.
67. As the User who made the Booking, I want an Ended booking to be final, so that nothing changes it afterwards.
68. As a User, I want my own Bookings on one screen split into upcoming and past, so that I
    can act on what is still ahead and read what I held before.
69. As a User, I want the cancel action only on the upcoming group, so that I am not offered
    an action that cannot succeed.
70. As a User, I want the past group to show cancelled and ended-normally Bookings
    differently, so that the distinction survives outside the database.
71. As a User, I want my past Bookings not hidden, so that the record of a Room once held
    remains.
72. As a Staff member or Administrator, I want no power to cancel, edit or reassign another
    User's Booking, so that my Role never makes me a moderator of other people's plans.
73. As a User, I want a demoted Staff member to keep the Bookings they already hold,
    including in Restricted rooms, so that ownership is fixed at creation and not rewritten
    by a Role change.

### Visibility as occupancy

74. As a signed-in User, I want to see every Room and whether it is Available, so that I can
    find somewhere to work.
75. As a signed-in User, I want another person's Booking to appear only as Occupied for its
    interval — no name, no Role, no contact details — so that I learn what I need without
    learning who goes where.
76. As a User, I want the full details of my own Bookings, so that I can confirm what I hold.
77. As a User, I want Staff and Administrators to see other people's Bookings the same way I
    do, so that visibility does not depend on Role.
78. As a User, I want availability to be the only thing the timetable carries about someone
    else's Booking, so that the restriction lives in what the screen is given, not in what it
    chooses to print.
79. As a User, I want the day view to require signing in, so that the timetable is not public.

### Daily availability and collisions

80. As a User, I want the home screen to take a date from today through the end of the
    Booking horizon — past dates not viewable — and show every Room with its Occupied and
    Available intervals for that day, so that the timetable answers "what is free?" directly.
81. As a User, I want to choose a Room in that view and enter a start and end there, so that
    no search form stands between me and the timetable.
82. As a User, I want a colliding request refused with the conflict named — which interval
    occupies the Room — so that I know what to move.
83. As a User, I want my date and times to stay in the inputs after a refusal, so that I retry
    by changing one thing.
84. As a User, I want the Room's Occupied bands shown beside the form after a refusal, so
    that I can pick a free interval without starting over.
85. As a User, I want the app never to adjust my interval on my behalf, so that I never leave
    believing I hold 14:00–16:00 while the app stored 14:00–15:00.
86. As a User, I want every refusal to be a new, explicit request on my part, so that I always
    know what I asked for and what I got.
87. As a User, I want a successful Booking to confirm what I now hold, so that I do not have
    to re-read the timetable to find out.

## Implementation Decisions

### Shape of the app

- Three feature modules, organised by feature rather than by layer: one for identity
  (Users, Roles, Activation links, authentication, the Administrator's user list), one for
  Rooms (the catalogue, the Restricted flag, the day-availability read), one for Bookings
  (creation, the two conflict rules, cancellation, my-Bookings). The identity module is
  the boundary the booking code depends on: booking code receives an already-authenticated
  User (ADR-0001).
- Server-rendered Thymeleaf pages: sign-in, self-registration, activation, one Bookings
  screen (upcoming and past groups), the day view with its booking form, and the
  Administrator's user list. No JSON API is required by any ADR; the screens are the
  product.
- Spring Security owns authentication, password hashing and session handling. Every
  authorisation decision in the app is a Role check — never a check against a particular
  User — because the three Roles form a strict ladder: Administrator over Staff over
  Student, one Role per User (ADR-0001).
- Mail exists only to deliver Activation links: Spring Mail against Mailpit locally and a
  real SMTP host in deployment (ADR-0001, ADR-0015).

### Identity and activation

- Two creation paths, both ending at Activation. Self-registration takes an email address and
  nothing else, is refused unless the domain is exactly `etu.uae.ac.ma`, and always produces
  an inactive Student. Administrator creation takes an email address plus a Role, and accepts
  exactly `uae.ac.ma` or `etu.uae.ac.ma`. Domains are matched as a whole, never as a suffix,
  so `mail.etu.uae.ac.ma` and `notetu.uae.ac.ma` are refused on both paths (ADR-0016).
  Neither path collects a password; no password exists until the person activates.
- The Activation link is single-use, time-limited (24 hours, configurable), and dead once
  used or expired. Resending replaces the live link rather than adding a second one
  (ADR-0014). A self-registered User who never activated re-registers with the same address:
  the account is the one that already exists — still a Student — and the new link replaces
  the old one, which stops working (ADR-0019). The Administrator never sees the link, the
  password or a way to transmit either.
- The Bootstrap administrator is seeded at startup from environment configuration only when
  the database holds no Administrator, and is never re-created or reset. If the variables are
  missing while no Administrator exists, startup is refused — fail fast, not a warning and
  not a degraded mode; once an Administrator exists the variables are not needed and need not
  be present (ADR-0020). The seed must be safe when two instances boot against an empty
  database at the same time (ADR-0002).
- The Administrator's user list is a list, an email search, a Role change between Student
  and Staff, creating a User, and resend of an Activation email for an
  Administrator-created User that was never activated. Promotion keeps the User, their
  password and their Bookings, and sends no mail. Nothing else exists: no deletion, no
  password viewing or reset, no second Administrator.

### Rooms

- Rooms are seed data or a migration: `name`, `building`, `capacity`, `equipment`,
  `restricted`. The catalogue is fixed; no screen and no Role may change it. Because
  nothing in the app deletes a Room, removing a Room from the seed must not delete its row,
  or existing Bookings lose the Room they refer to (ADR-0009).
- The seed catalogue is the eight Rooms recorded in ADR-0018, three of them Restricted, and
  it is the same in every environment. It is the only place the question "which Rooms are
  special" is answered (ADR-0009, ADR-0018).
- `equipment` is one plain comma-separated text value, printed as it is stored — not a
  structured list, not a set of known items, and nothing parses, counts, validates or queries
  it (ADR-0018).
- Only `restricted` is consulted by a booking rule. `name`, `building`, `capacity` and
  `equipment` are display-only, with no filter, search or ranking implied (ADR-0009,
  ADR-0012).
- The restriction governs who may create a Booking, not who may keep one: a Room
  reclassified as Restricted does not cancel or truncate existing Bookings in it.

### Bookings and time

- A Booking is (User, Room, start, end) where both ends are instants on the 30-minute grid
  in the Campus timezone. Duration is derived from start and end and is never stored or
  accepted as an input (ADR-0004).
- Validation on creation, in the Campus timezone: both ends on the 30-minute grid; duration
  within the configured Duration limit (30 minutes minimum — equal to the grid step — and 4
  hours maximum, both configuration, shared by every Room); start strictly in the future;
  start within the configured Booking horizon (30 days). The horizon is checked at creation
  only — a Booking never becomes invalid by ageing, and an in-progress Booking is never
  treated as Available (ADR-0005, ADR-0006).
- Two conflict rules, no Role exceptions, both checked on every creation path:
  - Double booking — same Room, intervals intersect because each starts before the other
    ends. A Booking starting exactly as another ends is allowed; no buffer (ADR-0010).
  - Personal overlap — same User, intervals intersect, regardless of Room. A User's own
    touching Bookings are allowed (ADR-0013).
  Both compare half-open intervals, both ignore Cancelled bookings, and both are enforced
  twice: the application refuses the request and PostgreSQL refuses the row, so a race
  between two writers cannot be accepted (ADR-0010, ADR-0013).
- Persistence: Bookings store absolute instants (`timestamptz`) so two identical wall-clock
  times on a clock-change night stay distinguishable; the Booking's date is derived in the
  Campus timezone. The schema needs a range type and `btree_gist` so the room constraint can
  combine Room equality with interval overlap; the same shape, keyed on User, gives the
  personal constraint. Both constraints exclude cancelled rows (ADR-0010, ADR-0011,
  ADR-0013).
- Cancellation writes a cancellation marker on the existing row; the row keeps its original
  interval and is not deleted. Whether a Booking has ended is decided by the clock, not by a
  stored transition: an Ended booking is simply an un-cancelled Booking whose end has
  passed. Cancelling is available only to the User who made the Booking, at any time before
  the end; Staff and Administrators have no such power over another's Booking (ADR-0008).
- The stored/derived distinction the user sees: the past group of the Bookings screen marks
  a Cancelled booking differently from one that ended normally (ADR-0008).

### Time, reads and messages

- One Campus timezone — `Africa/Casablanca`, supplied as configuration — the same for every
  User. The grid, the horizon and "must start in the future" are all evaluated on that clock.
  No view may print a stored instant raw; display converts to campus time and the grid is
  laid out in campus time. Because a wrong zone shifts every Booking silently, the zone
  belongs beside the Bootstrap administrator in the startup checks (ADR-0011, ADR-0017).
- The day view is a read model: for each Room, the day's Occupied bands derived from other
  people's un-cancelled Bookings, plus building, Capacity and Equipment, and a staff-only
  marking for each Restricted room. Withholding everything else about those Bookings is a
  property of the read model, not of the template's discretion (ADR-0007, ADR-0012).
- The day view's dates run from today on the campus clock to the last date the Booking
  horizon reaches. Past dates are not viewable, the range is derived from the horizon
  configuration rather than fixed, and a date outside it is refused by the server as well as
  absent from the picker (ADR-0022). A Booking that started earlier and is still running
  stays Occupied on today's view until its end (ADR-0006).
- The booking form is on the day view. On a collision the response names the occupying
  interval and re-renders the form with the request's date and times intact and that Room's
  Occupied bands beside it. The app never adjusts a requested interval, never silently books
  the nearest free interval, and never offers gap suggestions in this version (ADR-0012).
- Refusals are distinct and specific: field validation, "the Room is restricted to Staff",
  "that Room is taken then", "you already have a Booking then" (ADR-0010, ADR-0013).
- Configuration values, all outside the source tree or at least outside the booking logic:
  datasource host/database/user/password, Bootstrap administrator email and password,
  Campus timezone (`Africa/Casablanca`), Duration limit minimum and maximum, Booking horizon,
  activation link lifetime, SMTP settings. The two Campus email domains are fixed by ADR-0016,
  not configured.
- PostgreSQL runs as a Docker Compose service with a named volume in development; the app
  cannot start without a database, and credentials live in an untracked environment file
  (ADR-0002).

## Testing Decisions

- Good tests here assert observable behaviour: an HTTP request and the page or refusal it
  produces, and the availability a later request sees. Not internal method calls, not SQL
  fragments, not template structure.
- Seam 1 — the whole application over HTTP, against a throwaway PostgreSQL from Testcontainers
  with the seeded catalogue and the clock fixed in `Africa/Casablanca`. Catches what a user
  can and cannot do end to end: restriction by Role, visibility, both collision refusals,
  cancellation. Misses the race between two simultaneous writers, which no HTTP-level test can
  see, and it is the slow seam.
- Seam 2 — the database constraints, proven by persisting two overlapping Bookings without
  going through booking validation. Catches the rule for two simultaneous writers, which the
  application check cannot prove. Misses every rule the constraints do not encode — the grid,
  the Duration limit, the horizon — and says nothing about what the user is told
  (ADR-0010, ADR-0013).
- Seam 3 — plain unit tests of the booking rules with no database and no container: the
  30-minute grid, the Duration limit, the Booking horizon and "the start must be strictly in
  the future", all evaluated on the Campus clock. Catches the arithmetic and its boundaries —
  30 minutes, 4 hours, exactly 30 days — cheaply and per case. Misses persistence,
  concurrency, and everything a user sees.
- No H2 anywhere, in any layer: the overlap rule lives in PostgreSQL range semantics and
  locking, so a suite on another engine proves nothing (ADR-0003). The unit seam exists so
  that rules which need no database do not pay for one.
- Tests pin `Africa/Casablanca` explicitly rather than inheriting the machine default
  (ADR-0011, ADR-0017), and tests that lean on the Booking horizon or the Duration limit read
  the configured values rather than hardcoding them (ADR-0006).
- Tests that depend on the catalogue get their Rooms from the same seed every environment
  uses; three of the eight Rooms are Restricted, so the "Students cannot book a Restricted
  room" test has rows to depend on (ADR-0009, ADR-0018).
- Tests are written before the code, and `./mvnw verify` — which needs a Docker daemon —
  gate every commit (AGENTS.md, ADR-0003).

## Out of Scope

Everything below was considered and left out deliberately; each is a candidate for a later
iteration and adding one reopens the ADR named (ADR-0015, extended by ADR-0021):

- Email notifications of any kind — booking confirmations, refusals, reminders. Mail exists
  only to deliver Activation links (ADR-0001).
- Recurring or series Bookings; a weekly Booking is made week by week within the Booking
  horizon (ADR-0004, ADR-0006).
- Searching or filtering Rooms by Capacity, building or Equipment; those fields are shown,
  never queried (ADR-0009, ADR-0012).
- Managing the Room catalogue in the app — no create, edit or delete screen for any Role
  (ADR-0009).
- Deleting Users, or viewing and resetting passwords; revocation is demotion to Student
  (ADR-0001, ADR-0014).
- Minting additional Administrators; the Bootstrap administrator is the only one (ADR-0001,
  ADR-0014).
- Per-user timezones (ADR-0011).
- Buffers between Bookings; touching Bookings are allowed (ADR-0010).
- Administrators cancelling or editing other people's Bookings, including no-shows
  (ADR-0008).
- Anonymous browsing; the day view requires signing in (ADR-0007).
- Bookings that cross midnight (ADR-0004).
- Suggesting free gaps or adjusting a requested interval automatically (ADR-0012).
- Analytics, exports and reporting on room usage.
- Forgotten passwords — no "forgot password" flow, no recovery email, no recovery questions,
  and no administrator reset. Recovery is an operator action outside the app (ADR-0021).

## Further Notes

Still undecided, and deliberately not filled in here:

1. **The pinned PostgreSQL version** — ADR-0003 requires one version, pinned in one place and
   used by both the Compose service and the tests, but names none. Choosing it belongs with
   the schema work, because the range type and `btree_gist` behaviour are exactly what the
   suite proves (ADR-0010).
2. **The visual and accessibility details of the day view** — ADR-0012 fixes what the screen
   must carry (every Room, its Occupied and Available bands, building, Capacity, Equipment,
   the staff-only marking) and what it must withhold, but not its layout, styling, labels or
   keyboard and screen-reader behaviour.

Two naming points that follow from the glossary rather than from a new decision:

- The lifecycle outcomes are a Cancelled booking and an Ended booking. `GLOSSARY.md` lists
  "completed booking" under _Avoid_ for Ended booking, so any status value, screen label or
  test name should say ended, not completed.
- The glossary's _Avoid_ lists for Double booking and Personal overlap are "conflict",
  "clash", "collision" and similar, while the ADRs use "conflict" as ordinary prose. The
  domain vocabulary for these rules is Double booking and Personal overlap.
