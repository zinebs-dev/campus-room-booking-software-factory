# Instructor constraints realignment

**Session ID:** ses_d6f8f6347ffecb4V73hDcuqzdI
**Created:** 19/12/2026 23:33:49
**Updated:** 20/12/2026 00:46:19

---

## User

@grill-with-docs We must realign the project with docs/instructor-constraints.md.
Read it, then read GLOSSARY.md, the ADRs in docs/adr/, docs/product-spec.md and
the GitHub issues (gh issue list --state all).

Grill me about this change request, one question at a time, recommending an
answer each time:
1. replace real accounts, sign-in, self-registration, activation links and the
   Administrator role by a simple user switcher;
2. reduce the core scope to about 5 user stories (view rooms and free slots,
   book, refuse double booking, cancel, one restricted-room rule);
3. replace PostgreSQL, Docker and Testcontainers by the embedded H2 database
   required by the instructor, and decide how double bookings are refused
   without PostgreSQL-specific constraints.

Do not write any application code. Never delete an ADR: mark replaced ones as
"Superseded by ADR-NNNN". Ask me before removing or renaming a glossary term.
Write an ADR for each decision. 

---

## Assistant

I'll start by loading the grilling skill and reading all the project documentation.



**Tool: skill**

**Input:**
```json
{
  "id": "grilling"
}
```

<skill_content name="grilling">
# Skill: grilling

Interview the user relentlessly until you reach a shared understanding. Map this as a **design tree**: every decision branches into the decisions that hang off it.

Work the tree in **rounds**. The **frontier** is every decision whose prerequisites are already settled: the questions you can ask _now_ without guessing at answers you haven't heard yet. Ask the whole frontier in one round: number each question and give your recommended answer. Then wait for the user's answers before the next round.

Format a round like so:

```
❓ **Q1** - **<question title>**: <question body, might be multiple paragraphs, including multiple choices>

➡️ <your recommended answer>

---

❓ **Q2** - **<question title>**: <question body, might be multiple paragraphs, including multiple choices>

➡️ <your recommended answer>
```

Word each question so "yes" accepts your recommended answer.

Each round the user answers reshapes the tree: settled decisions push the frontier outward and unblock questions that depended on them. Recompute the frontier and ask the next round. A question whose answer depends on another question still open in this round belongs to a _later_ round, not this one.

Finding _facts_ is your job, never the user's. When a frontier question needs a fact from the environment (filesystem, tools, etc.), dispatch a sub-agent with a fresh context window to find it; don't ask the user for anything you could look up yourself. The _decisions_ are the user's: put each to them and wait.

The session is done when the frontier is empty: every branch of the design tree visited, every fact looked up, nothing left silently assumed. Do not act on it until the user confirms you have reached a shared understanding.

Base directory for this skill: D:\My Projects\campus-room-booking-software-factory\.agents\skills\grilling
Relative paths in this skill (e.g., scripts/, reference/) are relative to this base directory.
Note: file list is sampled.

<skill_files>
<file>D:\My Projects\campus-room-booking-software-factory\.agents\skills\grilling\agents\openai.yaml</file>
</skill_files>
</skill_content>

**Tool: read**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\instructor-constraints.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\docs\instructor-constraints.md, lines 1-25
1: # Instructor constraints (source: M. El Marouani's handout)
2: 
3: These constraints override any decision in the spec, ADRs or tickets. Where they conflict, the instructor wins.
4: 
5: ## What we build
6: A small campus room-booking web app: view rooms and free slots, book a slot, prevent double bookings, cancel, and one rule for restricted rooms. About 4 to 6 core user stories.
7: 
8: ## Out of scope (do not spend time on these)
9: - Real user accounts and passwords: use a simple user switcher.
10: - Deployment and hosting, payments, mobile apps, polished design.
11: 
12: ## Stack
13: Java 21+, Spring Boot, Spring MVC + Thymeleaf (server-rendered), Spring Data JPA + embedded H2, Spring Validation, Maven, JUnit 5 and MockMvc.
14: 
15: ## Workflow rules
16: - 6 to 12 tickets (more than 15 is too thin, fewer than 5 too thick); every ticket is a vertical slice with acceptance criteria, blockers and AFK or human in the loop.
17: - Every ticket has at least one end-to-end MockMvc test; business rules are plain JUnit tests.
18: - A change request arrives in week 4 and must go through the workflow: clarify, update decisions/spec/tickets, then build with tests and review.
19: - Never silently change code: trace changes in ADRs, spec and tickets.
20: 
21: ## Known gap (code vs constraints)
22: The code currently uses PostgreSQL 17, Docker Compose and Testcontainers (ticket #2, ADR-0023).
23: The target is embedded H2. The migration is a dedicated ticket (see the ticket list).
24: Do not change the database, its dependencies or the test infrastructure outside that ticket.
25: Remove this section when the migration is merged.

---

## Assistant

_Thinking:_

Now let me read the rest: GLOSSARY.md, ADRs, product-spec, and issues.

Let me look at the directory structure.

**Tool: shell**

**Input:**
```json
{
  "command": "Get-ChildItem -Path docs -Recurse -File | Select-Object FullName, Length | Format-Table -AutoSize"
}
```


FullName                                                                                                               
--------                                                                                                               
D:\My Projects\campus-room-booking-software-factory\docs\brief.md                                                      
D:\My Projects\campus-room-booking-software-factory\docs\instructor-constraints.md                                     
D:\My Projects\campus-room-booking-software-factory\docs\log.md                                                        
D:\My Projects\campus-room-booking-software-factory\docs\product-spec.md                                               
D:\My Projects\campus-room-booking-software-factory\docs\warmup.md                                                     
D:\My Projects\campus-room-booking-software-factory\docs\adr\0001-identity-and-role-based-access.md                    
D:\My Projects\campus-room-booking-software-factory\docs\adr\0002-postgresql-via-docker-compose.md                     
D:\My Projects\campus-room-booking-software-factory\docs\adr\0003-tests-run-on-postgresql-testcontainers.md            
D:\My Projects\campus-room-booking-software-factory\docs\adr\0004-bookings-are-free-intervals.md                       
D:\My Projects\campus-room-booking-software-factory\docs\adr\0005-booking-duration-limits.md                           
D:\My Projects\campus-room-booking-software-factory\docs\adr\0006-booking-horizon.md                                   
D:\My Projects\campus-room-booking-software-factory\docs\adr\0007-bookings-visible-as-occupancy.md                     
D:\My Projects\campus-room-booking-software-factory\docs\adr\0008-booker-only-cancellation.md                          
D:\My Projects\campus-room-booking-software-factory\docs\adr\0009-room-catalogue-is-fixed-data.md                      
D:\My Projects\campus-room-booking-software-factory\docs\adr\0010-overlapping-bookings-refused.md                      
D:\My Projects\campus-room-booking-software-factory\docs\adr\0011-campus-timezone.md                                   
D:\My Projects\campus-room-booking-software-factory\docs\adr\0012-daily-availability-view.md                           
D:\My Projects\campus-room-booking-software-factory\docs\adr\0013-user-cannot-overlap-bookings.md                      
D:\My Projects\campus-room-booking-software-factory\docs\adr\0014-user-administration.md                               
D:\My Projects\campus-room-booking-software-factory\docs\adr\0015-out-of-scope.md                                      
D:\My Projects\campus-room-booking-software-factory\docs\adr\0016-campus-email-domains.md                              
D:\My Projects\campus-room-booking-software-factory\docs\adr\0017-campus-timezone-africa-casablanca.md                 
D:\My Projects\campus-room-booking-software-factory\docs\adr\0018-room-equipment-and-seed-catalogue.md                 
D:\My Projects\campus-room-booking-software-factory\docs\adr\0019-self-registration-replaces-expired-activation-link.md
D:\My Projects\campus-room-booking-software-factory\docs\adr\0020-bootstrap-administrator-from-environment.md          
D:\My Projects\campus-room-booking-software-factory\docs\adr\0021-forgotten-password-out-of-scope.md                   
D:\My Projects\campus-room-booking-software-factory\docs\adr\0022-day-view-date-range.md                               
D:\My Projects\campus-room-booking-software-factory\docs\adr\0023-pinned-postgresql-version.md                         
D:\My Projects\campus-room-booking-software-factory\docs\agents\domain.md                                              
D:\My Projects\campus-room-booking-software-factory\docs\agents\issue-tracker.md                                       




**Tool: read**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\GLOSSARY.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\GLOSSARY.md, lines 1-107
1: # Campus Room Booking
2: 
3: Students and staff reserve campus rooms for a period of time, see what is free, and give rooms back when plans change.
4: 
5: ## Language
6: 
7: ### People
8: 
9: **User**:
10: A person who signs in to the app with an email address and a password. Every **User** has exactly one **Role**.
11: _Avoid_: Account, member, person
12: 
13: **Role**:
14: The set of things a **User** is allowed to do. Either **Student**, **Staff** or **Administrator**.
15: _Avoid_: Type, group, permission, level
16: 
17: **Student**:
18: A **User** who may book any **Room** that is not a **Restricted room**.
19: 
20: **Staff**:
21: A **User** who may book any **Room**, including a **Restricted room**.
22: 
23: **Administrator**:
24: A **User** who creates other **Users**, assigns their **Role**, and changes the **Role** of an existing **User**. Also able to do everything a **Staff** member can do.
25: 
26: **Activation link**:
27: A single-use, time-limited link sent to the address of a newly created **User**, through which that **User** sets their own password for the first time.
28: _Avoid_: Invitation, invite, temporary password, magic link
29: 
30: **Activation**:
31: The step in which a **User** proves ownership of their email address and sets their first password through an **Activation link**. Until it happens, the **User** cannot sign in or book.
32: _Avoid_: Registration, onboarding, setup
33: 
34: **Campus email domain**:
35: One of the two email address domains the campus issues, matched as a whole and never as a
36: suffix. `etu.uae.ac.ma` is the student domain, the only one a self-registration accepts;
37: `uae.ac.ma` is the staff domain. An **Administrator** may create a **User** on either
38: domain. A self-registration from any other domain is refused.
39: _Avoid_: Allowed domain, whitelist, email filter
40: 
41: **Bootstrap administrator**:
42: The **Administrator** created at startup from environment configuration when the database holds no **Administrator**. It is never created twice and its credentials are never reset by the app.
43: _Avoid_: Root admin, default admin, seed user
44: 
45: ### Rooms
46: 
47: **Room**:
48: A space on campus that a **User** can book.
49: _Avoid_: Space, location, facility
50: 
51: **Room catalogue**:
52: The complete set of **Rooms** the app can offer. It is fixed data, not something any **User** maintains.
53: _Avoid_: Room list, room inventory, room directory
54: 
55: **Capacity**:
56: The maximum number of people a **Room** can hold. Informational: it never decides who may book.
57: _Avoid_: Size, seats, headcount
58: 
59: **Equipment**:
60: The items a **Room** provides for the people using it, such as a projector or whiteboard. One plain comma-separated text value, printed as it is stored. Informational: it never decides who may book.
61: _Avoid_: Facilities, amenities, features
62: 
63: **Restricted room**:
64: A **Room** that only **Staff** and **Administrator** users may book.
65: _Avoid_: Special room, private room, premium room
66: 
67: ### Bookings
68: 
69: **Booking**:
70: One **User**'s claim on one **Room** for an interval on a date. Its start and end fall on 30-minute boundaries, and its duration is calculated from them rather than chosen.
71: _Avoid_: Reservation, slot, timeslot, session, event
72: 
73: **Duration limit**:
74: The configured shortest and longest permitted **Booking** length. A **Booking** outside it is refused, and every **Room** shares the same limits.
75: _Avoid_: Slot length, time limit, quota
76: 
77: **Booking horizon**:
78: The furthest a **Booking** may start from now. A start in the past, or beyond the horizon, cannot be booked.
79: _Avoid_: Lead time, booking window, lookahead
80: 
81: **Campus timezone**:
82: The single local clock in which **Bookings** are entered, displayed and judged. It is the same for every **User**.
83: _Avoid_: User timezone, local time, server time
84: 
85: **Occupied**:
86: A **Room** is occupied during an interval when a **Booking** covers any part of it. This is all another **User** may learn about a **Booking** that is not theirs.
87: _Avoid_: Busy, taken, reserved
88: 
89: **Available**:
90: A **Room** is available during an interval when no **Booking** covers any part of it.
91: _Avoid_: Free, open, vacant
92: 
93: **Cancelled booking**:
94: A **Booking** its **User** released before its end. It no longer occupies its **Room** and cannot be cancelled again.
95: _Avoid_: Deleted booking, voided booking, removed booking
96: 
97: **Ended booking**:
98: A **Booking** whose end time has passed without being cancelled. It remains as the record that the **Room** was held.
99: _Avoid_: Closed booking, completed booking, expired booking, past booking
100: 
101: **Double booking**:
102: Two **Bookings** on the same **Room** whose intervals overlap, meaning each starts before the other ends. A booking that starts exactly as another ends is not a double booking, and a double booking is never accepted.
103: _Avoid_: Conflict, clash, collision
104: 
105: **Personal overlap**:
106: Two **Bookings** held by the same **User** whose intervals overlap, regardless of **Room**. It is never accepted.
107: _Avoid_: Personal clash, personal conflict, being in two places

---

## Assistant

_Thinking:_

Let me read all ADRs and the product-spec and issues. I'll use shell to dump multiple files compactly, or read them via a script. Let me read them with PowerShell output prefixed.

**Tool: shell**

**Input:**
```json
{
  "command": "$files = Get-ChildItem -Path docs/adr -File | Sort-Object Name; foreach ($f in $files) { Write-Output \"===== $($f.Name) =====\"; Get-Content $f.FullName -Raw }"
}
```

===== 0001-identity-and-role-based-access.md =====
# Identity and role-based access control

The app must know who is booking and must refuse restricted rooms to people who are not allowed to take them. Users therefore authenticate with an email address and password through Spring Security, and each user holds exactly one role �?" `STUDENT`, `STAFF` or `ADMIN` �?" which decides both what they may book and whether they may manage other users. The three roles form a ladder �?" `ADMIN` over `STAFF` over `STUDENT` �?" so a user never needs more than one. A user may not act without a role: public registration creates `STUDENT` accounts, and `STAFF` accounts come into existence only through an `ADMIN`.

An `ADMIN` assigns roles directly, after verifying the person outside the app; there is no request queue for staff access. Two actions cover this: create a new account with a role, or change the role of an existing account �?" a promoted `STUDENT` keeps their email, password and booking history.

Two paths create accounts, and both end at the same activation step. Self-registration accepts only an address on the campus email domain �?" personal providers and unknown domains are refused �?" and creates an inactive `STUDENT` account; registration itself collects nothing but the email address, so no password exists for an address whose ownership is unproven. **Administrator-created** accounts take an email address and a role. In both cases the app mails a single-use, time-limited activation link through Spring Mail �?" Mailpit locally, a real SMTP host in deployment �?" and the person activates through it. The link lives 24 hours, configurable; once used or expired it is dead, and an `ADMIN` may issue a fresh one for an administrator-created account without disturbing it. Until activation the `User` cannot sign in or book. The administrator never sees the link, never learns the password, and cannot transmit either: the link is the only proof that the address belongs to the person, and it exists precisely so that account creation never hands one person another person's credential. Passwords are stored only as hashes.

The first administrator is a bootstrap account. Its email and password come from environment variables, never from the source tree; it is created only when the database holds no administrator at all, and later startups leave it untouched �?" no re-creation, no reset. No registration path may grant `ADMIN`: public registration always produces a `STUDENT`. Once signed in, a user may change their own password, which is how the bootstrap administrator replaces the seeded value after the first login.

## Considered Options

- **Passwordless roster** (sign in by picking a seeded email, no password). Rejected: it identifies a user but authenticates nobody, so "I am staff" would be a claim the client makes about itself and the special-room rule would be advice rather than enforcement.
- **Free-text name per booking, no accounts**. Rejected for the same reason, plus it cannot answer "who has this room" reliably and leaves no one to hold a cancellation right.
- **Administrator as a capability flag on selected `STAFF` users** rather than a third role. Rejected because "may appoint staff" and "may book a special room" are different authorities that should not be granted by the same switch; keeping them as separate roles means granting one can never silently grant the other.
- **Student-requested elevation** (a pending request an administrator approves). Rejected as inventing a feature: the brief asks for staff-only rooms, not a request workflow, and a queue brings its own states and notifications.
- **Administrator-chosen initial passwords** instead of an activation link. Rejected because it makes one person's secret known to another and forces a password change on first sign-in anyway; the activation link gets the same result without anyone else holding the credential.
- **Emailed temporary password**. Rejected: a password in an email outlives the message, whereas an activation link stops working once used or once it expires.
- **First registered user becomes `ADMIN`.** Rejected: it is a public land-grab �?" whoever registers first on a fresh deployment owns the app �?" and it makes registration's meaning depend on database state.
- **Hardcoded bootstrap credentials, or re-seeding on every startup.** Rejected: a committed password is a published password, and resetting the account on each boot would quietly undo the administrator's password change and any later removal of that account.

## Consequences

- Every authorisation decision in the app is expressed as a role check, so new privileged behaviour must be attached to a role rather than to a user.
- `ADMIN` sits above `STAFF` in the hierarchy: an administrator is a staff member for booking purposes, and no user needs two roles.
- Authentication, password storage and session handling are Spring Security's responsibility, not the booking feature's; booking code receives an already-authenticated user.
- Activation links expire and are single-use, so account creation is two steps (create, activate) and a person whose link expired needs a new one without losing the account.
- Self-registration now proves ownership of the address before the account can be used, so the campus domain check and the activation link together decide who may hold a `STUDENT` account.
- No one but a user knows that user's password, which means password recovery is the user's own path and cannot be an administrator resetting it.
- The bootstrap credential exists only in the environment: it must never be committed, it is not re-applied after the first start, and the administrator is expected to change it �?" with no password-change path the seeded value would live forever.
- Because the seed runs only when no administrator exists, deleting or demoting the last administrator is not recoverable from inside the app; startup must refuse a state where an administrator is expected but absent.

===== 0002-postgresql-via-docker-compose.md =====
# PostgreSQL in Docker, configured from the environment

Persistent state lives in PostgreSQL, run as a service by Docker Compose with a named volume so the data outlives container restarts and recreation. Spring Boot reaches it through datasource settings supplied by the environment �?" host, database, user and password �?" so no credential appears in the source tree. Spring Data JPA remains the persistence approach: entities, repositories and services keep their shape, and only the database underneath changes. The bootstrap administrator rule is untouched by this move �?" it is created only when no `ADMIN` account exists, which now means "in this database", not "in this process".

## Considered Options

- **In-memory H2.** Rejected: it is scaffolding, not storage �?" accounts, roles, activation links and bookings vanish on restart, which contradicts the point of the app and makes "who has this room" unanswerable across a boot.
- **File-based H2.** Rejected as the destination: zero install, but a single-file developer database is not something two app instances or a campus deployment can share, and moving off it later is the same work postponed with data to migrate.
- **PostgreSQL with the connection string in `application.properties`.** Rejected: that commits a password to git and forces a rebuild to change a host. The database is configuration, so it belongs in the environment.

## Consequences

- Running the app now needs a database: `docker compose up` becomes part of the developer loop, and a machine without Docker cannot start it.
- Database credentials live in an environment file that must stay untracked, and the same values have to be reachable by both the Compose service and the application.
- The test suite cannot silently depend on a developer's daemon; how tests obtain a database is still an open decision.
- Two application instances booting against an empty database at the same time could both believe no administrator exists; the create-if-absent rule needs to be safe under that race.

===== 0003-tests-run-on-postgresql-testcontainers.md =====
# Integration tests run against PostgreSQL via Testcontainers

Integration tests obtain their database from Testcontainers: each run starts a PostgreSQL container using the same image and version as the Compose service, points Spring Boot's datasource at it, and throws it away afterwards. Test data is isolated per run, so no test depends on another's leftovers. The booking overlap rule is proven against real PostgreSQL �?" the same engine, locking and range behaviour that will enforce it in production �?" rather than a stand-in. Docker must therefore be running to execute the integration suite.

## Considered Options

- **In-memory H2 in tests.** Rejected: the overlap rule lives in SQL semantics, timestamp handling and locking, which is exactly where H2 and PostgreSQL diverge; a green suite would prove nothing about the rule that matters most.
- **H2 for unit and slice tests, Testcontainers for repository tests.** Rejected: two database dialects in one build, and every red run begins with "which database failed?". The fast tests it protects are not the slow ones.
- **One long-lived shared test database.** Rejected: tests order-depend on each other's rows, and a leftover booking silently changes whether the overlap test passes.

## Consequences

- `./mvnw verify` requires a Docker daemon, and CI must provide one; a machine without Docker can no longer run the full gate.
- The PostgreSQL version must be pinned in one place and used by both Compose and the tests, or the two drift and the suite stops proving what production runs.
- Container startup makes the suite slower than a plain unit run, so tests that need no database should not pay for one.

===== 0004-bookings-are-free-intervals.md =====
# Bookings are free intervals on a 30-minute grid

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

===== 0005-booking-duration-limits.md =====
# Booking duration is bounded by two configured limits

A booking lasts at least 30 minutes and at most 4 hours, and any length between the two is allowed as long as both ends sit on the 30-minute grid. Both numbers are configuration, not constants in the booking logic, so the campus can change policy without a code change. The limits belong to the app, not to a room: every room shares them.

## Considered Options

- **Per-room limits** (a lab may be held for 8 hours, a seminar room for 2). Rejected for now: it adds a second policy dimension to the room catalogue before the catalogue itself exists, and the brief describes one rule for campus rooms.
- **Limits hardcoded in the booking service.** Rejected: the numbers are policy and will be argued about; burying them in code makes every policy change a deploy.

## Consequences

- Changing the maximum is a configuration change and a restart, not a migration; existing bookings are not retroactively invalidated.
- The 30-minute minimum must stay equal to the grid step, or durations become expressible that the form cannot produce.
- Because the limits are global, an exception for a particular room or department will require a new decision rather than a catalogue field.

===== 0006-booking-horizon.md =====
# Bookings start in the future and no more than 30 days ahead

A booking may be created only if its start is still in the future and no more than 30 days away; the 30-day horizon is configuration, like the duration limits. A booking that has already started is not invalidated or shortened �?" it keeps occupying its room until its end. Moving the horizon changes what can be created next, never what already exists.

## Considered Options

- **No horizon.** Rejected: a room can be claimed a year out by the first person to think of it, and "what is free" stops being a useful answer.
- **Bookings capped by the teaching term.** Rejected: it requires a term calendar in the domain, an admin screen to maintain it, and a rule that silently changes on a date nobody configured.
- **Allow starts up to and including "now",** i.e. only reject strictly past dates. Rejected as a distinction without a purpose: a start in the same minute is unusable, and the room should be offered to someone who can actually arrive.

## Consequences

- Validation needs the current time, which makes "now" part of the booking rule �?" so the clock's timezone is a decision, not an implementation detail.
- The horizon is checked at creation only; a booking never becomes invalid by ageing, and the app must not treat an in-progress booking as free.
- A test that books "31 days ahead" depends on the configured horizon; changing the configuration must not silently rewrite the meaning of existing tests.

===== 0007-bookings-visible-as-occupancy.md =====
# Bookings are visible as occupancy, not as their booker

Any signed-in user can see every room and whether it is available. A booking that belongs to someone else appears only as "occupied" for its interval �?" no name, no role, no contact details; a user sees the full details of their own bookings, and credentials and personal information are never exposed. Resolving a specific dispute therefore happens through the people involved, not through the app.

## Considered Options

- **Show the booker's name and role to every signed-in user.** Rejected: it makes who goes where and when observable to everyone on campus, and the brief's "nobody knows who has a room" is already answered at the level of occupancy �?" you know whether the room is yours to take.
- **Public availability, names to signed-in users.** Rejected: two views of the same data and a privacy boundary to maintain, for the convenience of a visitor who cannot book anyway.

## Consequences

- The app deliberately cannot answer "who took my room?"; a Student who needs that asks Staff, and the answer comes from outside the app or from an administrator acting outside the booking screen.
- Availability is the only information the timetable carries for others' bookings, so any later "who is in room X" screen is a new decision with its own privacy trade-off, not a small tweak.
- Visibility does not vary by role: Staff and Administrators see other people's bookings the same way everyone else does, even though they can act on them.

===== 0008-booker-only-cancellation.md =====
# Only the booker may cancel, any time before the end

A booking may be cancelled by the user who made it, at any moment before its scheduled end �?" including after it has started, so a meeting that finishes early gives the room back. Once the end time passes, the booking ends normally and nothing can change it afterwards. Staff and administrators have no power over another user's booking: no cancellation, no editing, no reassignment. The lifecycle therefore distinguishes a cancelled booking from one that ended normally.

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

===== 0009-room-catalogue-is-fixed-data.md =====
# The room catalogue is fixed data, not a feature

Rooms arrive in the database through seed data or a migration: their name, building, capacity, equipment and whether they are restricted. The app offers no screen to create, edit, remove or reclassify a room, and no role �?" `ADMIN` included �?" can do so from inside it. Adding a room or changing its restricted status is a data change shipped with a release, and the seed data is the single place where "which rooms are special" is answered.

## Room fields

A room carries `name`, `building`, `capacity`, `equipment` and `restricted`. `name`, `building`, `capacity` and `equipment` are informational: they help a person choose a room and nothing more. No filter, search or ranking is implied by them, and the booking rules consult only `restricted` �?" a room is bookable by role, never by size or contents.

## Considered Options

- **`ADMIN` maintains rooms through a screen.** Rejected: it is a second admin surface the brief never asks for, and it competes for attention with the two things the brief does ask for �?" booking and staff-only rooms.
- **Rooms hardcoded in Java.** Rejected: the database is already the source of truth for bookings, and rooms living in code would split that truth in two; a room's name would change by deploy in a different way from every other piece of data.

## Consequences

- A reclassification waits for a release; there is no way to mark a room restricted during an incident from inside the app.
- Because nothing in the app deletes a room, removing a room from the seed must not delete its row, or existing bookings lose the room they refer to.
- Every environment �?" local, CI, production �?" must be seeded with the same catalogue, or a test's room exists in one database and not another.
- Restricted status is a property of seeded data, so a test that proves "students cannot book a restricted room" depends on that seed containing one.
- Reclassifying a room does not cancel bookings already made in it: the restriction governs who may create a booking, not who may keep one, and nothing in the app deletes a booking on the holder's behalf (ADR-0008).

===== 0010-overlapping-bookings-refused.md =====
# Overlapping bookings are refused; touching ones are allowed

Two bookings on the same room overlap when each starts before the other ends, and the later request is refused. A booking that starts exactly as another ends is fine, and no buffer is required between them. The rule has no exceptions for any role, and it is enforced twice: the application refuses an overlapping request, and PostgreSQL enforces the same rule with an exclusion constraint, so two requests racing for the same interval cannot both be accepted. A cancelled booking no longer occupies its room and does not block a new one.

## Considered Options

- **A buffer between bookings.** Rejected: it silently shortens every room's usable day and needs its own rules for the first and last booking of the day.
- **An `ADMIN` override.** Rejected: it makes "a room has one holder" false precisely when someone is looking, and every availability query would have to ask who is asking.
- **Application check only.** Rejected: two people submitting the same room at the same moment would both pass the check and both be stored; the database has to be the last word.
- **One booking per room per day.** Rejected: it is far coarser than the brief, which is about hours, not days.

## Consequences

- The schema needs a range type and the `btree_gist` extension so the constraint can combine room equality with interval overlap.
- The constraint must exclude cancelled rows, or a cancelled booking would keep blocking the interval it released.
- An overlap rejection must reach the user as a clear, specific message, distinguishable from "the room is restricted" and from ordinary field validation.
- Overlap is only well-defined once the storage and comparison of times is settled, so the timezone decision is a prerequisite for this rule rather than a detail.

===== 0011-campus-timezone.md =====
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

===== 0012-daily-availability-view.md =====
# The main screen is one day of availability across all rooms

The home screen takes a date and shows every room with its occupied and available intervals for that day, alongside the room's building, capacity and equipment. A user chooses a room there and enters a start and end time; the day's list is the answer to "what is free?", so no search form stands between the user and the timetable. Other users' bookings appear only as occupied bands, never as names. Which rooms a user may actually book follows their role, not the view: a restricted room stays visible to everyone, marked as staff only, and a booking attempt by a student is refused with a message that names the reason.

## Considered Options

- **A search form first** (enter date and interval, get free rooms). Rejected: a user who has not fixed a time has nothing to type, and the whole landscape hides behind a form that answers a narrower question.
- **A room-first timetable.** Rejected: it answers "when is this room free?", not "which rooms are free?", and the brief asks the second.
- **A separate availability page and a separate booking page.** Rejected: it makes the user carry a room and a date across a navigation and then retype them into a form.
- **Silently booking the nearest free interval when the request collides.** Rejected: the user would leave believing they hold 14:00�?"16:00 while the app stored 14:00�?"15:00 �?" a wrong answer delivered confidently.
- **One-click free-gap alternatives beside the form.** Deferred rather than rejected: it can be built on the same availability data later, and refusing with the conflict named is the smaller first step.

## Booking form

A colliding request is refused with the conflict named �?" which interval occupies the room �?" and the user's date and times stay in the inputs, with the room's occupied bands shown beside the form. The app never adjusts a requested interval on the user's behalf; the user's next attempt is a new, explicit request.

## Consequences

- The view must render, per room, the day's occupied bands from other people's bookings while withholding everything else about them; that constraint lives in the read model, not in the template's discretion.
- Showing building, capacity and equipment turns the day view into the place a room is chosen, so those fields are part of the screen even though no rule uses them.
- Because the day is the unit, a booking that crosses midnight cannot be shown, which matches the model in ADR-0004.
- Every room's restriction is visible in this list �?" a restricted room is shown, marked staff only, and never hidden �?" or the view would invite a booking the server then silently refuses.

===== 0013-user-cannot-overlap-bookings.md =====
# A user cannot be in two rooms at once

A user may hold as many bookings on a day as they like, in different rooms, provided no two of their bookings overlap; a booking that starts exactly as another of theirs ends is allowed. A booking is refused when it overlaps an existing un-cancelled booking of the same user, in any room, and the rule applies to every role without exception. Cancelled bookings no longer count towards it.

## Considered Options

- **Allow a user to hold overlapping bookings.** Rejected: the opposite room stays held by someone who is not in it, and ADR-0008 leaves nobody able to release it �?" the one failure the app cannot repair.
- **One booking per user per day.** Rejected: a lecture room in the morning and a study room in the afternoon is ordinary use.
- **Check in the application only.** Rejected for the same reason as the room rule: a double-submitted form or two open tabs would both pass the check, and the database is the only place that sees both writes.

## Consequences

- Every creation path now checks two overlaps �?" the room's and the user's �?" and the two refusals need different messages: "that room is taken then" versus "you already have a booking then".
- The user-level check is a second constraint of the same shape as the room-level one, keyed on the user rather than the room, and it excludes cancelled rows for the same reason.
- One person cannot reserve two rooms for a single event; a group needing two rooms needs two people to book them, because booking is personal and booker-only.
- Cancelling one of two clashing bookings is the only in-app remedy, and it is available only to the user who holds them.

===== 0014-user-administration.md =====
# User administration is a list, a search, and a role change

An administrator screen lists every user with their email, role and activation status, allows searching by email, changes a role between `STUDENT` and `STAFF`, creates an account from an email address plus a role, and resends the activation email to an account that was created by an administrator and never activated. Nothing else is offered: no user can be deleted, and no administrator can view or reset anyone's password. A promotion keeps the existing account, password and booking history, and sends no new mail.

## Considered Options

- **A form where the administrator types an exact email address**, with no list. Rejected: the administrator cannot see who exists, so a typo creates a duplicate and "does this person already have an account?" is answered by guessing.
- **Deleting users.** Rejected: bookings refer to their user, and deleting one either orphans or erases history. Demotion to `STUDENT` is revocation, and it keeps the record.
- **Administrator password reset.** Rejected: it contradicts ADR-0001, where no one but the user knows their password; a reset is a transfer of the credential.
- **Sending a fresh activation email on promotion.** Rejected: the person already has a working password, so a new link would only create a second way in.
- **Letting an administrator mint another administrator.** Considered and declined: the project fixed a single administrator at the outset, and the cost �?" an unrepairable lockout if that account's password is lost �?" is accepted deliberately rather than by omission.

## Consequences

- Activation status is now a fact the administrator depends on, so it has to be visible and the resend has to be repeatable without issuing two live links.
- Because user rows are never deleted and never change identity on promotion, the user list only grows and every booking keeps pointing at a real person.
- A role change does not touch existing bookings: a `STAFF` member demoted to `STUDENT` keeps the future bookings they already hold, including in restricted rooms. Ownership of a booking is fixed at creation, and cancelling is the booker's alone (ADR-0008).
- Role changes stop at `STUDENT` and `STAFF`. The bootstrap account is the only administrator the app will ever have: losing access to it cannot be repaired from inside the app, and recovery needs an operator with database or environment access. This is a decided limitation, not an oversight �?" minting administrators is not an obvious fix to add without reopening this ADR.

===== 0015-out-of-scope.md =====
# What this version deliberately does not do

The app is scoped to seeing availability, booking a room and cancelling your own booking, with three roles and a staff-only room rule. Everything below was considered during design and left out on purpose, not forgotten. Each is a candidate for a later iteration, and adding one reopens the ADR named in brackets.

- **Email notifications** (booking confirmations, reminders). Mail exists only to deliver activation links. [0001]
- **Recurring or series bookings** �?" a weekly lab slot is booked week by week, within the 30-day horizon. [0004, 0006]
- **Searching or filtering rooms** by capacity, building or equipment; the fields are shown, never queried. [0009, 0012]
- **Managing the room catalogue in the app** �?" no create, edit or delete screens, for any role. [0009]
- **Deleting users, or resetting and viewing passwords** �?" revocation is demotion to `STUDENT`. [0001, 0014]
- **Minting additional administrators** �?" one administrator, the bootstrap account. [0001, 0014]
- **Per-user timezones** �?" one campus timezone for everyone. [0011]
- **Buffers between bookings** �?" touching bookings are allowed. [0010]
- **Administrators cancelling or editing other people's bookings**, including no-shows. [0008]
- **Anonymous browsing** �?" the day view requires signing in. [0007]
- **Bookings that cross midnight** �?" a booking carries one date. [0004]
- **Suggesting free gaps** or adjusting a requested interval automatically. [0012]
- **Analytics, exports or reporting on room usage.**

## Consequences

- Some of these are prerequisites for others: notifications would be needed before anyone could be told their booking was refused, and recurring bookings would need their own conflict rule.
- The explicit no-s are as load-bearing as the yes-s: removing one of these lines should require reopening its ADR, not a quiet addition.

===== 0016-campus-email-domains.md =====
# Campus email domains are matched exactly

_Clarifies [ADR-0001](0001-identity-and-role-based-access.md): the campus domain check on both account-creation paths._

The campus issues two email address domains, and the two account-creation paths do not accept
the same one. Self-registration accepts exactly `etu.uae.ac.ma` and produces a `STUDENT`.
An **Administrator**-created account accepts exactly `uae.ac.ma` or `etu.uae.ac.ma`, and the
`ADMIN` chooses the role. Any other domain is refused on either path.

The domain is compared as a whole, never as a suffix: `etu.uae.ac.ma` is accepted and
`mail.etu.uae.ac.ma`, `notetu.uae.ac.ma` and `example.com` are not. The two domains are
listed explicitly precisely because `etu.uae.ac.ma` ends with `uae.ac.ma`; under a suffix
rule the staff domain would accept every student address and the distinction this decision
draws would disappear.

## Considered Options

- **One campus domain for both paths.** Rejected: the student domain is what makes a
  self-registration a student, and admitting it to the administrator path would blur the
  line between "joined themselves" and "was appointed".
- **Suffix match on `uae.ac.ma`.** Rejected: it accepts `etu.uae.ac.ma` as well, so the
  staff domain and the student domain become one rule, and any future subdomain would be
  admitted without a decision.
- **A configurable list of extra domains.** Rejected for this version: no second domain has
  been asked for, and an allow-list in configuration is a feature with its own maintenance.

## Consequences

- Self-registration can only produce a `STUDENT`; a `STAFF` account can only come from an
  `ADMIN`, which is what ADR-0001 already required of the roles.
- An address on neither domain cannot hold an account at all �?" not by registering, and not
  by administrator creation �?" so the campus cannot use this version to host an outside
  collaborator.
- The check belongs with the other startup and creation-time checks rather than in a form
  validator, because the administrator path and the public path must agree on what "campus"
  means.
- Accepting `uae.ac.ma` for administrator-created accounts means a staff member can be given
  an account without ever proving the address themselves, which is why the `ADMIN` verifies
  the person outside the app (ADR-0001).

===== 0017-campus-timezone-africa-casablanca.md =====
# The campus timezone is Africa/Casablanca

_Clarifies [ADR-0011](0011-campus-timezone.md): the value of the one configured zone._

The campus timezone is `Africa/Casablanca`, supplied as configuration like the rest of the
environment's settings. One zone applies to the whole app: the 30-minute grid, the Booking
horizon and "the start must be in the future" are evaluated on this clock, and times are
entered and displayed on it. Nothing changes in how instants are stored �?" `timestamptz`, as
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
  every Booking it stores shifts silently �?" which is why the zone is checked at startup
  alongside the bootstrap administrator (ADR-0011).
- Tests pin `Africa/Casablanca` explicitly rather than inheriting the machine's default
  (ADR-0011); the value is now known, so the suite no longer needs to leave it open.
- The value belongs to each environment's configuration, so every environment �?" local, CI,
  production �?" must carry `Africa/Casablanca`, or two deployments disagree about what "today"
  and "in the future" mean.

===== 0018-room-equipment-and-seed-catalogue.md =====
# Room equipment is comma-separated text; the seed catalogue holds eight rooms

_Clarifies [ADR-0009](0009-room-catalogue-is-fixed-data.md): the `equipment` field's format and the size of the seeded catalogue._

A **Room**'s equipment is one plain comma-separated text value �?" `"projector, whiteboard"` �?"
displayed as it is stored. It is not a list of records, not a set of known items, and nothing
parses, counts, validates or queries it. Like `name`, `building` and `capacity` it exists so a
person can choose a room, and the only field any booking rule reads remains `restricted`
(ADR-0009).

The seed catalogue contains eight **Rooms**, three of them **Restricted rooms**. Adding,
renaming, reclassifying or removing a Room stays a seed or migration change shipped with a
release (ADR-0009); nothing in this decision gives the app a screen to do it.

## Seed catalogue

| name | building | capacity | equipment | restricted |
|---|---|---|---|---|
| Salle A1 | Bloc A | 30 | projecteur, tableau blanc, Wi-Fi | no |
| Salle A2 | Bloc A | 40 | projecteur, tableau blanc, climatisation | no |
| Salle B1 | Bloc B | 20 | tableau blanc, prises Ǹlectriques, Wi-Fi | no |
| Salle de travail 1 | Biblioth��que | 8 | tableau blanc, prises Ǹlectriques | no |
| Amphi 1 | Bloc principal | 150 | projecteur, syst��me audio, climatisation | no |
| Labo informatique 1 | Bloc C | 25 | postes informatiques, projecteur, climatisation | yes |
| Salle de rǸunion | Administration | 12 | Ǹcran interactif, visioconfǸrence, Wi-Fi | yes |
| Salle des professeurs | Administration | 15 | projecteur, Wi-Fi, climatisation | yes |

## Considered Options

- **A structured equipment list** (a room-to-item table, or an enum of known items).
  Rejected: it implies filtering and maintenance, which ADR-0015 excludes, and it makes a
  display-only field into data someone must curate.
- **Free text without a separator convention.** Rejected: the day view must print the value,
  and two rooms would end up displaying "Projector; Whiteboard" and "whiteboard, projector"
  with nothing to say which is intended.
- **Leaving the catalogue's size open until implementation.** Rejected: every environment
  seeds the same catalogue (ADR-0009), so its size and the number of Restricted rooms are
  facts the tests and the seed share.

## Consequences

- A Room's equipment can only change by editing the seed and shipping a release, like every
  other catalogue field.
- Because nothing validates the value, a malformed seed value is a data error visible on the
  day view rather than a startup failure; the seed is the place to keep it tidy.
- Three of the eight Rooms are Restricted, so the "Students cannot book a Restricted room"
  test has rows to depend on in every environment (ADR-0009).
- The field's format does not affect the booking rules at all: no rule may read `equipment`,
  which keeps ADR-0009's "bookable by role, never by contents" true by construction.

===== 0019-self-registration-replaces-expired-activation-link.md =====
# Registering again replaces the Activation link of an inactive account

_Clarifies [ADR-0001](0001-identity-and-role-based-access.md): what a self-registered User does when their Activation link expires._

A person who self-registered and never activated may self-register again with the same email
address. The account is the one that already exists �?" not a second account �?" and the new
registration issues a fresh **Activation link** that replaces the old one, which stops
working. The account stays a `STUDENT`, as self-registration always produces (ADR-0001).

This exists because ADR-0014's resend is confined to accounts an **Administrator** created:
a self-registered person whose 24-hour link expired would otherwise have no in-app path at
all, and an account nobody can activate is a dead end with no administrator able to fix it.

## Considered Options

- **Let the old link live alongside the new one.** Rejected: two live links for one account
  means two ways in from one mailbox, and ADR-0014 already fixed one live link as the rule
  for resends.
- **Keep the expired link and report it as expired.** Rejected: it tells the person what they
  already know and leaves them with nothing to do; the address is unproven, so re-registering
  costs nothing that was not already unproven.
- **An Administrator resend for self-registered accounts too.** Rejected: it would make a
  public, self-service path depend on an administrator's attention, and ADR-0014 scoped the
  administrator's resend to accounts the administrator created.
- **Create a second account for the same address.** Rejected: two rows for one person, one of
  them unreachable, and "does this person already have an account?" becomes unanswerable
  (ADR-0014).

## Consequences

- The replacement applies only while the account is inactive; re-registering with an address
  that has already activated is not settled by this decision and must not be treated as a
  licence to reset anyone's password.
- Each new registration kills the previous link, so a person who registers twice and opens
  the older email finds it dead �?" the newest link is the only way in.
- Only the mailbox holder can drive this, which keeps ADR-0001's rule that no one but the
  User ever knows the password.
- The account row keeps its creation identity, so once activated its Booking history and role
  are unaffected by however many registrations preceded it.

===== 0020-bootstrap-administrator-from-environment.md =====
# Bootstrap administrator: environment or refuse startup

_Clarifies [ADR-0001](0001-identity-and-role-based-access.md): what "startup must refuse a state where an administrator is expected but absent" means in operation._

At startup the app checks whether the database holds an `ADMIN`. If it holds none, the
**Bootstrap administrator** is created from environment variables. If those variables are
missing while no `ADMIN` exists, startup is refused rather than completed without an
administrator. If an `ADMIN` already exists, the seed does not run and the variables are not
needed, because the account is never re-created and its credentials are never reset
(ADR-0001).

The refusal happens when the seed would be needed and cannot be performed. It is not a
warning and not a degraded mode: an app that starts with nobody able to create users or
assign roles is the state ADR-0001 says must not run.

## Considered Options

- **Start anyway and log a warning.** Rejected: the deployment then serves a timetable nobody
  can administer, and the first symptom is a person waiting for a staff account that cannot
  be created.
- **Fall back to a default account.** Rejected by ADR-0001: a committed credential is a
  published credential, and a default is a committed credential that also exists at runtime.
- **Require the variables on every boot.** Rejected: after the first start the account exists
  and the values are not used again, so demanding them would fail a restart for no reason and
  invite the values to be left lying around.

## Consequences

- A fresh deployment without the two environment values fails fast, at boot, with the reason �?"
  not at the first administrator action.
- Both values must be supplied together; half a credential is a missing credential.
- Once an `ADMIN` exists, the environment file may lose the values without affecting the app,
  which is consistent with "the credentials are never reset by the app".
- The refusal is a startup check beside the timezone check (ADR-0011, ADR-0017), so an
  operator reads one place when a deployment will not start.

===== 0021-forgotten-password-out-of-scope.md =====
# Forgotten passwords are out of scope for this version

_Extends [ADR-0015](0015-out-of-scope.md): one more thing this version deliberately does not do._

A **User** who forgets their password has no in-app way to regain access in this version.
There is no "forgot password" flow, no recovery email, no security questions and no
administrator reset �?" the last of these is already excluded by ADR-0001 and ADR-0014, where
no one but the User knows the password. Recovery is an operator action outside the app, with
database or environment access, exactly as ADR-0014 describes for a lost bootstrap
credential.

This ADR exists because ADR-0015 is a closed list in this repo and the decision was taken
after it was written; it is recorded as an extension rather than by editing ADR-0015.

## Considered Options

- **A mailed password-reset link.** Deferred rather than rejected: it is the obvious next
  step and it has the same shape as the Activation link (ADR-0001), which is why it is a
  candidate for a later iteration rather than a permanent refusal. It is not in this version.
- **An administrator-issued new password.** Rejected: it transfers a credential between two
  people, which ADR-0001 exists to prevent.
- **Recovery questions.** Rejected: they are a second, weaker credential with a support
  burden and no owner in the brief.

## Consequences

- A User who forgets their password loses access until an operator acts outside the app; the
  app cannot repair it and does not pretend to.
- The exposure is the same one ADR-0014 accepted for the bootstrap account, now stated for
  every User: the deliberate cost of "no one but the User knows the password".
- Adding a recovery flow later reopens this ADR, ADR-0001 and ADR-0015 together, because it
  is a second path to a password and a second use of mail.
- Nothing about the Booking history changes: an account that cannot sign in keeps its
  Bookings, and only the booker can cancel them (ADR-0008).

===== 0022-day-view-date-range.md =====
# The day view spans today to the end of the Booking horizon

_Clarifies [ADR-0012](0012-daily-availability-view.md): which dates the day view offers._

The day view's selectable range begins on today �?" the campus date, on the campus clock �?" and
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
- **A date picker with no range at all.** Rejected: "no range" means "no answer" �?" the user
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

===== 0023-pinned-postgresql-version.md =====
# Pinned PostgreSQL version is 17, read from Compose

PostgreSQL is pinned to major version 17 through the image `postgres:17` in `compose.yaml`.
Docker Compose reads that image directly, and the Testcontainers suite reads the same image
from `compose.yaml`, so the local database and the test database cannot drift to different
versions. Changing the pinned version is a change to `compose.yaml`, and every environment
and the test suite follow it together (ADR-0003).

## Considered Options

- **Duplicating the version in Compose and in the test code.** Rejected: two declarations
  can drift silently, which is exactly the failure ADR-0003 rules out.
- **Reading the image from the untracked environment file.** Rejected: the environment file
  holds datasource credentials and is absent from a clean checkout, while the pinned version
  must be in the source tree for CI and every developer.
- **Using a floating `postgres` tag.** Rejected: it would change the database under
  Compose and the tests without a commit.

## Consequences

- `compose.yaml` is the single place where the PostgreSQL version is declared.
- The Testcontainers suite does not hardcode an image; it starts `postgres:17` by reading
  `compose.yaml`.
- Upgrading PostgreSQL is a deliberate change to `compose.yaml` accompanied by new schema
  migrations and a test run.



**Tool: read**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\product-spec.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\docs\product-spec.md, lines 1-443
1: # Product specification: campus room booking
2: 
3: Derived from `docs/brief.md`, `GLOSSARY.md` and ADR-0001 to ADR-0022. The ADRs are
4: authoritative wherever this document and they disagree. Vocabulary is the glossary's,
5: exactly, including the terms it says to avoid.
6: 
7: ## Problem Statement
8: 
9: Rooms on campus are double-booked because there is no shared answer to "what is free and
10: whether it is mine to take". A student or staff member who wants a room has to ask around,
11: arrives to find it taken, and has no way to give a room back when plans change. Some rooms
12: are meant for staff only, and today nothing enforces that: whoever asks loudest takes the
13: room.
14: 
15: ## Solution
16: 
17: A signed-in web app around one shared timetable. The home screen shows one day, every
18: Room, and each Room's Occupied and Available intervals, so "what is free?" is answered
19: before the user types anything. From that view a user picks a Room and enters a start and
20: end on the 30-minute grid; the app refuses a Double booking or a Personal overlap with the
21: conflict named, and otherwise records the Booking. A user sees their own Bookings on one
22: screen, split into upcoming and past, and may cancel any Booking of theirs before its end.
23: Everyone else's Bookings appear only as Occupied. Three Roles separate what a user may
24: book: Students may not take a Restricted room, Staff and Administrators may. An
25: Administrator creates Users and assigns Roles, but never sees a password and never
26: touches another person's Booking.
27: 
28: ## User Stories
29: 
30: ### Registration and Activation
31: 
32: 1. As a visitor with an address on `etu.uae.ac.ma`, I want to self-register with nothing
33:    but my email address, so that I can become a User without waiting for an Administrator.
34: 2. As a visitor whose address is not exactly on `etu.uae.ac.ma`, I want registration to
35:    refuse me — never a suffix match — so that only campus people can register.
36: 3. As a newly created User, I want an Activation link mailed to my address, so that I prove
37:    the address is mine and set my own password.
38: 4. As a newly created User, I want the Activation link to work once and to expire, so that a
39:    forwarded email is not standing access to my User record.
40: 5. As a newly created User, I want the link to live 24 hours unless the app is configured
41:    otherwise, so that I have a realistic window to act.
42: 6. As a newly created User, I want the app to tell me the link is dead once it has been used
43:    or has expired, and to let me register again with the same address for a fresh link that
44:    replaces the old one, so that I can still join without an Administrator.
45: 7. As a person who has not activated, I want to be unable to sign in or book, so that
46:    nobody can act under my address before I have proven it.
47: 8. As a User, I want to sign in with my email address and password, so that the app knows
48:    who is booking.
49: 9. As a User, I want to change my own password, so that I control my credential alone.
50: 10. As a User, I want my password stored only as a hash, so that a database leak does not
51:     hand out credentials.
52: 
53: ### Bootstrap administrator
54: 
55: 11. As an operator, I want the Bootstrap administrator's email and password supplied by
56:     environment configuration, so that no credential is committed to the source tree.
57: 12. As an operator, I want the Bootstrap administrator created only when the database holds
58:     no Administrator, so that ordinary startups do not disturb it.
59: 13. As the Bootstrap administrator, I want later startups to leave my User record untouched — no
60:     re-creation and no reset — so that the password I set survives a restart.
61: 14. As the Bootstrap administrator, I want to change my own password after the first sign-in,
62:     so that the seeded value does not live forever.
63: 15. As an operator, I want startup refused when no Administrator exists and the environment
64:     variables for the Bootstrap administrator are missing, so that a deployment cannot quietly
65:     run with nobody able to administer it.
66: 
67: ### Roles and administration
68: 
69: 16. As an Administrator, I want to create a User on `uae.ac.ma` or `etu.uae.ac.ma` from an
70:     email address plus a Role, so that Staff Users can exist.
71: 17. As an Administrator, I want the person I create to activate through an Activation link,
72:     so that I never choose or learn their password.
73: 18. As an Administrator, I want to see a list of every User with their email address, Role
74:     and activation status, so that I can tell who exists before acting.
75: 19. As an Administrator, I want to search that list by email address, so that a typo does
76:     not create a second User for the same person.
77: 20. As an Administrator, I want to change a User's Role between Student and Staff, so that a
78:     person's access follows their job.
79: 21. As an Administrator, I want a promotion to keep the existing User, their password and
80:     their Booking history, so that nothing is lost when someone becomes Staff.
81: 22. As an Administrator, I want a promotion to send no email, so that a person with a
82:     working password is not given a second way in.
83: 23. As an Administrator, I want to resend the Activation email to a User I created that
84:     was never activated, so that an expired link is not a dead end.
85: 24. As an Administrator, I want resending to be repeatable without two live links existing,
86:     so that only the newest link can be used.
87: 25. As an Administrator, I want to demote a Staff member to Student instead of deleting
88:     them, so that revocation keeps the record and their Bookings still refer to a real
89:     person.
90: 26. As an Administrator, I want to see activation status in the list, so that "did they get
91:     in yet?" is a fact rather than a guess.
92: 27. As an Administrator, I want my own powers to be a Role, so that "may appoint Staff" and
93:     "may book a Restricted room" are never granted by the same switch.
94: 28. As a User, I want no registration path to grant Administrator, so that privilege cannot
95:     be taken from outside.
96: 
97: ### Room catalogue and Restricted rooms
98: 
99: 29. As a User, I want the app to offer a fixed Room catalogue, so that every deployment
100:     offers the same Rooms.
101: 30. As an operator, I want Rooms to arrive as seed data or a migration, so that a Room's
102:     name, building, Capacity, Equipment and Restricted status ship with a release.
103: 31. As an operator, I want no screen — for any Role, Administrator included — to create,
104:     edit, remove or reclassify a Room, so that the catalogue stays single-sourced.
105: 32. As a Student, I want to book any Room that is not a Restricted room, so that ordinary
106:     rooms are open to me.
107: 33. As a Staff member, I want to book any Room, including a Restricted room, so that
108:     staff-only space is available to me.
109: 34. As an Administrator, I want to book everything a Staff member can, so that administering
110:     the app does not cost me the ability to use it.
111: 35. As a Student, I want a clear refusal that names the restriction when I attempt a
112:     Restricted room, so that I understand it is not a mistake I can fix in the form.
113: 36. As a User, I want each Room's building, Capacity and Equipment shown in the day view, so
114:     that I can choose a Room that suits the session.
115: 37. As a User, I want Capacity and Equipment to be informational only, so that the size or
116:     contents of a Room never decide who may book it.
117: 38. As a User, I want a Restricted room to stay visible in the day view marked staff only,
118:     so that the timetable never hides a Room and then refuses me for asking.
119: 
120: ### Booking rules
121: 
122: 39. As a User, I want to enter a date, a start time and an end time, so that I claim exactly
123:     the interval I need.
124: 40. As a User, I want both ends to fall on 30-minute boundaries, so that the grid is the same
125:     for everyone and overlaps stay decidable.
126: 41. As a User, I want the duration calculated from my start and end rather than entered, so
127:     that the length can never disagree with the interval.
128: 42. As a User, I want any length from 30 minutes to 4 hours, so that a 50-minute session is
129:     neither padded nor refused.
130: 43. As a User, I want a Booking outside the Duration limit refused, so that the rule is
131:     enforced rather than advised.
132: 44. As an operator, I want the shortest and longest permitted Booking to be configuration,
133:     so that policy changes without a code change.
134: 45. As an operator, I want one Duration limit for every Room, so that no Room needs its own
135:     exception before the catalogue is even maintained.
136: 46. As a User, I want to book only a start still in the future, so that I am claiming a Room
137:     I can actually walk into.
138: 47. As a User, I want a start no more than 30 days away, so that "what is free" keeps
139:     meaning something.
140: 48. As an operator, I want the Booking horizon to be configuration, so that the campus can
141:     change it without a deploy.
142: 49. As a User, I want a Booking that has already started to keep occupying its Room until its
143:     end, so that an in-progress Booking is never treated as free.
144: 50. As a User, I want to enter, see and have judged every time in the Campus timezone, so that
145:     the time I typed is the time I get.
146: 51. As a User, I want no per-user timezone setting, so that "the same date" means one thing
147:     for the whole campus.
148: 52. As a User, I want a Booking to carry one date and to stay inside it, so that I never
149:     believe I hold a Room across midnight.
150: 
151: ### The two conflict rules
152: 
153: 53. As a User, I want a Double booking refused, so that a Room has one holder.
154: 54. As a User, I want a Booking that starts exactly when another ends to be accepted, so that
155:     back-to-back sessions need no gap.
156: 55. As a User, I want no buffer required between Bookings, so that a Room's day is not
157:     silently shortened.
158: 56. As a User, I want a Personal overlap refused in any Room, so that I am never booked into
159:     two places at once.
160: 57. As a User, I want my own touching Bookings allowed, so that moving from one Room to the
161:     next is ordinary use.
162: 58. As a User, I want to hold as many non-overlapping Bookings on a day as I like, so that a
163:     morning lecture and an afternoon study session both fit.
164: 59. As a User, I want the two refusals to say different things — that the Room is taken then,
165:     versus that I already have a Booking then — so that I know which one to change.
166: 60. As a User, I want the room rule enforced by the database as well as the app, so that two
167:     requests racing for the same interval cannot both be stored.
168: 61. As a User, I want the personal rule enforced the same way, so that a double-submitted
169:     form or a second open tab cannot leave me in two rooms.
170: 62. As a User, I want neither rule to admit an exception for any Role, so that availability
171:     never depends on who is asking.
172: 
173: ### Cancellation and the two lifecycle outcomes
174: 
175: 63. As the User who made the Booking, I want to cancel my Booking at any moment before its scheduled end,
176:     including after it has started, so that a meeting that finishes early gives the Room
177:     back.
178: 64. As the User who made the Booking, I want a Cancelled booking to stop occupying its Room, so that the
179:     released interval can be taken by someone else.
180: 65. As the User who made the Booking, I want a cancelled Booking to be impossible to cancel again, so that the
181:     record stays honest.
182: 66. As the User who made the Booking, I want my Booking to end normally once its end time passes, so that a
183:     session I used stays as the record that the Room was held.
184: 67. As the User who made the Booking, I want an Ended booking to be final, so that nothing changes it afterwards.
185: 68. As a User, I want my own Bookings on one screen split into upcoming and past, so that I
186:     can act on what is still ahead and read what I held before.
187: 69. As a User, I want the cancel action only on the upcoming group, so that I am not offered
188:     an action that cannot succeed.
189: 70. As a User, I want the past group to show cancelled and ended-normally Bookings
190:     differently, so that the distinction survives outside the database.
191: 71. As a User, I want my past Bookings not hidden, so that the record of a Room once held
192:     remains.
193: 72. As a Staff member or Administrator, I want no power to cancel, edit or reassign another
194:     User's Booking, so that my Role never makes me a moderator of other people's plans.
195: 73. As a User, I want a demoted Staff member to keep the Bookings they already hold,
196:     including in Restricted rooms, so that ownership is fixed at creation and not rewritten
197:     by a Role change.
198: 
199: ### Visibility as occupancy
200: 
201: 74. As a signed-in User, I want to see every Room and whether it is Available, so that I can
202:     find somewhere to work.
203: 75. As a signed-in User, I want another person's Booking to appear only as Occupied for its
204:     interval — no name, no Role, no contact details — so that I learn what I need without
205:     learning who goes where.
206: 76. As a User, I want the full details of my own Bookings, so that I can confirm what I hold.
207: 77. As a User, I want Staff and Administrators to see other people's Bookings the same way I
208:     do, so that visibility does not depend on Role.
209: 78. As a User, I want availability to be the only thing the timetable carries about someone
210:     else's Booking, so that the restriction lives in what the screen is given, not in what it
211:     chooses to print.
212: 79. As a User, I want the day view to require signing in, so that the timetable is not public.
213: 
214: ### Daily availability and collisions
215: 
216: 80. As a User, I want the home screen to take a date from today through the end of the
217:     Booking horizon — past dates not viewable — and show every Room with its Occupied and
218:     Available intervals for that day, so that the timetable answers "what is free?" directly.
219: 81. As a User, I want to choose a Room in that view and enter a start and end there, so that
220:     no search form stands between me and the timetable.
221: 82. As a User, I want a colliding request refused with the conflict named — which interval
222:     occupies the Room — so that I know what to move.
223: 83. As a User, I want my date and times to stay in the inputs after a refusal, so that I retry
224:     by changing one thing.
225: 84. As a User, I want the Room's Occupied bands shown beside the form after a refusal, so
226:     that I can pick a free interval without starting over.
227: 85. As a User, I want the app never to adjust my interval on my behalf, so that I never leave
228:     believing I hold 14:00–16:00 while the app stored 14:00–15:00.
229: 86. As a User, I want every refusal to be a new, explicit request on my part, so that I always
230:     know what I asked for and what I got.
231: 87. As a User, I want a successful Booking to confirm what I now hold, so that I do not have
232:     to re-read the timetable to find out.
233: 
234: ## Implementation Decisions
235: 
236: ### Shape of the app
237: 
238: - Three feature modules, organised by feature rather than by layer: one for identity
239:   (Users, Roles, Activation links, authentication, the Administrator's user list), one for
240:   Rooms (the catalogue, the Restricted flag, the day-availability read), one for Bookings
241:   (creation, the two conflict rules, cancellation, my-Bookings). The identity module is
242:   the boundary the booking code depends on: booking code receives an already-authenticated
243:   User (ADR-0001).
244: - Server-rendered Thymeleaf pages: sign-in, self-registration, activation, one Bookings
245:   screen (upcoming and past groups), the day view with its booking form, and the
246:   Administrator's user list. No JSON API is required by any ADR; the screens are the
247:   product.
248: - Spring Security owns authentication, password hashing and session handling. Every
249:   authorisation decision in the app is a Role check — never a check against a particular
250:   User — because the three Roles form a strict ladder: Administrator over Staff over
251:   Student, one Role per User (ADR-0001).
252: - Mail exists only to deliver Activation links: Spring Mail against Mailpit locally and a
253:   real SMTP host in deployment (ADR-0001, ADR-0015).
254: 
255: ### Identity and activation
256: 
257: - Two creation paths, both ending at Activation. Self-registration takes an email address and
258:   nothing else, is refused unless the domain is exactly `etu.uae.ac.ma`, and always produces
259:   an inactive Student. Administrator creation takes an email address plus a Role, and accepts
260:   exactly `uae.ac.ma` or `etu.uae.ac.ma`. Domains are matched as a whole, never as a suffix,
261:   so `mail.etu.uae.ac.ma` and `notetu.uae.ac.ma` are refused on both paths (ADR-0016).
262:   Neither path collects a password; no password exists until the person activates.
263: - The Activation link is single-use, time-limited (24 hours, configurable), and dead once
264:   used or expired. Resending replaces the live link rather than adding a second one
265:   (ADR-0014). A self-registered User who never activated re-registers with the same address:
266:   the account is the one that already exists — still a Student — and the new link replaces
267:   the old one, which stops working (ADR-0019). The Administrator never sees the link, the
268:   password or a way to transmit either.
269: - The Bootstrap administrator is seeded at startup from environment configuration only when
270:   the database holds no Administrator, and is never re-created or reset. If the variables are
271:   missing while no Administrator exists, startup is refused — fail fast, not a warning and
272:   not a degraded mode; once an Administrator exists the variables are not needed and need not
273:   be present (ADR-0020). The seed must be safe when two instances boot against an empty
274:   database at the same time (ADR-0002).
275: - The Administrator's user list is a list, an email search, a Role change between Student
276:   and Staff, creating a User, and resend of an Activation email for an
277:   Administrator-created User that was never activated. Promotion keeps the User, their
278:   password and their Bookings, and sends no mail. Nothing else exists: no deletion, no
279:   password viewing or reset, no second Administrator.
280: 
281: ### Rooms
282: 
283: - Rooms are seed data or a migration: `name`, `building`, `capacity`, `equipment`,
284:   `restricted`. The catalogue is fixed; no screen and no Role may change it. Because
285:   nothing in the app deletes a Room, removing a Room from the seed must not delete its row,
286:   or existing Bookings lose the Room they refer to (ADR-0009).
287: - The seed catalogue is the eight Rooms recorded in ADR-0018, three of them Restricted, and
288:   it is the same in every environment. It is the only place the question "which Rooms are
289:   special" is answered (ADR-0009, ADR-0018).
290: - `equipment` is one plain comma-separated text value, printed as it is stored — not a
291:   structured list, not a set of known items, and nothing parses, counts, validates or queries
292:   it (ADR-0018).
293: - Only `restricted` is consulted by a booking rule. `name`, `building`, `capacity` and
294:   `equipment` are display-only, with no filter, search or ranking implied (ADR-0009,
295:   ADR-0012).
296: - The restriction governs who may create a Booking, not who may keep one: a Room
297:   reclassified as Restricted does not cancel or truncate existing Bookings in it.
298: 
299: ### Bookings and time
300: 
301: - A Booking is (User, Room, start, end) where both ends are instants on the 30-minute grid
302:   in the Campus timezone. Duration is derived from start and end and is never stored or
303:   accepted as an input (ADR-0004).
304: - Validation on creation, in the Campus timezone: both ends on the 30-minute grid; duration
305:   within the configured Duration limit (30 minutes minimum — equal to the grid step — and 4
306:   hours maximum, both configuration, shared by every Room); start strictly in the future;
307:   start within the configured Booking horizon (30 days). The horizon is checked at creation
308:   only — a Booking never becomes invalid by ageing, and an in-progress Booking is never
309:   treated as Available (ADR-0005, ADR-0006).
310: - Two conflict rules, no Role exceptions, both checked on every creation path:
311:   - Double booking — same Room, intervals intersect because each starts before the other
312:     ends. A Booking starting exactly as another ends is allowed; no buffer (ADR-0010).
313:   - Personal overlap — same User, intervals intersect, regardless of Room. A User's own
314:     touching Bookings are allowed (ADR-0013).
315:   Both compare half-open intervals, both ignore Cancelled bookings, and both are enforced
316:   twice: the application refuses the request and PostgreSQL refuses the row, so a race
317:   between two writers cannot be accepted (ADR-0010, ADR-0013).
318: - Persistence: Bookings store absolute instants (`timestamptz`) so two identical wall-clock
319:   times on a clock-change night stay distinguishable; the Booking's date is derived in the
320:   Campus timezone. The schema needs a range type and `btree_gist` so the room constraint can
321:   combine Room equality with interval overlap; the same shape, keyed on User, gives the
322:   personal constraint. Both constraints exclude cancelled rows (ADR-0010, ADR-0011,
323:   ADR-0013).
324: - Cancellation writes a cancellation marker on the existing row; the row keeps its original
325:   interval and is not deleted. Whether a Booking has ended is decided by the clock, not by a
326:   stored transition: an Ended booking is simply an un-cancelled Booking whose end has
327:   passed. Cancelling is available only to the User who made the Booking, at any time before
328:   the end; Staff and Administrators have no such power over another's Booking (ADR-0008).
329: - The stored/derived distinction the user sees: the past group of the Bookings screen marks
330:   a Cancelled booking differently from one that ended normally (ADR-0008).
331: 
332: ### Time, reads and messages
333: 
334: - One Campus timezone — `Africa/Casablanca`, supplied as configuration — the same for every
335:   User. The grid, the horizon and "must start in the future" are all evaluated on that clock.
336:   No view may print a stored instant raw; display converts to campus time and the grid is
337:   laid out in campus time. Because a wrong zone shifts every Booking silently, the zone
338:   belongs beside the Bootstrap administrator in the startup checks (ADR-0011, ADR-0017).
339: - The day view is a read model: for each Room, the day's Occupied bands derived from other
340:   people's un-cancelled Bookings, plus building, Capacity and Equipment, and a staff-only
341:   marking for each Restricted room. Withholding everything else about those Bookings is a
342:   property of the read model, not of the template's discretion (ADR-0007, ADR-0012).
343: - The day view's dates run from today on the campus clock to the last date the Booking
344:   horizon reaches. Past dates are not viewable, the range is derived from the horizon
345:   configuration rather than fixed, and a date outside it is refused by the server as well as
346:   absent from the picker (ADR-0022). A Booking that started earlier and is still running
347:   stays Occupied on today's view until its end (ADR-0006).
348: - The booking form is on the day view. On a collision the response names the occupying
349:   interval and re-renders the form with the request's date and times intact and that Room's
350:   Occupied bands beside it. The app never adjusts a requested interval, never silently books
351:   the nearest free interval, and never offers gap suggestions in this version (ADR-0012).
352: - Refusals are distinct and specific: field validation, "the Room is restricted to Staff",
353:   "that Room is taken then", "you already have a Booking then" (ADR-0010, ADR-0013).
354: - Configuration values, all outside the source tree or at least outside the booking logic:
355:   datasource host/database/user/password, Bootstrap administrator email and password,
356:   Campus timezone (`Africa/Casablanca`), Duration limit minimum and maximum, Booking horizon,
357:   activation link lifetime, SMTP settings. The two Campus email domains are fixed by ADR-0016,
358:   not configured.
359: - PostgreSQL runs as a Docker Compose service with a named volume in development; the app
360:   cannot start without a database, and credentials live in an untracked environment file
361:   (ADR-0002).
362: 
363: ## Testing Decisions
364: 
365: - Good tests here assert observable behaviour: an HTTP request and the page or refusal it
366:   produces, and the availability a later request sees. Not internal method calls, not SQL
367:   fragments, not template structure.
368: - Seam 1 — the whole application over HTTP, against a throwaway PostgreSQL from Testcontainers
369:   with the seeded catalogue and the clock fixed in `Africa/Casablanca`. Catches what a user
370:   can and cannot do end to end: restriction by Role, visibility, both collision refusals,
371:   cancellation. Misses the race between two simultaneous writers, which no HTTP-level test can
372:   see, and it is the slow seam.
373: - Seam 2 — the database constraints, proven by persisting two overlapping Bookings without
374:   going through booking validation. Catches the rule for two simultaneous writers, which the
375:   application check cannot prove. Misses every rule the constraints do not encode — the grid,
376:   the Duration limit, the horizon — and says nothing about what the user is told
377:   (ADR-0010, ADR-0013).
378: - Seam 3 — plain unit tests of the booking rules with no database and no container: the
379:   30-minute grid, the Duration limit, the Booking horizon and "the start must be strictly in
380:   the future", all evaluated on the Campus clock. Catches the arithmetic and its boundaries —
381:   30 minutes, 4 hours, exactly 30 days — cheaply and per case. Misses persistence,
382:   concurrency, and everything a user sees.
383: - No H2 anywhere, in any layer: the overlap rule lives in PostgreSQL range semantics and
384:   locking, so a suite on another engine proves nothing (ADR-0003). The unit seam exists so
385:   that rules which need no database do not pay for one.
386: - Tests pin `Africa/Casablanca` explicitly rather than inheriting the machine default
387:   (ADR-0011, ADR-0017), and tests that lean on the Booking horizon or the Duration limit read
388:   the configured values rather than hardcoding them (ADR-0006).
389: - Tests that depend on the catalogue get their Rooms from the same seed every environment
390:   uses; three of the eight Rooms are Restricted, so the "Students cannot book a Restricted
391:   room" test has rows to depend on (ADR-0009, ADR-0018).
392: - Tests are written before the code, and `./mvnw verify` — which needs a Docker daemon —
393:   gate every commit (AGENTS.md, ADR-0003).
394: 
395: ## Out of Scope
396: 
397: Everything below was considered and left out deliberately; each is a candidate for a later
398: iteration and adding one reopens the ADR named (ADR-0015, extended by ADR-0021):
399: 
400: - Email notifications of any kind — booking confirmations, refusals, reminders. Mail exists
401:   only to deliver Activation links (ADR-0001).
402: - Recurring or series Bookings; a weekly Booking is made week by week within the Booking
403:   horizon (ADR-0004, ADR-0006).
404: - Searching or filtering Rooms by Capacity, building or Equipment; those fields are shown,
405:   never queried (ADR-0009, ADR-0012).
406: - Managing the Room catalogue in the app — no create, edit or delete screen for any Role
407:   (ADR-0009).
408: - Deleting Users, or viewing and resetting passwords; revocation is demotion to Student
409:   (ADR-0001, ADR-0014).
410: - Minting additional Administrators; the Bootstrap administrator is the only one (ADR-0001,
411:   ADR-0014).
412: - Per-user timezones (ADR-0011).
413: - Buffers between Bookings; touching Bookings are allowed (ADR-0010).
414: - Administrators cancelling or editing other people's Bookings, including no-shows
415:   (ADR-0008).
416: - Anonymous browsing; the day view requires signing in (ADR-0007).
417: - Bookings that cross midnight (ADR-0004).
418: - Suggesting free gaps or adjusting a requested interval automatically (ADR-0012).
419: - Analytics, exports and reporting on room usage.
420: - Forgotten passwords — no "forgot password" flow, no recovery email, no recovery questions,
421:   and no administrator reset. Recovery is an operator action outside the app (ADR-0021).
422: 
423: ## Further Notes
424: 
425: Still undecided, and deliberately not filled in here:
426: 
427: 1. **The pinned PostgreSQL version** — ADR-0003 requires one version, pinned in one place and
428:    used by both the Compose service and the tests, but names none. Choosing it belongs with
429:    the schema work, because the range type and `btree_gist` behaviour are exactly what the
430:    suite proves (ADR-0010).
431: 2. **The visual and accessibility details of the day view** — ADR-0012 fixes what the screen
432:    must carry (every Room, its Occupied and Available bands, building, Capacity, Equipment,
433:    the staff-only marking) and what it must withhold, but not its layout, styling, labels or
434:    keyboard and screen-reader behaviour.
435: 
436: Two naming points that follow from the glossary rather than from a new decision:
437: 
438: - The lifecycle outcomes are a Cancelled booking and an Ended booking. `GLOSSARY.md` lists
439:   "completed booking" under _Avoid_ for Ended booking, so any status value, screen label or
440:   test name should say ended, not completed.
441: - The glossary's _Avoid_ lists for Double booking and Personal overlap are "conflict",
442:   "clash", "collision" and similar, while the ADRs use "conflict" as ordinary prose. The
443:   domain vocabulary for these rules is Double booking and Personal overlap.

---

## Assistant

_Thinking:_

Now let me get the GitHub issues. `gh issue list --state all`.

Also need to check code state maybe, and docs/brief.md, docs/log.md, docs/warmup.md. Let me check issues first.

**Tool: shell**

**Input:**
```json
{
  "command": "gh issue list --state all --limit 100 --json number,title,state,labels,milestone | ConvertFrom-Json | Sort-Object number | Format-Table number, state, title -AutoSize"
}
```


number state  title                                                                   
------ -----  -----                                                                   
    14 OPEN   Day view visual and accessibility pass                                  
    13 OPEN   Administrator: role change and resending an Activation link             
    12 OPEN   My Bookings, and cancelling my own                                      
    11 OPEN   Personal overlap refused, in the app and in PostgreSQL                  
    10 OPEN   Double booking refused, in the app and in PostgreSQL                    
     9 OPEN   Restricted rooms follow the Role                                        
     8 OPEN   Book a Room from the day view                                           
     7 OPEN   The day view: one day, every Room, Occupied and Available               
     6 OPEN   Administrator: the user list, search, and creating a User with a Role   
     5 OPEN   A dead Activation link is not a dead end                                
     4 OPEN   Self-registration and Activation for a Student                          
     3 OPEN   Bootstrap administrator, sign-in, and the startup checks                
     2 CLOSED Walking skeleton: the Room catalogue on the home screen, from PostgreSQL
     1 OPEN   Product specification: campus room booking                              




**Tool: read**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\brief.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\docs\brief.md, lines 1-1
1: We need a simple way for students and staff to book rooms on campus. Today rooms get double-booked all the time and nobody knows who has a room. People should be able to see what is free, book it, and cancel if their plans change. Some rooms are special and not everyone should be able to book them. It has to be easy to use.

---

## Assistant

_Thinking:_

Let me read the issues in detail (bodies) — especially #2 closed, #1, and the key ones. Also read docs/log.md, docs/warmup.md, docs/agents/domain.md and issue-tracker.md to understand workflow conventions.

Let me fetch issue bodies via gh.

**Tool: shell**

**Input:**
```json
{
  "command": "foreach ($n in 1..14) { Write-Output \"===== ISSUE #$n =====\"; gh issue view $n --json number,title,state,body,labels | ConvertFrom-Json | ForEach-Object { $_.title; $_.body } }"
}
```

===== ISSUE #1 =====
Product specification: campus room booking
# Product specification: campus room booking

Derived from `docs/brief.md`, `GLOSSARY.md` and ADR-0001 to ADR-0022. The ADRs are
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

===== ISSUE #2 =====
Walking skeleton: the Room catalogue on the home screen, from PostgreSQL
## Parent

Product specification: campus room booking (#1)

## What to build

A walking skeleton that proves the whole stack: `docker compose up` gives PostgreSQL with a
named volume, the app reads from it, and the home page lists the eight seeded Rooms with
their building, Capacity, Equipment and staff-only marking. No booking yet — the point is
that Compose, the schema, the seed, the page and the first Testcontainers test all exist and
agree on one pinned PostgreSQL version.

## Acceptance criteria

- [ ] `docker compose up` starts PostgreSQL 17 (image `postgres:17`) with a named volume, so data survives container recreation; datasource credentials come from an untracked environment file, never the source tree (ADR-0002).
- [ ] A new ADR-0023 records the pinned PostgreSQL version 17 as the one place both Docker Compose and the Testcontainers tests read it, so the two cannot drift (ADR-0003).
- [ ] H2 is gone from the build and the app: no H2 dependency, no H2 console, no in-memory database in any layer (ADR-0003).
- [ ] The eight Rooms of ADR-0018 are seeded as data with `name`, `building`, `capacity`, `equipment` and `restricted`; three of them are Restricted rooms; every environment gets the same catalogue.
- [ ] Re-running the seed does not delete a Room row that is absent from the seed, so existing Bookings never lose their Room (ADR-0009).
- [ ] The home page lists all eight Rooms with name, building, Capacity and Equipment, and marks each Restricted room as staff only.
- [ ] Equipment is printed exactly as stored, as one comma-separated text value; nothing parses, counts, validates or queries it (ADR-0018).
- [ ] No screen, for any Role, creates, edits, removes or reclassifies a Room (ADR-0009).
- [ ] The first Testcontainers test starts PostgreSQL from the pinned image and asserts over HTTP that the home page shows the eight seeded Rooms (ADR-0003).
- [ ] The app refuses to start without a database (ADR-0002).
- [ ] GitHub Actions runs `./mvnw verify` with a Docker daemon available and the job passes; this is the first CI run of the Testcontainers suite (ADR-0003).

===== ISSUE #3 =====
Bootstrap administrator, sign-in, and the startup checks
## Parent

Product specification: campus room booking (#1)

## What to build

A signed-in app with a Bootstrap administrator. Startup decides whether an Administrator
exists: if none does, it creates one from environment configuration, and if the configuration
is missing it refuses to start. Sign-in is email address plus password through Spring
Security, and every signed-in User can change their own password — which is how the Bootstrap
administrator replaces the seeded value.

## Acceptance criteria

- [ ] The Bootstrap administrator is created at startup from environment configuration only when the database holds no Administrator; email and password are both required together (ADR-0020).
- [ ] Startup is refused, with the reason, when no Administrator exists and the variables are missing; not a warning and not a degraded mode (ADR-0020).
- [ ] Later startups leave an existing Administrator untouched: no re-creation, no reset (ADR-0001, ADR-0020).
- [ ] Creating the Bootstrap administrator is safe when two instances boot against an empty database at the same time (ADR-0002).
- [ ] A User signs in with their email address and password; passwords are stored only as hashes.
- [ ] Sign-in refuses a User who has not activated.
- [ ] Any signed-in User can change their own password, not only the Administrator (ADR-0001).
- [ ] The Campus timezone is checked at startup beside the Bootstrap administrator; a missing or invalid zone refuses startup (ADR-0011, ADR-0017).
- [ ] Tests pin `Africa/Casablanca` explicitly and never inherit the machine default (ADR-0011, ADR-0017).
- [ ] Every authorisation decision is a Role check, never a check against a particular User (ADR-0001).

===== ISSUE #4 =====
Self-registration and Activation for a Student
## Parent

Product specification: campus room booking (#1)

## What to build

A visitor with a campus student address joins without an Administrator: they self-register
with nothing but their email address, receive an Activation link by mail, and set their own
first password through it. Until Activation the account cannot be used. After Activation the
person signs in normally.

## Acceptance criteria

- [ ] Self-registration takes an email address and nothing else; an `etu.uae.ac.ma` address produces an inactive Student (ADR-0001, ADR-0016).
- [ ] The Campus email domain is matched as a whole, never as a suffix: `mail.etu.uae.ac.ma`, `notetu.uae.ac.ma` and `example.com` are refused (ADR-0016).
- [ ] One Activation link is mailed to the address; Mailpit locally, a real SMTP host in deployment (ADR-0001).
- [ ] The Activation link is single-use: it sets the first password and is dead immediately afterwards; a second use reports it dead.
- [ ] The Activation link lives 24 hours by default, configurable.
- [ ] Before Activation the User can neither sign in nor book.
- [ ] Activation does not sign the person in; after setting a password the person signs in normally.
- [ ] No registration path produces a Staff member or an Administrator (ADR-0001, ADR-0016).
- [ ] Registration collects no password before Activation, and the stored password is a hash.

===== ISSUE #5 =====
A dead Activation link is not a dead end
## Parent

Product specification: campus room booking (#1)

## What to build

An expired or already-used Activation link is a clear dead end rather than a dead account:
the app says the link is dead, and the person re-registers with the same address to get a
fresh link that replaces the old one. Only the newest link works.

## Acceptance criteria

- [ ] An expired Activation link is reported as dead, naming that it has expired rather than showing a generic error.
- [ ] An already-used Activation link is reported as dead.
- [ ] Re-registering with the same address while the account is inactive reuses that account — not a second one — and it stays a Student (ADR-0019).
- [ ] The new registration issues a fresh Activation link that replaces the previous one, which stops working; only the newest link can be used (ADR-0019).
- [ ] The account keeps its creation identity, so a later Activation is unaffected by how many registrations preceded it (ADR-0019).
- [ ] Re-registering an address that has already activated never resets that User's password or hands out access; ADR-0019 settles only the inactive case, and this must not become a password reset.
- [ ] Tests can drive expiry by configuration rather than by waiting 24 hours.

===== ISSUE #6 =====
Administrator: the user list, search, and creating a User with a Role
## Parent

Product specification: campus room booking (#1)

## What to build

The Administrator's user list: every User with email address, Role and activation status,
searchable by email address, plus creation of a User from an email address and a Role. The
person the Administrator creates activates through the same Activation link, so the
Administrator never chooses or learns a password.

## Acceptance criteria

- [ ] The screen lists every User with their email address, Role and activation status (ADR-0014).
- [ ] The list can be searched by email address, so a typo shows no match instead of prompting a duplicate (ADR-0014).
- [ ] An Administrator creates a User from an address on `uae.ac.ma` or `etu.uae.ac.ma` plus a Role of Student or Staff (ADR-0016).
- [ ] An address on any other domain is refused, and the domain is matched as a whole, never as a suffix (ADR-0016).
- [ ] The created User is inactive and activates through an Activation link; the Administrator chooses no password and never sees the link or the password (ADR-0001).
- [ ] No path creates an Administrator; there is no deletion, no password viewing and no password reset (ADR-0014).
- [ ] Only an Administrator reaches the screen; every other Role is refused by a Role check (ADR-0001).

===== ISSUE #7 =====
The day view: one day, every Room, Occupied and Available
## Parent

Product specification: campus room booking (#1)

## What to build

The home screen becomes the day view: one date, every Room, and each Room's Occupied and
Available intervals for that day. Other people's Bookings appear only as occupancy, and the
Room's building, Capacity, Equipment and staff-only marking are shown so the timetable is
where a Room is chosen. This ticket delivers the read model and the page behind sign-in; the
booking form is the next ticket and the visual pass is a later human ticket.

## Acceptance criteria

- [ ] The day view requires signing in; an unauthenticated request is refused (ADR-0007).
- [ ] The date range runs from today on the Campus clock to the last date the Booking horizon reaches; past dates are absent from the picker (ADR-0022).
- [ ] A date outside the range is refused by the server as well as absent from the picker (ADR-0022).
- [ ] The range is derived from the Booking horizon configuration, so changing the horizon moves its end (ADR-0006, ADR-0022).
- [ ] Every Room appears with its name, building, Capacity and Equipment, and each Restricted room is marked staff only and never hidden (ADR-0012).
- [ ] Each Room shows its Occupied bands for the day, derived from other Users' un-cancelled Bookings; the rest of the day is Available.
- [ ] No name, Role, contact detail or Booking identity of another User appears anywhere in the response; withholding is a property of the read model, not of the template (ADR-0007).
- [ ] A Booking that started before today and is still running stays Occupied on today's view until its end (ADR-0006).
- [ ] Times are laid out and displayed in the Campus timezone; no stored instant is printed raw (ADR-0011).
- [ ] Staff and Administrators see other Users' Bookings exactly as everyone else does (ADR-0007).

===== ISSUE #8 =====
Book a Room from the day view
## Parent

Product specification: campus room booking (#1)

## What to build

A User chooses a Room in the day view and enters a date, a start and an end on the 30-minute
grid. The app checks the grid, the Duration limit, the future and the Booking horizon, records
the Booking, and confirms what the User now holds. Everyone else sees that interval as
Occupied.

## Acceptance criteria

- [ ] The booking form is on the day view: a User picks a Room there and enters date, start and end, with no search form in between (ADR-0012).
- [ ] Both ends must fall on the 30-minute grid; an off-grid time is refused (ADR-0004).
- [ ] Duration is calculated from start and end and is never an input; a requested length outside the configured Duration limit is refused (ADR-0005).
- [ ] The Duration limit is configuration, shared by every Room, with the minimum equal to the grid step (ADR-0005).
- [ ] A start that is not strictly in the future on the Campus clock is refused (ADR-0006).
- [ ] A start beyond the configured Booking horizon is refused (ADR-0006).
- [ ] A Booking carries one date and stays inside it; an interval crossing midnight cannot be expressed (ADR-0004).
- [ ] A successful Booking confirms what the User now holds, without the User re-reading the timetable.
- [ ] The new Booking appears as Occupied to other signed-in Users.
- [ ] Bookings store absolute instants and their date is derived in the Campus timezone (ADR-0011).
- [ ] Field validation refusals are distinct from the two overlap refusals.

===== ISSUE #9 =====
Restricted rooms follow the Role
## Parent

Product specification: campus room booking (#1)

## What to build

Restricted rooms follow the Role: a Student is refused with a message that names the
restriction, while Staff and Administrators book the same Room without ceremony. The
restriction stays visible in the day view, and nothing about a Room's Capacity or Equipment
changes who may book it.

## Acceptance criteria

- [ ] A Student attempting to book a Restricted room is refused with a message naming the restriction, distinguishable from field validation and from the two overlap refusals (ADR-0012).
- [ ] A Staff member can book a Restricted room (ADR-0001).
- [ ] An Administrator can book everything a Staff member can (ADR-0001).
- [ ] A Restricted room remains visible in the day view, marked staff only, so the timetable never hides a Room and then refuses the request (ADR-0012).
- [ ] Capacity and Equipment never decide who may book; only the restricted flag is consulted (ADR-0009).
- [ ] Reclassifying a Room does not cancel or truncate Bookings already made in it; the restriction governs creation, not ownership (ADR-0009).
- [ ] The rule has no exception for any Role, and the refusal leaves the requested date and times in the form.

===== ISSUE #10 =====
Double booking refused, in the app and in PostgreSQL
## Parent

Product specification: campus room booking (#1)

## What to build

A Double booking is refused, in the application and in PostgreSQL. The refusal names the
interval that occupies the Room, the form comes back with the requested date and times intact
and that Room's Occupied bands beside it, and the requested interval is never adjusted. A
Booking that starts exactly as another ends is accepted.

This ticket also introduces the cancellation marker column, because the constraint has to
exclude Cancelled rows; nothing writes that marker until the cancellation ticket.

## Acceptance criteria

- [ ] Two Bookings on the same Room whose intervals overlap are refused; the refusal names the interval that occupies the Room (ADR-0010).
- [ ] Intervals are compared half-open: each starts before the other ends (ADR-0010).
- [ ] A Booking that starts exactly as another ends is accepted, and no buffer is required (ADR-0010).
- [ ] The rule has no exception for any Role (ADR-0010).
- [ ] PostgreSQL enforces the same rule with an exclusion constraint on Room over a range type, using `btree_gist` (ADR-0010).
- [ ] At the database-constraint seam, persisting two overlapping Bookings directly — bypassing application validation — has the second one rejected.
- [ ] The constraint excludes Cancelled rows; this is proven at the database-constraint seam by persisting a Cancelled row directly and showing a new overlapping Booking is accepted, because no screen can cancel before the cancellation ticket.
- [ ] On a refusal the form re-renders with the requested date and times intact and that Room's Occupied bands beside it (ADR-0012).
- [ ] The app never adjusts the requested interval, never books the nearest free interval, and never suggests free gaps (ADR-0012).
- [ ] Every refusal is a new, explicit request on the User's part; nothing is booked on their behalf.

===== ISSUE #11 =====
Personal overlap refused, in the app and in PostgreSQL
## Parent

Product specification: campus room booking (#1)

## What to build

A Personal overlap is refused, in the application and in PostgreSQL: a User cannot be booked
into two places at once. The refusal says the User already has a Booking then, which is a
different message from the Double booking one. A User's own touching Bookings are accepted,
and a User may hold as many non-overlapping Bookings on a day as they like.

## Acceptance criteria

- [ ] A Booking that overlaps an existing un-cancelled Booking of the same User, in any Room, is refused (ADR-0013).
- [ ] The refusal says the User already has a Booking then, and is a different message from the Double booking refusal (ADR-0010, ADR-0013).
- [ ] A User's own touching Bookings are accepted, and no buffer is required (ADR-0013).
- [ ] A User may hold several non-overlapping Bookings on the same day, in different Rooms.
- [ ] The rule has no exception for any Role (ADR-0013).
- [ ] PostgreSQL enforces the same rule with a second exclusion constraint of the same shape, keyed on User, using `btree_gist` (ADR-0013).
- [ ] At the database-constraint seam, persisting two overlapping Bookings of one User directly — bypassing application validation — has the second one rejected.
- [ ] The constraint excludes Cancelled rows, proven at the database-constraint seam by persisting a Cancelled row directly and showing the overlapping Booking is then accepted, because no screen can cancel before the cancellation ticket.
- [ ] Both rules are checked on every creation path.

===== ISSUE #12 =====
My Bookings, and cancelling my own
## Parent

Product specification: campus room booking (#1)

## What to build

One screen with the signed-in User's own Bookings, split into upcoming and past. A Booking can
be cancelled by its booker at any moment before its end, including after it has started, and
the released interval becomes Available to everyone else. Past Bookings stay visible and show
the difference between a Cancelled booking and one that ended normally.

## Acceptance criteria

- [ ] The User's own Bookings appear on one screen, split into an upcoming group and a past group (ADR-0008).
- [ ] The cancel action appears only on the upcoming group (ADR-0008).
- [ ] The booker can cancel at any moment before the scheduled end, including after the start (ADR-0008).
- [ ] Cancellation writes a marker on the existing row; the row is not deleted and keeps its original interval (ADR-0008).
- [ ] A Cancelled booking stops occupying its Room: the released interval shows as Available in the day view.
- [ ] A Cancelled booking cannot be cancelled again.
- [ ] An Ended booking is simply an un-cancelled Booking whose end has passed; no stored transition decides it, and it is final.
- [ ] The past group marks a Cancelled booking differently from one that ended normally (ADR-0008).
- [ ] Past Bookings are never hidden.
- [ ] No Staff member or Administrator can cancel, edit or reassign another User's Booking, and no such action is offered to them (ADR-0008).
- [ ] A User sees the full details of their own Bookings, and only their own (ADR-0007).

===== ISSUE #13 =====
Administrator: role change and resending an Activation link
## Parent

Product specification: campus room booking (#1)

## What to build

The Administrator changes a User's Role between Student and Staff without disturbing the
User, their password or their Bookings, and resends the Activation email to a User they
created who never activated. Promotion sends no mail; demotion is revocation and keeps the
record, including the Bookings the person already holds.

## Acceptance criteria

- [ ] An Administrator changes a User's Role between Student and Staff (ADR-0014).
- [ ] A promotion keeps the same User, their password and their Booking history, and sends no email (ADR-0014).
- [ ] A demotion to Student is revocation instead of deletion, and the Bookings already held — including in Restricted rooms — stay theirs (ADR-0014).
- [ ] Role changes do not touch existing Bookings, because ownership is fixed at creation.
- [ ] An Administrator resends the Activation email to a User they created who never activated (ADR-0014).
- [ ] Resending is repeatable and only the newest Activation link is live (ADR-0014).
- [ ] No resend is offered for a User who has already activated.
- [ ] Nothing else exists: no deletion, no password viewing or reset, and no way to mint a second Administrator (ADR-0014).
- [ ] Only an Administrator reaches these actions; every other Role is refused by a Role check.

===== ISSUE #14 =====
Day view visual and accessibility pass
## Parent

Product specification: campus room booking (#1)

## What to build

The day view's visual and accessibility details, which the specification deliberately leaves
open: layout, hierarchy, labels, and the keyboard and screen-reader behaviour of the Occupied
and Available bands, the staff-only marking and the refusal rendering. A person decides these
and the decision is recorded in the repo, so later work does not re-litigate it.

## Acceptance criteria

- [ ] The day view's layout, hierarchy and labels are decided and recorded in the repo, covering every Room with its Occupied and Available bands, building, Capacity, Equipment and the staff-only marking (ADR-0012).
- [ ] The date picker and every Room's booking form are reachable and operable by keyboard alone, with a visible focus indicator.
- [ ] Occupied and Available bands are exposed to assistive technology as intervals in Campus time, not as decorative colour blocks.
- [ ] A refusal — the Double booking and Personal overlap messages and the restricted-room refusal — is announced to assistive technology, with the requested date and times intact and the Room's Occupied bands beside the form (ADR-0012).
- [ ] The staff-only marking is perceivable without relying on colour alone.
- [ ] No information about another User's Booking beyond occupancy appears in the markup, labels or accessible names (ADR-0007).
- [ ] The recorded decision is specific enough that a later ticket can change the view without reopening the question.



**Tool: read**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\agents\\domain.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\docs\agents\domain.md, lines 1-51
1: # Domain Docs
2: 
3: How the engineering skills should consume this repo's domain documentation when exploring the codebase.
4: 
5: ## Before exploring, read these
6: 
7: - **`GLOSSARY.md`** at the repo root, or
8: - **`GLOSSARY-MAP.md`** at the repo root if it exists: it points at one `GLOSSARY.md` per context. Read each one relevant to the topic.
9: - **`docs/adr/`**: read ADRs that touch the area you're about to work in. In multi-context repos, also check `src/<context>/docs/adr/` for context-scoped decisions.
10: 
11: If any of these files don't exist, **proceed silently**. Don't flag their absence; don't suggest creating them upfront. The `/domain-modeling` skill (reached via `/grill-with-docs` and `/improve-codebase-architecture`) creates them lazily when terms or decisions actually get resolved.
12: 
13: ## File structure
14: 
15: Single-context repo (most repos):
16: 
17: ```
18: /
19: ├── GLOSSARY.md
20: ├── docs/adr/
21: │   ├── 0001-event-sourced-orders.md
22: │   └── 0002-postgres-for-write-model.md
23: └── src/
24: ```
25: 
26: Multi-context repo (presence of `GLOSSARY-MAP.md` at the root):
27: 
28: ```
29: /
30: ├── GLOSSARY-MAP.md
31: ├── docs/adr/                          ← system-wide decisions
32: └── src/
33:     ├── ordering/
34:     │   ├── GLOSSARY.md
35:     │   └── docs/adr/                  ← context-specific decisions
36:     └── billing/
37:         ├── GLOSSARY.md
38:         └── docs/adr/
39: ```
40: 
41: ## Use the glossary's vocabulary
42: 
43: When your output names a domain concept (in an issue title, a refactor proposal, a hypothesis, a test name), use the term as defined in `GLOSSARY.md`. Don't drift to synonyms the glossary explicitly avoids.
44: 
45: If the concept you need isn't in the glossary yet, that's a signal: either you're inventing language the project doesn't use (reconsider) or there's a real gap (note it for `/domain-modeling`).
46: 
47: ## Flag ADR conflicts
48: 
49: If your output contradicts an existing ADR, surface it explicitly rather than silently overriding:
50: 
51: > _Contradicts ADR-0007 (event-sourced orders), but worth reopening because…_

---

## Assistant

_Thinking:_

Now let me check the codebase state, the issue-tracker doc, log.md, warmup.md, and pom.xml / code structure. Facts matter: what exists in code, whether H2 is there, how many classes, etc. Also whether Mailpit/docker exists.

Let me read issue-tracker.md, docs/log.md, docs/warmup.md, and check the source tree + pom.

**Tool: read**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\agents\\issue-tracker.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\docs\agents\issue-tracker.md, lines 1-50
1: # Issue tracker: GitHub
2: 
3: Issues and specs for this repo live as GitHub issues. Use the `gh` CLI for all operations.
4: 
5: ## Conventions
6: 
7: - **Create an issue**: `gh issue create --title "..." --body "..."`. Use a heredoc for multi-line bodies.
8: - **Read an issue**: `gh issue view <number> --json number,title,body,labels,comments`.
9: - **List issues**: `gh issue list --state open --json number,title,body,labels,comments --jq '[.[] | {number, title, body, labels: [.labels[].name], comments: [.comments[].body]}]'` with appropriate `--label` and `--state` filters.
10: - **Make an issue a sub-issue of a parent**: `gh issue create --parent <parent> ...`, or `gh issue edit <parent> --add-sub-issue <child>` afterwards (`gh` 2.94+). Older `gh`: `gh api --method POST repos/<owner>/<repo>/issues/<parent>/sub_issues -F sub_issue_id=<child-db-id>` (database id, as in **Blocking** below). Without sub-issues, put `Part of #<parent>` at the top of the child body.
11: - **Blocking**: GitHub's **native issue dependencies**, the canonical, UI-visible representation. Add an edge with `gh issue create --blocked-by <n>,<n> ...` or `gh issue edit <child> --add-blocked-by <blocker>` (`gh` 2.94+). Older `gh`: `gh api --method POST repos/<owner>/<repo>/issues/<child>/dependencies/blocked_by -F issue_id=<blocker-db-id>`, where `<blocker-db-id>` is the blocker's numeric **database id** (`gh api repos/<owner>/<repo>/issues/<n> --jq .id`, _not_ the `#number` or `node_id`). Where dependencies aren't available, fall back to a `Blocked by: #<n>, #<n>` line at the top of the child body. A ticket is unblocked when every blocker is closed.
12: - **Count open blockers**: `gh api repos/<owner>/<repo>/issues/<n> --jq .issue_dependencies_summary.blocked_by` (open blockers only; 0 means startable). `gh issue view <n> --json blockedBy` also lists closed blockers, so filter it: `--jq '[.blockedBy.nodes[] | select(.state == "OPEN")] | length'`.
13: - **Comment on an issue**: `gh issue comment <number> --body "..."`
14: - **Apply / remove labels**: `gh issue edit <number> --add-label "..."` / `--remove-label "..."`
15: - **Close**: post the explanation with `gh issue comment <number> --body "..."`, then `gh issue close <number>`. On an already-closed issue, `gh issue close --comment` drops the comment and still exits 0.
16: 
17: Infer the repo from `git remote -v`; `gh` does this automatically when run inside a clone.
18: 
19: File issues only into the user's own repo. Never file into `mattpocock/skills` (the repo these skills come from) unless the user owns it. In a fork, `gh` can default to the upstream parent, so before the first `gh issue create` of a session, check the target with `gh repo view --json nameWithOwner` and confirm it with the user if it is not their repo.
20: 
21: ## Pull requests as a triage surface
22: 
23: **PRs as a request surface: no.** _(Set to `yes` if this repo treats external PRs as feature requests; `/triage` reads this flag.)_
24: 
25: When set to `yes`, PRs run through the same labels and states as issues, using the `gh pr` equivalents:
26: 
27: - **Read a PR**: `gh pr view <number>`, then `gh pr view <number> --comments` (off a TTY, `--comments` prints only the comments, not the body), and `gh pr diff <number>` for the diff.
28: - **List external PRs for triage**: `gh api --paginate 'repos/{owner}/{repo}/pulls?state=open' --jq '.[] | select(.author_association | IN("OWNER","MEMBER","COLLABORATOR") | not) | {number, title, author: .user.login, author_association, labels: [.labels[].name]}'`.
29: - **Comment / label / close**: `gh pr comment`, `gh pr edit --add-label`/`--remove-label`, `gh pr close`.
30: 
31: GitHub shares one number space across issues and PRs, so a bare `#42` may be either: resolve with `gh pr view 42` and fall back to `gh issue view 42`.
32: 
33: ## When a skill says "publish to the issue tracker"
34: 
35: Create a GitHub issue.
36: 
37: ## When a skill says "fetch the relevant ticket"
38: 
39: Read it as in **Read an issue** above.
40: 
41: ## Wayfinding operations
42: 
43: Used by `/wayfinder`. The **map** is a single issue with **child** issues as tickets.
44: 
45: - **Map**: a single issue labelled `wayfinder:map`, holding the Notes / Decisions-so-far / Fog body. `gh issue create --label wayfinder:map`.
46: - **Child ticket**: an issue linked to the map as a GitHub sub-issue (see **Make an issue a sub-issue of a parent**). Where sub-issues aren't enabled, add the child to a task list in the map body and put `Part of #<map>` at the top of the child body. Labels: `wayfinder:<type>` (`research`/`prototype`/`grilling`/`task`). Once claimed, the ticket is assigned to the driving dev.
47: - **Blocking**: see **Blocking** under Conventions.
48: - **Frontier query**: list the map's open sub-issues with no assignee and no open blocker, in map order; the first wins. `gh api --paginate repos/{owner}/{repo}/issues/<map>/sub_issues --jq '.[] | select(.state == "open" and (.assignees | length) == 0 and .issue_dependencies_summary.blocked_by == 0) | "#\(.number) \(.title)"'`. Without sub-issues, read the children from the map's task list instead, and drop any with an assignee or an open issue in its `Blocked by` line.
49: - **Claim**: `gh issue edit <n> --add-assignee @me`, the session's first write.
50: - **Resolve**: `gh issue comment <n> --body "<answer>"`, then `gh issue close <n>`, then append a context pointer (gist + link) to the map's Decisions-so-far.

**Tool: read**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\log.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\docs\log.md, lines 1-14
1: \# Journal de bord
2: 
3: 
4: 
5: | Date | Étape / Ticket | Durée | Problèmes rencontrés |
6: 
7: | ---- | -------------- | ----- | -------------------- |
8: | 2026-12-09 | Étape 0 : skills | à estimer | Option OpenCode introuvable ; domain-modeling exclu puis réinstallé après lecture de grill-with-docs, règle ADR corrigée |
9: | 2026-12-12 | Étape 0 : Spring Boot + CI | à estimer | working-directory du CI ; projet déplacé à la racine ; port changé à 8083 |
10: | 2026-12-13 | Étape 1 : warm-up | 45 min | L'agent n'a posé aucune question et a fixé seul plusieurs décisions (voir docs/warmup.md) |
11: | 2026-12-15 | Étape 1 : grilling (Q1–Q27) | à estimer | 27 questions traitées ; décisions validées ; GLOSSARY.md (24 termes) et 14 ADR créés ; ADR finale sur le périmètre exclu à finaliser |
12: 
13: 
14: - 2026-12-18 | Étape 3 (tickets) | durée à compléter | Spec découpée en 13 tickets (#2 à #14) ; ticket « conflits » scindé en Double booking et Personal overlap ; label ready-for-human créé à la main ; 2 corrections de contenu (mot de passe pour tout utilisateur, activation sans connexion automatique)

---

## Assistant

_Thinking:_

Now let's inspect the actual code state. Key facts needed for grilling:
- What's implemented (issue #2 is closed — walking skeleton built with PostgreSQL).
- Whether H2 exists in pom, Spring Security, etc.
- Current test setup.

Let me look at the tree and pom.

**Tool: shell**

**Input:**
```json
{
  "command": "Get-ChildItem -Recurse -File -Path src, .github -ErrorAction SilentlyContinue | Select-Object -ExpandProperty FullName; Write-Output \"---- ROOT ----\"; Get-ChildItem -File | Select-Object Name; Write-Output \"---- POM ----\"; Get-Content pom.xml -Raw"
}
```

D:\My Projects\campus-room-booking-software-factory\src\main\java\edu\campus\booking\BookingApplication.java
D:\My Projects\campus-room-booking-software-factory\src\main\java\edu\campus\booking\room\Room.java
D:\My Projects\campus-room-booking-software-factory\src\main\java\edu\campus\booking\room\RoomCatalogue.java
D:\My Projects\campus-room-booking-software-factory\src\main\java\edu\campus\booking\room\RoomCatalogueController.java
D:\My Projects\campus-room-booking-software-factory\src\main\java\edu\campus\booking\room\RoomRepository.java
D:\My Projects\campus-room-booking-software-factory\src\main\resources\application.properties
D:\My Projects\campus-room-booking-software-factory\src\main\resources\data.sql
D:\My Projects\campus-room-booking-software-factory\src\main\resources\schema.sql
D:\My Projects\campus-room-booking-software-factory\src\main\resources\templates\room\catalogue.html
D:\My Projects\campus-room-booking-software-factory\src\test\java\edu\campus\booking\ApplicationClassTest.java
D:\My Projects\campus-room-booking-software-factory\src\test\java\edu\campus\booking\BookingApplicationTests.java
D:\My Projects\campus-room-booking-software-factory\src\test\java\edu\campus\booking\PostgresImage.java
D:\My Projects\campus-room-booking-software-factory\src\test\java\edu\campus\booking\room\RoomCatalogueHttpTest.java
D:\My Projects\campus-room-booking-software-factory\.github\workflows\ci.yml
---- ROOT ----

Name            
----            
.env.example    
.gitattributes  
.gitignore      
AGENTS.md       
compose.yaml    
GLOSSARY.md     
HELP.md         
mvnw            
mvnw.cmd        
pom.xml         
README.md       
skills-lock.json
---- POM ----
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>
	<parent>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>4.2.0</version>
		<relativePath/> <!-- lookup parent from repository -->
	</parent>
	<groupId>edu.campus</groupId>
	<artifactId>booking</artifactId>
	<version>0.0.1-SNAPSHOT</version>
	<name/>
	<description/>
	<url/>
	<licenses>
		<license/>
	</licenses>
	<developers>
		<developer/>
	</developers>
	<scm>
		<connection/>
		<developerConnection/>
		<tag/>
		<url/>
	</scm>
	<properties>
		<java.version>21</java.version>
	</properties>
	<dependencies>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-data-jpa</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-thymeleaf</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-validation</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-webmvc</artifactId>
		</dependency>

		<dependency>
			<groupId>org.postgresql</groupId>
			<artifactId>postgresql</artifactId>
			<scope>runtime</scope>
		</dependency>
		<dependency>
			<groupId>org.testcontainers</groupId>
			<artifactId>testcontainers-postgresql</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.testcontainers</groupId>
			<artifactId>testcontainers-junit-jupiter</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-data-jpa-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-thymeleaf-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-validation-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-webmvc-test</artifactId>
			<scope>test</scope>
		</dependency>
	</dependencies>

	<build>
		<plugins>
			<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
			</plugin>
		</plugins>
	</build>

</project>





---

## Assistant

_Thinking:_

Interesting: Spring Boot 4.2.0 with modular starters (webmvc, data-jpa-test, etc.). No Spring Security dependency yet, no H2, no Mail. Only room catalogue implemented.

Let me read the room code, schema.sql, data.sql, application.properties, compose.yaml, tests, CI to understand current state and migration cost.

**Tool: shell**

**Input:**
```json
{
  "command": "foreach ($f in @('src/main/resources/application.properties','src/main/resources/schema.sql','src/main/resources/data.sql','compose.yaml','.github/workflows/ci.yml','src/main/java/edu/campus/booking/room/Room.java','src/main/java/edu/campus/booking/room/RoomCatalogue.java','src/main/java/edu/campus/booking/room/RoomCatalogueController.java','src/main/java/edu/campus/booking/room/RoomRepository.java','src/main/java/edu/campus/booking/BookingApplication.java','src/test/java/edu/campus/booking/PostgresImage.java','src/test/java/edu/campus/booking/room/RoomCatalogueHttpTest.java','src/test/java/edu/campus/booking/BookingApplicationTests.java','src/test/java/edu/campus/booking/ApplicationClassTest.java','src/main/resources/templates/room/catalogue.html')) { Write-Output \"===== $f =====\"; Get-Content $f -Raw }"
}
```

===== src/main/resources/application.properties =====
spring.application.name=booking
server.port=8083

spring.config.import=optional:file:.env[.properties]

spring.datasource.url=jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.open-in-view=false

spring.sql.init.mode=always
spring.sql.init.schema-locations=classpath:schema.sql
spring.sql.init.data-locations=classpath:data.sql

===== src/main/resources/schema.sql =====
CREATE TABLE IF NOT EXISTS room (
    id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY,
    name TEXT NOT NULL UNIQUE,
    building TEXT NOT NULL,
    capacity INTEGER NOT NULL,
    equipment TEXT NOT NULL,
    restricted BOOLEAN NOT NULL
);

===== src/main/resources/data.sql =====
INSERT INTO room (name, building, capacity, equipment, restricted) VALUES
    ('Salle A1', 'Bloc A', 30, 'projecteur, tableau blanc, Wi-Fi', FALSE),
    ('Salle A2', 'Bloc A', 40, 'projecteur, tableau blanc, climatisation', FALSE),
    ('Salle B1', 'Bloc B', 20, 'tableau blanc, prises Ǹlectriques, Wi-Fi', FALSE),
    ('Salle de travail 1', 'Biblioth��que', 8, 'tableau blanc, prises Ǹlectriques', FALSE),
    ('Amphi 1', 'Bloc principal', 150, 'projecteur, syst��me audio, climatisation', FALSE),
    ('Labo informatique 1', 'Bloc C', 25, 'postes informatiques, projecteur, climatisation', TRUE),
    ('Salle de rǸunion', 'Administration', 12, 'Ǹcran interactif, visioconfǸrence, Wi-Fi', TRUE),
    ('Salle des professeurs', 'Administration', 15, 'projecteur, Wi-Fi, climatisation', TRUE)
ON CONFLICT (name) DO UPDATE SET
    building = EXCLUDED.building,
    capacity = EXCLUDED.capacity,
    equipment = EXCLUDED.equipment,
    restricted = EXCLUDED.restricted;

===== compose.yaml =====
services:
  postgres:
    image: postgres:17
    environment:
      POSTGRES_DB: ${DB_NAME}
      POSTGRES_USER: ${DB_USER}
      POSTGRES_PASSWORD: ${DB_PASSWORD}
    ports:
      - "${DB_PORT:-5432}:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U $$POSTGRES_USER -d $$POSTGRES_DB"]
      interval: 5s
      timeout: 5s
      retries: 10

volumes:
  postgres_data:

===== .github/workflows/ci.yml =====
name: CI

on:
  push:

jobs:
  verify:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - name: Set up JDK 21
        uses: actions/setup-java@v4
        with:
          java-version: '21'
          distribution: 'temurin'
          cache: maven
      - name: Make Maven wrapper executable
        run: chmod +x mvnw
      - name: Check Docker daemon
        run: docker info
      - name: Verify
        run: ./mvnw -B verify

===== src/main/java/edu/campus/booking/room/Room.java =====
package edu.campus.booking.room;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "room")
public class Room {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true, columnDefinition = "text")
	private String name;

	@Column(nullable = false, columnDefinition = "text")
	private String building;

	@Column(nullable = false)
	private int capacity;

	@Column(nullable = false, columnDefinition = "text")
	private String equipment;

	@Column(nullable = false)
	private boolean restricted;

	protected Room() {
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getBuilding() {
		return building;
	}

	public int getCapacity() {
		return capacity;
	}

	public String getEquipment() {
		return equipment;
	}

	public boolean isRestricted() {
		return restricted;
	}

}

===== src/main/java/edu/campus/booking/room/RoomCatalogue.java =====
package edu.campus.booking.room;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RoomCatalogue {

	private final RoomRepository rooms;

	public RoomCatalogue(RoomRepository rooms) {
		this.rooms = rooms;
	}

	public List<Room> rooms() {
		return rooms.findAllByOrderByIdAsc();
	}

}

===== src/main/java/edu/campus/booking/room/RoomCatalogueController.java =====
package edu.campus.booking.room;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RoomCatalogueController {

	private final RoomCatalogue roomCatalogue;

	public RoomCatalogueController(RoomCatalogue roomCatalogue) {
		this.roomCatalogue = roomCatalogue;
	}

	@GetMapping("/")
	public String homePage(Model model) {
		model.addAttribute("rooms", roomCatalogue.rooms());
		return "room/catalogue";
	}

}

===== src/main/java/edu/campus/booking/room/RoomRepository.java =====
package edu.campus.booking.room;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {

	List<Room> findAllByOrderByIdAsc();

}

===== src/main/java/edu/campus/booking/BookingApplication.java =====
package edu.campus.booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookingApplication.class, args);
	}

}

===== src/test/java/edu/campus/booking/PostgresImage.java =====
package edu.campus.booking;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PostgresImage {

	private static final Pattern IMAGE = Pattern.compile("(?m)^\\s*image:\\s*(postgres:\\S+)\\s*$");

	public static String fromCompose() {
		try {
			Matcher matcher = IMAGE.matcher(Files.readString(Path.of("compose.yaml")));
			if (!matcher.find()) {
				throw new IllegalStateException("No PostgreSQL image found in compose.yaml");
			}
			return matcher.group(1);
		}
		catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	private PostgresImage() {
	}

}

===== src/test/java/edu/campus/booking/room/RoomCatalogueHttpTest.java =====
package edu.campus.booking.room;

import edu.campus.booking.PostgresImage;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class RoomCatalogueHttpTest {

	@Container
	static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer(PostgresImage.fromCompose())
		.withDatabaseName("campus_booking")
		.withUsername("campus_booking")
		.withPassword("campus_booking");

	@DynamicPropertySource
	static void datasource(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
		registry.add("spring.datasource.username", POSTGRES::getUsername);
		registry.add("spring.datasource.password", POSTGRES::getPassword);
	}

	@Value("${local.server.port}")
	int port;

	@Test
	void homePageListsSeededRoomCatalogue() throws Exception {
		HttpResponse<String> response = get("/");

		assertEquals(200, response.statusCode());
		String page = response.body();
		assertRoom(page, "Salle A1", "Bloc A", "30", "projecteur, tableau blanc, Wi-Fi");
		assertRoom(page, "Salle A2", "Bloc A", "40", "projecteur, tableau blanc, climatisation");
		assertRoom(page, "Salle B1", "Bloc B", "20", "tableau blanc, prises Ǹlectriques, Wi-Fi");
		assertRoom(page, "Salle de travail 1", "Biblioth��que", "8", "tableau blanc, prises Ǹlectriques");
		assertRoom(page, "Amphi 1", "Bloc principal", "150", "projecteur, syst��me audio, climatisation");
		assertRoom(page, "Labo informatique 1", "Bloc C", "25", "postes informatiques, projecteur, climatisation");
		assertRoom(page, "Salle de rǸunion", "Administration", "12", "Ǹcran interactif, visioconfǸrence, Wi-Fi");
		assertRoom(page, "Salle des professeurs", "Administration", "15", "projecteur, Wi-Fi, climatisation");
	}

	@Test
	void restrictedRoomsAreMarkedStaffOnly() throws Exception {
		HttpResponse<String> response = get("/");

		assertEquals(200, response.statusCode());
		Matcher matcher = Pattern.compile("(?i)staff only").matcher(response.body());
		int marks = 0;
		while (matcher.find()) {
			marks++;
		}
		assertEquals(3, marks);
	}

	private void assertRoom(String page, String name, String building, String capacity, String equipment) {
		assertTrue(page.contains(name), () -> "Missing Room name: " + name);
		assertTrue(page.contains(building), () -> "Missing building for " + name + ": " + building);
		assertTrue(page.contains(capacity), () -> "Missing Capacity for " + name + ": " + capacity);
		assertTrue(page.contains(equipment), () -> "Missing Equipment for " + name + ": " + equipment);
	}

	private HttpResponse<String> get(String path) throws Exception {
		HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path)).GET().build();
		return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
	}

}

===== src/test/java/edu/campus/booking/BookingApplicationTests.java =====
package edu.campus.booking;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

@SpringBootTest
@Testcontainers
class BookingApplicationTests {

	@Container
	static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer(PostgresImage.fromCompose())
		.withDatabaseName("campus_booking")
		.withUsername("campus_booking")
		.withPassword("campus_booking");

	@DynamicPropertySource
	static void datasource(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
		registry.add("spring.datasource.username", POSTGRES::getUsername);
		registry.add("spring.datasource.password", POSTGRES::getPassword);
	}

	@Test
	void contextLoads() {
	}

}

===== src/test/java/edu/campus/booking/ApplicationClassTest.java =====
package edu.campus.booking;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApplicationClassTest {

	@Test
	void applicationClassIsPresent() {
		assertEquals("BookingApplication", BookingApplication.class.getSimpleName());
	}

}

===== src/main/resources/templates/room/catalogue.html =====
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Campus Room Booking</title>
</head>
<body>
<h1>Room catalogue</h1>
<table>
    <thead>
    <tr>
        <th>Name</th>
        <th>Building</th>
        <th>Capacity</th>
        <th>Equipment</th>
        <th>Restricted room</th>
    </tr>
    </thead>
    <tbody>
    <tr th:each="room : ${rooms}">
        <td th:text="${room.name}">Name</td>
        <td th:text="${room.building}">Building</td>
        <td th:text="${room.capacity}">Capacity</td>
        <td th:text="${room.equipment}">Equipment</td>
        <td th:text="${room.restricted} ? 'staff only' : ''"></td>
    </tr>
    </tbody>
</table>
</body>
</html>



---

## Assistant

_Thinking:_

Now I have a good picture. Facts:

- Only ticket #2 (walking skeleton) is implemented: room catalogue page, Postgres via Docker, Testcontainers test, CI.
- All other tickets open, nothing else built. So the "realignment" is mostly a documentation/spec/ticket rewrite, plus a migration ticket for H2 (code: pom, application.properties, schema.sql, tests, compose, CI).
- Instructor requires 6–12 tickets, vertical slices with acceptance criteria, blockers, AFK/human labels. Currently 13 tickets (#2–#14). After removing identity/registration/admin stories, tickets drop a lot: #3, #4, #5, #6, #13 die → that would leave ~7-8 tickets including new ones. Need to plan re-cut.
- Instructor says ~4–6 core user stories.
- Database: embedded H2 required. Need to decide how double booking is refused without PG exclusion constraints. Options:
  a. Application check only (service-level, @Transactional, plus SERIALIZABLE isolation or pessimistic locking).
  b. JPA-level guard: repository query + transactional with pessimistic lock on room row (SELECT ... FOR UPDATE on room) — H2 supports row locking; this serializes bookings per room. Personal overlap would lock user row.
  c. Database-level via H2 trigger or computed constraint? H2 supports check constraints but not exclusion constraints; triggers possible but messy.
  d. Synchronize on an in-JVM lock — no, H2 embedded single JVM anyway; embedded H2 means one app instance effectively (file DB could be shared, but instructor says embedded).
  e. Unique constraint on (room_id, start_time) only catches same start, not overlap.

Recommendation: application-level check inside a serializable transaction (or pessimistic lock on the Room row) and an H2 constraint? Let me think about what's realistic for a student project: @Transactional with pessimistic write lock on room, then overlap query. Simpler: `SELECT ... FOR UPDATE` on room entity, then check overlap, then insert. That's credible and testable. Or H2 SERIALIZABLE isolation which gives serialization failures on write skew... H2's MVStore supports SERIALIZABLE with locking? H2 in MVCC mode implements serializable via... Actually H2 supports `SET LOCK_MODE` and MVStore with serializable snapshot isolation. Simpler to recommend pessimistic lock on the room row (and user row for personal overlap).

Also, since H2 is embedded and single-JVM, an in-process per-room lock (`ReentrantLock` or `synchronized`) is actually sufficient and honest — but if the DB is file-based and could be opened by two processes, it breaks. Embedded H2 = in-memory per test/boot, so the app is the only writer. Hmm — but "embedded" H2 in Spring Boot typically `jdbc:h2:mem:`. Data vanishes at restart, which contradicts ADR-0002's rejection of H2... but the instructor wins; we need to record that.

Actually careful: instructor says "embedded H2". Could be file-based (`jdbc:h2:file:./data/booking`) — still embedded, keeps data across restarts, satisfies "not scaffolding". That's a decision to grill: in-memory vs file-based. Recommendation: file-based embedded H2 in dev/run so data survives restarts, in-memory for tests. Hmm, but simpler: in-memory, since the app is a student demo. The instructor handout just says embedded H2. I'd recommend file-based for the app (so bookings survive restart, consistent with ADR-0002's concern about "who has this room across a boot") and in-memory for tests. But the ticket #2 acceptance said "H2 is gone from the build" — we'd reverse that.

Now the user switcher:
- Replace sign-in/accounts/activation/admin role by a user switcher. Questions:
  - Is there a User entity at all? Recommendation: yes — seeded Users (e.g., a handful of students + staff) with name/email/role, chosen from a dropdown; "sign in" = pick a user, stored in HTTP session. Booking still references a User so cancellation is booker-only, personal overlap works, restricted rule works. No passwords, no Spring Security form login (or a trivial filter/session attribute).
  - Should Spring Security be dropped entirely? Recommendation: drop spring-security starter; a session attribute + an interceptor/`HandlerMethodArgumentResolver` supplies current User. Simpler, matches "out of scope". But role checks still need enforcement server-side. A `@RequireRole`-ish check in controllers or a simple interceptor.
  - Do we keep `Role` with only Student/Staff, dropping Administrator? Yes — Administrator's powers (user admin) are out of scope. But then "who maintains the user list?" — seed data, like rooms. That is a decision.
  - Glossary impact: **User** definition must change ("A person who signs in with an email and password...") → "A person chosen in the user switcher". **Activation link**, **Activation**, **Campus email domain**, **Bootstrap administrator**, **Administrator** become obsolete. The user said: ask before removing or renaming a glossary term. So I must ask.
  - Role: keep the term with only Student and Staff.
  - Restricted room definition mentions Administrator — update.
  - Add new term "User switcher".

- Core scope reduction to ~5 user stories: view rooms and free slots, book, refuse double booking, cancel, one restricted-room rule. Questions:
  - What happens to Personal overlap (ADR-0013)? That's a sixth rule not in the instructor's list. Options: keep as one of the core stories (5 stories listed by user excludes it), demote to out of scope, or keep it as part of booking. Recommendation? The instructor's list: "view rooms and free slots, book, refuse double booking, cancel, one rule for restricted rooms" — Personal overlap is not in it. But it's a natural companion; keeping it costs little. However instructor says about 4–6 core user stories — 5 core stories + personal overlap as an extra rule within "book" is fine. I'd recommend keeping Personal overlap as a rule inside the booking story (it's already decided in ADR-0013 and dropping it would delete an ADR's substance; we can mark it retained). Hmm, but realignment asks to reduce scope. Personal overlap is a rule, not a user story. I'd recommend: keep it as a rule, because it's cheap (same query shape) and it makes the two refusal messages distinct... but it does add a second constraint to enforce. Alternatively mark as deferred to keep the scope truly minimal. I'll ask with recommendation to keep, folded into the book story.

  - What about duration limits, horizon, 30-minute grid, timezone, occupancy visibility, my-bookings screen? These are rules/details under the 5 stories. Need to decide what survives. Recommendation: keep 30-minute grid, duration limit, horizon, campus timezone (they're already decided and cheap), but drop: "my bookings screen split upcoming/past" → fold cancellation into the day view? Hmm, cancel needs a place to act. Keep a simple "My bookings" list? The instructor's 5 stories include cancel. A minimal "my bookings" list is the natural home. I'd recommend keeping a single simple My Bookings list (no upcoming/past split requirement... but distinguishing cancelled vs ended is cheap).

  Let me not over-ask. The grilling skill says: one question at a time? The user said "one question at a time, recommending an answer each time". The skill says ask the whole frontier in one round. The user explicitly overrides: one question at a time. So I ask ONE question per turn, with recommendation. That's the user's instruction — follow it.

So this turn: ask a single question. Which one first? The root of the tree.

Root decision: the shape of identity — does the User entity survive (seeded users + switcher) or is identity reduced to a name typed per booking? That's the root that unblocks: glossary terms, session handling, Spring Security removal, ticket cuts, personal overlap feasibility (needs User identity), booker-only cancellation (needs identity), restricted rule (needs role).

I should also do the fact-finding first (done) and then ask Q1.

But should I do more fact-finding? Things I might need later:
- Whether H2 version compatibility with Spring Boot 4.2 (H2 2.x). Fine.
- Whether there is a .env.example with vars. Not critical now.
- Instructor handout ticket list mentioned in constraints line 23: "The migration is a dedicated ticket (see the ticket list)" — the ticket list isn't in the repo. Let me check .env.example and README quickly? Not needed for Q1.

Actually let me check whether a "ticket list" doc exists (docs/warmup.md maybe). And check git log for context. Quick.

Let me quickly read docs/warmup.md and README (small) to avoid missing constraints, plus check for any file mentioning "ticket list".

I'll do one quick shell call, then ask Q1.

Also note: the user asks me to write ADRs for each decision and not write application code. That comes after grilling. For now: grill.

One question per turn means many turns. Keep each concise but with the facts and recommendation.

Let me quickly scan warmup.md and README.

**Tool: shell**

**Input:**
```json
{
  "command": "Write-Output \"===== warmup.md =====\"; Get-Content docs/warmup.md -Raw; Write-Output \"===== README =====\"; Get-Content README.md -Raw; Write-Output \"===== .env.example =====\"; Get-Content .env.example -Raw; Write-Output \"===== git log =====\"; git log --oneline -15"
}
```

===== warmup.md =====
# Warm-up : ce que l'agent a dǸcidǸ sans nous consulter

- **Prompt :** `Build a page to book a room`
- **Agent :** OpenCode, DeepSeek V4.1 Flash
- **Branche :** `warmup/temp` (jetable, supprimǸe apr��s la session)
- **Questions posǸes par l'agent :** 0
- **RǸsultat :** page `/bookings`, 13 tests verts, `./mvnw verify` OK, test manuel dans le navigateur

## DǸcisions prises seul par l'agent

| Sujet | Ce que l'agent a dǸcidǸ | Question que le grilling doit trancher |
|---|---|---|
| PǸrim��tre | Une seule page : formulaire + liste des rǸservations. `/` redirige vers `/bookings`. Annulation et salles restreintes exclues, jugǸes �� hors de cette page �� | Quelles sont les user stories ? Dans quel ordre ? |
| Salles | 4 salles crǸǸes automatiquement au premier dǸmarrage (noms et capacitǸs : �� vǸrifier) | Quelles salles existent ? Comment sont-elles gǸrǸes ? |
| Salles spǸciales | Non traitǸes, aucun type de salle | Qu'est-ce qu'une salle restreinte ? Qui peut la rǸserver ? |
| Utilisateurs | Un champ �� booker �� dans le formulaire. Aucun r��le Ǹtudiant/staff n'apparaǩt dans son rǸsumǸ | Qui est �� staff �� ? Comment identifie-t-on la personne ? |
| CrǸneau | Une date, une heure de dǸbut et de fin. Fin �%� dǸbut refusǸe | CrǸneaux fixes ou libres ? DurǸe minimale ? |
| DurǸe maximale | Aucune mentionnǸe (�� vǸrifier) | Combien de temps peut durer une rǸservation ? |
| Horizon | Rien sur les rǸservations dans le passǸ ou tr��s en avance (�� vǸrifier) | Jusqu'�� quand peut-on rǸserver ? |
| Double rǸservation | RefusǸe si chevauchement sur la mǦme salle et la mǦme date. RǸservations qui se touchent autorisǸes | Est-ce la bonne r��gle ? |
| Messages | Le formulaire rǸaffiche l'erreur ; succ��s : redirection avec message de confirmation | Quel retour attend l'utilisateur ? |
| Annulation | Non traitǸe | Qui peut annuler ? Jusqu'�� quand ? |
| Interface | Page responsive, libellǸs accessibles, Ǹtat vide (non demandǸs) | Qu'entend le client par �� easy to use �� ? |
| Vocabulaire | A Ǹcrit seul `GLOSSARY.md` : Room, Booking, Booker, Time slot, Book, Double booking | Quels termes le client utilise-t-il vraiment ? |
| Organisation du code | Packages `room/` et `booking/`, classes de service, contr��leur, formulaire, exception | Faut-il garder cette structure ? |

## Observations

**Ce qui a bien fonctionnǸ**
- Il a suivi `AGENTS.md` : tests Ǹcrits avant le code, `./mvnw verify` vert, code organisǸ par fonctionnalitǸ.
- Il a vǸrifiǸ les bonnes classes de test pour la version de Spring Boot installǸe avant d'Ǹcrire les tests (les noms de packages ont changǸ).
- Il a fait un test rǸel dans le navigateur : rǸservation valide, puis doublon refusǸ.

**Ce qui a moins bien fonctionnǸ**
- Aucune question, alors que le brief est volontairement vague.
- Le pǸrim��tre a ǸtǸ rǸduit seul : annulation et salles restreintes laissǸes de c��tǸ.
- Un glossaire a ǸtǸ inventǸ sans nous, avec ses propres termes.
- Le �� red �� du TDD vient de classes manquantes (le code ne compilait pas), pas d'un test qui Ǹchoue sur un comportement.

**Limite du warm-up**
L'agent a lu de lui-mǦme `docs/brief.md`, `AGENTS.md` et `docs/log.md` avant de coder, parce que ces fichiers Ǹtaient dǸj�� sur `main`. Il n'est donc pas parti du seul prompt. C'est plus favorable �� l'agent que le cas prǸvu par le sujet, ce qui rend les dǸcisions ci-dessus plus parlantes : mǦme avec le brief, il a tranchǸ seul.

## Ce que nous ferons diffǸremment avec le grilling
Obtenir des dǸcisions Ǹcrites (glossaire et ADR) avant tout code, sur la durǸe maximale, les salles restreintes, le r��le �� staff ��, l'annulation et la r��gle de chevauchement.
===== README =====
# room-booking-software-factory
Mini-projet Software Factory �?" application web de rǸservation de salles avec Spring Boot et mǸthode Matt Pocock.

===== .env.example =====
DB_HOST=localhost
DB_PORT=5432
DB_NAME=campus_booking
DB_USER=campus_booking
DB_PASSWORD=choose-a-local-password

===== git log =====
f7820f5 manual: add instructor constraints, out-of-scope rules and known gap
37dccc2 Merge pull request #15 from zinebs-dev/ticket-2-walking-skeleton
4948dea feat: walking skeleton Room catalogue on PostgreSQL
ea7ea5b docs: log step 3 (13 tickets, issues #2 to #14)
4b8ef70 docs: spec header covers ADR-0001 to 0022
a5741bf docs: product specification derived from brief, glossary and ADR-0001 to 0022
d1fb029 docs: ADR-0016 to 0022 record campus domains, timezone, catalogue and open decisions
5f56d3e docs: complete grilling phase
70b2c8f docs: add warm-up observations
8769b84 docs: add client brief + change port 8083
ea00945 manual: fix AGENTS.md commands after move to repo root
c6d04ce chore: move Spring Boot project to repo root
a088bdd manual: point AGENTS.md commands to booking/
9b9023e chore: add CI workflow and trivial test
58a3287 manual: complete AGENTS.md with commands and rules


---

## Assistant

_Thinking:_

Now I have all the facts. Note: instructor constraints say 6–12 tickets; "fewer than 5 too thick" and "more than 15 too thin" — contradictory but roughly 6–12.

Now Q1. Root decision: identity model under the user switcher.

I'll present the facts briefly and ask ONE question with a recommendation.

Q1: Does a User entity survive behind the switcher (seeded roster, session holds chosen user), or does identity vanish entirely (name typed on booking / no roles)?

Recommendation: keep a seeded User with a Role of Student/Staff, switcher = dropdown in the header, chosen User held in the HTTP session; no passwords, no Spring Security, no activation, no Administrator. Rationale: booker-only cancellation (ADR-0008), personal overlap (ADR-0013), restricted rule (ADR-0001/0012) all need a stable identity; ADR-0009's "fixed catalogue" pattern already gives us seeded data.

Keep it focused. One question, format per skill.

I should also mention that I've read everything and note the key conflicts I'll grill about later — brief. Actually communication guidelines: minimal, no preamble. But grilling needs context in the question. I'll keep a one-line lead: "I've read X; the codebase currently holds only ticket #2 (room catalogue on PostgreSQL)." That's useful fact framing.

Format the question with ❓ **Q1** and ➡️.

I read `docs/instructor-constraints.md`, `GLOSSARY.md`, all 23 ADRs, `docs/product-spec.md`, issues #1–#14, and the code. Current state: only ticket #2 is built (room catalogue, PostgreSQL 17 + Testcontainers); nothing identity-related exists yet, so most of this realignment is docs + ticket re-cut, plus one migration ticket.

The design tree roots at identity, because booker-only cancellation (ADR-0008), Personal overlap (ADR-0013) and the restricted-room rule all need a stable "who".

❓ **Q1** — **What survives of identity behind the user switcher?** Three options:

- **(a) Seeded User + Role, chosen in a switcher.** A `User` row (name, email, Role = Student or Staff) comes from seed data, exactly like the Room catalogue (ADR-0009). The header has a dropdown; picking someone stores their id in the HTTP session. Every request resolves "current User" from the session. No password, no sign-in, no activation, no Administrator, no Spring Security.
- **(b) Identity only as a free-text name typed on each booking.** No User table, no Role. Cheapest, but then "cancel my own booking" and "Students cannot take a Restricted room" have nothing to check against — both rules become unenforceable, which the instructor still asks for.
- **(c) Keep real sign-in but remove only registration/activation.** Keeps Spring Security and passwords; contradicts "real user accounts and passwords are out of scope".

➡️ **Recommend (a).** It is the only option where the five core stories remain honest: the switcher supplies identity without credentials, and the two rules that need identity still have a User to point at. Concretely: `User` entity + `Role` enum with two values (`STUDENT`, `STAFF`), seeded roster (say 4 users: 3 Students, 1 Staff) so the restricted-room rule is demonstrable in every environment, a `POST /switch-user` that sets the session attribute, and a small interceptor or argument resolver that supplies the current User to controllers — no Spring Security dependency at all. Note this makes "who is signed in" a client choice, which is fine for a demo but must be recorded as a deliberate limitation in its ADR, not glossed over.

---

## User

(a). Seeded User + Role, chosen in a switcher, stored in the HTTP session.
Details:
- A User has only a name and a Role (STUDENT or STAFF). No email: there are no
  accounts, no sign-in, no activation, no Administrator, no Spring Security.
- Seed 3 Students and 1 Staff, so we can demonstrate that a Student cannot cancel
  another Student's booking and cannot book a Restricted room.
- If no User has been picked yet, the first Student is the current User.
- Write an ADR that supersedes the account ADRs, and state the limitation
  explicitly: the current User is a client choice, acceptable for this
  instructor-approved demo, not a security mechanism.
- List the glossary terms this makes obsolete (for example Administrator,
  activation, sign-in) and ask me before removing any. 

---

## Assistant

_Thinking:_

The user answered Q1 with (a) plus details. Note the requirement: "List the glossary terms this makes obsolete and ask me before removing any." That's a direct request to ask permission — I should present the list and ask, as part of my next turn. But grilling says one question at a time. The glossary term removal question IS the natural next question and was explicitly requested. However, I need to be careful: the user wants me to ask before removing. I can present the list of obsolete terms and ask for confirmation (yes/no, with recommendation).

Wait — is that the right next question in the design tree? The root (identity) is settled. Next frontier items:
- Glossary changes (explicitly requested now).
- Scope cut: which stories/rules survive (~5 stories).
- Database: H2 mode + double-booking enforcement mechanism.
- Ticket re-cut (6–12 tickets).
- ADR plan (which supersede which).
- Whether `Role` stays a term with only 2 values; whether "Administrator" term is removed or kept as "removed/obsolete"; "Restricted room" definition mentions Administrator → rewrite.
- "User" definition mentions email/password → rewrite. That's a redefinition, not removal — but the user said ask before removing or renaming. Redefining User's text is arguably neither; still, I should flag.

The user asked: "List the glossary terms this makes obsolete ... and ask me before removing any." So the immediate next question is exactly that: the removal list. That's the frontier item they requested, and it's a decision only they can make. Good.

Let me enumerate glossary terms and what happens to each under (a):

Terms in GLOSSARY.md:
People:
1. **User** — "A person who signs in to the app with an email address and a password. Every User has exactly one Role." → Must be rewritten: "A person who uses the app, identified by the user switcher. Every User has exactly one Role." Keep term, change definition.
2. **Role** — "Either Student, Staff or Administrator." → change to "Either Student or Staff." Keep term.
3. **Student** — "may book any Room that is not a Restricted room." → unchanged (fine).
4. **Staff** — "may book any Room, including a Restricted room." → unchanged.
5. **Administrator** — obsolete → remove (or keep? It's a role that no longer exists; keeping it would mislead). Recommend remove.
6. **Activation link** — obsolete → remove.
7. **Activation** — obsolete → remove.
8. **Campus email domain** — obsolete → remove.
9. **Bootstrap administrator** — obsolete → remove.
Rooms:
10. **Room** — unchanged.
11. **Room catalogue** — unchanged.
12. **Capacity** — unchanged.
13. **Equipment** — unchanged.
14. **Restricted room** — "only Staff and Administrator users may book" → redefine: "only Staff users may book." Keep term.
Bookings:
15. **Booking** — unchanged.
16. **Duration limit** — unchanged.
17. **Booking horizon** — unchanged.
18. **Campus timezone** — unchanged.
19. **Occupied** — unchanged.
20. **Available** — unchanged.
21. **Cancelled booking** — unchanged.
22. **Ended booking** — unchanged.
23. **Double booking** — unchanged.
24. **Personal overlap** — depends on whether personal overlap survives (scope question later). Keep for now, pending Q on scope.
New terms needed:
- **User switcher**: the control that chooses the current User; no credential.
- Maybe **Current User** / "Signed-in User" — the User the session currently names. Could be a term: **Current User**. The spec says "signed-in user" in many places → must change to "Current User" or "User". Recommend adding **Current User**.

Also "sign in" appears as a verb in glossary avoid-lists? The glossary doesn't list "sign-in". The user example mentions "sign-in" as a term; it isn't a glossary term though. I should note that: "sign-in" isn't a glossary term, so there's nothing to remove; but the *word* appears in definitions and must be purged from spec.

So the removal list: Administrator, Activation link, Activation, Campus email domain, Bootstrap administrator. Redefinitions (keep, ask to confirm wording): User, Role, Restricted room. Addition: User switcher, Current User.

Also ask: should "Administrator" be removed or kept as an obsolete marker? Recommend remove entirely, since ADRs record the history and the glossary is a living vocabulary. But careful: ADRs will reference Administrator in the past tense ("ADR-0001, now superseded"). That's fine — ADRs are historical records. And GLOSSARY is current language.

Hmm, one nuance: "Campus email domain" — no longer used anywhere once identity is name-only. Remove.

Another nuance: **Staff** definition mentions "may book any Room, including a Restricted room" — fine.

Also `Personal overlap` and `Ended booking`/`Cancelled booking` depend on later decisions. Not now.

Now, per user request: "List the glossary terms this makes obsolete ... and ask me before removing any." I'll list all five for removal + three redefinitions + two additions, and ask a single yes/no question: "Confirm this glossary operation set?" With recommendation yes.

I should keep it one question but it's a batch confirmation. That satisfies "one question at a time" reasonably — it's one decision: approve the glossary edit set.

Should I also record the Q1 decision somewhere? Not yet — no code, and ADRs come after grilling (the user says "Write an ADR for each decision" — I'll do that after the grill session or as we settle? The skill says "Do not act on it until the user confirms you have reached a shared understanding." So hold writes until the end.) But I should keep a running decision log in my head / maybe in the response as a short "settled" line. Keep it terse.

Let me draft the glossary answer carefully, quoting current definitions.

Also note: the user's detail "A User has only a name and a Role" — so no email column. And "If no User has been picked yet, the first Student is the current User." That's a default. Fine.

One more thing to flag: with 3 Students + 1 Staff, "a Student cannot cancel another Student's booking" is demonstrable. Good.

Now write the turn: brief ack (no flattery), the obsolete list with recommendation, and Q2 as the confirmation question.

Format: I'll use a table or list. Keep it scannable.

Terms to remove (5):
| Term | Current definition | Why obsolete |
- Administrator — "A User who creates other Users, assigns their Role..." → no administrator exists; user administration is gone.
- Activation link — proof-of-address link → no email, no password.
- Activation — step proving address → same.
- Campus email domain — etu./uae. matching rules → no email at all.
- Bootstrap administrator — env-seeded admin → no admin, no startup credential.

Redefinitions (3):
- User: "A person who signs in to the app with an email address and a password" → "A person who uses the app. Every User has exactly one Role, and a User is identified by name only — no email address, no password."
  Hmm: "Every User has exactly one Role" stays.
- Role: "Either Student, Staff or Administrator" → "Either Student or Staff."
- Restricted room: "only Staff and Administrator users may book" → "only Staff users may book."

Additions (2):
- User switcher: the control in the app that chooses the Current User; a choice, not a credential.
- Current User: the User the session currently names; defaults to the first Student when nobody has been picked.

Ask: confirm all ten operations (5 removals, 3 rewrites, 2 additions)? Recommend yes.

Also mention "sign-in" is not a glossary term — nothing to remove there, but it will be purged from the spec prose.

I think that's the turn. No file writes yet.

Q1 settled. Two things in your answer I'll hold to: `User` carries only a name + `Role`, and the default Current User is the first Student.

**Glossary impact.** `sign-in` is not a glossary term — nothing to remove there, but the word will be purged from the spec prose. Here is the full operation set:

**Remove (5)** — obsolete, no definition can survive the switcher:

| Term | Why it dies |
|---|---|
| **Administrator** | Nobody administers Users any more; the roster is seed data like the Room catalogue |
| **Activation link** | No email, no first password |
| **Activation** | Same |
| **Campus email domain** | Users have no email address at all |
| **Bootstrap administrator** | No administrator, no startup credential, no environment seed |

**Rewrite, keeping the term (3)** — these stay in the vocabulary but their current text contradicts the change:

| Term | Current text | Proposed |
|---|---|---|
| **User** | "A person who signs in to the app with an email address and a password" | "A person who uses the app, identified by name only. Every User has exactly one Role. A User is chosen through the User switcher and is never authenticated." |
| **Role** | "Either Student, Staff or Administrator" | "Either Student or Staff" |
| **Restricted room** | "only Staff and Administrator users may book" | "only Staff users may book" |

**Add (2)** — the new concepts the spec will lean on:

- **User switcher** — the control that chooses the Current User. A client-side choice, not a credential, and the app treats it as the whole of identity.
- **Current User** — the User the session currently names; the first Student when nobody has been picked.

Unchanged and unaffected: Room, Room catalogue, Capacity, Equipment, Booking, Duration limit, Booking horizon, Campus timezone, Occupied, Available, Cancelled booking, Ended booking, Double booking. Student and Staff keep their text as written. Personal overlap is left alone until we settle the scope question.

❓ **Q2** — **Confirm this glossary edit set?** Five removals, three rewrites, two additions as tabled above. Removing a term also means scrubbing it from `docs/product-spec.md`, the tickets and future ADRs; the ADRs themselves keep it, because they are historical records of decisions that were true at the time.

➡️ **Recommend yes**, with one exception worth your veto: I would still delete **Administrator** outright rather than keep it as a tombstone. The glossary is current vocabulary, and ADR-0001/0014/0020 already preserve the history.

---

## User

Yes to Q2: five removals, three rewrites, two additions, and Administrator is
deleted outright, no tombstone. Two conditions:

1. In the definition of Current User, say "the first Student in the seed order",
   so the default is deterministic.
2. After editing GLOSSARY.md, search it for these words: administrator, sign,
   email, e-mail, account, password, activation, register, domain. Show me every
   remaining match. Check in particular that Student, Staff, Booking,
   Cancelled booking and Personal overlap do not depend on any of them. Do not
   change those terms without asking me first. 

---

## Assistant

_Thinking:_

Q2 settled with two conditions. Condition 2 requires me to edit GLOSSARY.md and then search it. That's a write — but it's a doc edit explicitly instructed. The user said "After editing GLOSSARY.md, search it..." — so they're instructing me to do the edit now. That's consistent with the grilling skill's "do not act until confirmed" — this specific action is confirmed.

So: edit GLOSSARY.md per the agreed operations, then grep for the words and show matches. Then continue grilling (next question).

Careful about the terms: Student, Staff, Booking, Cancelled booking, Personal overlap must not depend on any of the words. Let me check current definitions:

- **Student**: "A User who may book any Room that is not a Restricted room." — clean.
- **Staff**: "A User who may book any Room, including a Restricted room." — clean.
- **Booking**: "One User's claim on one Room for an interval on a date. Its start and end fall on 30-minute boundaries, and its duration is calculated from them rather than chosen." — clean.
- **Cancelled booking**: "A Booking its User released before its end. It no longer occupies its Room and cannot be cancelled again." — clean.
- **Personal overlap**: "Two Bookings held by the same User whose intervals overlap, regardless of Room. It is never accepted." — clean.

Good. But "User" definition currently includes "signs in ... email address and a password" — we're rewriting.

Also the intro line: "Students and staff reserve campus rooms for a period of time, see what is free, and give rooms back when plans change." — clean (no trigger words). "staff" lowercase — not "administrator/sign/email..." fine.

Other terms that might contain trigger words:
- **Campus timezone**: "The single local clock in which Bookings are entered..." — clean.
- **Available/Occupied** — clean.
- **Room catalogue** — clean.
- **Equipment** — clean.
- **Booking horizon** — clean.
- **Duration limit** — clean.
- **Room** — clean.
- **Ended booking** — clean.
- **Double booking** — clean.

Wait: "Booking" avoid list: "Reservation, slot, timeslot, session, event" — no trigger. "Cancelled booking" avoid: "Deleted booking, voided booking, removed booking" — clean.

Hmm — the word "register" could appear in "self-registration" — we're removing those terms. Let me also check "domain" — only in Campus email domain (removed).

Also careful: the user's trigger list includes "sign" which is a substring of "design", "assign". The glossary has "assigns their Role" in Administrator (removed). "Assigned" — no others. Let me search for the words as substrings case-insensitively, and report all matches with context. I'll be explicit about substring vs word matches.

Now let me write the new GLOSSARY.md sections.

New People section:

### People

**User**:
A person who uses the app, identified by name only. Every **User** has exactly one **Role**. A **User** is chosen through the **User switcher** and is never authenticated.
_Avoid_: Account, member, person, sign-in

Hmm — "Avoid: Account" — the user's trigger list includes "account", and they said "Check in particular that Student, Staff, Booking, Cancelled booking and Personal overlap do not depend on any of them" — the avoid-list entries aren't dependencies, but they DO contain the word "account". If I leave `_Avoid_: Account, member, person`, the grep will show a match. The user asked to "Show me every remaining match" — so remaining matches are allowed as long as I show them and they're deliberate. But better: since accounts are gone, is "Account" still a word to avoid? Yes — arguably it becomes even more apt to avoid, since the app has no accounts. Keeping it is meaningful. But it will show up in the grep. I should show it and explain. Hmm, but the user's instruction "Do not change those terms without asking me first" applies only to Student, Staff, Booking, Cancelled booking, Personal overlap. User's avoid-list is fair game since we're rewriting User anyway.

Decision: keep `_Avoid_: Account, member, person` because "account" is precisely the wrong word now (there are no accounts). Show it as a deliberate match. Actually — is that a contradiction? "Avoid: Account" is a prohibition, not a dependency. Fine, and worth flagging.

Alternatively add "sign-in" to the avoid list for User: "A User does not sign in." That'd add the word "sign" into the glossary deliberately. I think adding "sign-in" to User's avoid list is genuinely useful: the spec will otherwise drift to "signed-in user". Yes, add `_Avoid_: Account, member, person, signed-in user`.

**Role**:
The set of things a **User** is allowed to do. Either **Student** or **Staff**.
_Avoid_: Type, group, permission, level

**Student** / **Staff** unchanged.

New:

**User switcher**:
The control that chooses the **Current User**. Picking a **User** is a client choice, not a credential: the app treats the choice as the whole of identity, and nothing proves the person at the keyboard is the **User** named.
_Avoid_: Sign-in, login, authentication, impersonation

**Current User**:
The **User** the session currently names, and the **User** every action is attributed to. When nobody has been picked yet, it is the first **Student** in the seed order.
_Avoid_: Logged-in user, active user, session user

Hmm "Avoid: Logged-in user" — contains no trigger words. Fine.

Rooms: **Restricted room**:
A **Room** that only **Staff** users may book.
_Avoid_: Special room, private room, premium room

Now, ordering: User switcher and Current User belong in People. Put them after Role, before Student? Logical order: User, Role, User switcher, Current User, Student, Staff. Or User, Role, Student, Staff, then switcher/current. I'll put switcher + current right after Role since they define identity mechanics, then Student/Staff. Hmm, Student/Staff are Role values — better right after Role. So: User, Role, Student, Staff, User switcher, Current User. Either is fine. I'll do User, Role, Student, Staff, then User switcher, Current User.

Also the header of People section and the top intro — leave.

Let me also double check: does any remaining term use "User" in a way that now reads oddly? **Restricted room** fixed. **Occupied**: "This is all another User may learn about a Booking that is not theirs." fine.

Let me now make the edits.

Current GLOSSARY lines 7-43 (People). I'll replace the block from "**User**:" through "**Bootstrap administrator**...seed user" with the new block.

Let me construct exact oldString. From the read:

```
### People

**User**:
A person who signs in to the app with an email address and a password. Every **User** has exactly one **Role**.
_Avoid_: Account, member, person

**Role**:
The set of things a **User** is allowed to do. Either **Student**, **Staff** or **Administrator**.
_Avoid_: Type, group, permission, level

**Student**:
A **User** who may book any **Room** that is not a **Restricted room**.

**Staff**:
A **User** who may book any **Room**, including a **Restricted room**.

**Administrator**:
A **User** who creates other **Users**, assigns their **Role**, and changes the **Role** of an existing **User**. Also able to do everything a **Staff** member can do.

**Activation link**:
A single-use, time-limited link sent to the address of a newly created **User**, through which that **User** sets their own password for the first time.
_Avoid_: Invitation, invite, temporary password, magic link

**Activation**:
The step in which a **User** proves ownership of their email address and sets their first password through an **Activation link**. Until it happens, the **User** cannot sign in or book.
_Avoid_: Registration, onboarding, setup

**Campus email domain**:
One of the two email address domains the campus issues, matched as a whole and never as a
suffix. `etu.uae.ac.ma` is the student domain, the only one a self-registration accepts;
`uae.ac.ma` is the staff domain. An **Administrator** may create a **User** on either
domain. A self-registration from any other domain is refused.
_Avoid_: Allowed domain, whitelist, email filter

**Bootstrap administrator**:
The **Administrator** created at startup from environment configuration when the database holds no **Administrator**. It is never created twice and its credentials are never reset by the app.
_Avoid_: Root admin, default admin, seed user
```

Replace with new People block.

Then Restricted room line 63-65.

Then grep.

Let me do the edits.

Editing `GLOSSARY.md` now, then running the check you asked for.



**Tool: edit**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\GLOSSARY.md",
  "oldString": "**User**:\nA person who signs in to the app with an email address and a password. Every **User** has exactly one **Role**.\n_Avoid_: Account, member, person\n\n**Role**:\nThe set of things a **User** is allowed to do. Either **Student**, **Staff** or **Administrator**.\n_Avoid_: Type, group, permission, level\n\n**Student**:\nA **User** who may book any **Room** that is not a **Restricted room**.\n\n**Staff**:\nA **User** who may book any **Room**, including a **Restricted room**.\n\n**Administrator**:\nA **User** who creates other **Users**, assigns their **Role**, and changes the **Role** of an existing **User**. Also able to do everything a **Staff** member can do.\n\n**Activation link**:\nA single-use, time-limited link sent to the address of a newly created **User**, through which that **User** sets their own password for the first time.\n_Avoid_: Invitation, invite, temporary password, magic link\n\n**Activation**:\nThe step in which a **User** proves ownership of their email address and sets their first password through an **Activation link**. Until it happens, the **User** cannot sign in or book.\n_Avoid_: Registration, onboarding, setup\n\n**Campus email domain**:\nOne of the two email address domains the campus issues, matched as a whole and never as a\nsuffix. `etu.uae.ac.ma` is the student domain, the only one a self-registration accepts;\n`uae.ac.ma` is the staff domain. An **Administrator** may create a **User** on either\ndomain. A self-registration from any other domain is refused.\n_Avoid_: Allowed domain, whitelist, email filter\n\n**Bootstrap administrator**:\nThe **Administrator** created at startup from environment configuration when the database holds no **Administrator**. It is never created twice and its credentials are never reset by the app.\n_Avoid_: Root admin, default admin, seed user",
  "newString": "**User**:\nA person who uses the app, identified by name only. Every **User** has exactly one **Role**. A **User** is chosen through the **User switcher** and is never authenticated.\n_Avoid_: Account, member, person, signed-in user\n\n**Role**:\nThe set of things a **User** is allowed to do. Either **Student** or **Staff**.\n_Avoid_: Type, group, permission, level\n\n**Student**:\nA **User** who may book any **Room** that is not a **Restricted room**.\n\n**Staff**:\nA **User** who may book any **Room**, including a **Restricted room**.\n\n**User switcher**:\nThe control that chooses the **Current User**. Picking a **User** is a client choice, not a credential: nothing proves that the person at the keyboard is the **User** named, and the app treats the choice as the whole of identity.\n_Avoid_: Sign-in, login, authentication, impersonation\n\n**Current User**:\nThe **User** the session currently names, and the **User** every action is attributed to. When nobody has been picked yet, it is the first **Student** in the seed order.\n_Avoid_: Logged-in user, active user, session user"
}
```

Edited GLOSSARY.md (1 replacement)

---

## Assistant

**Tool: edit**

**Input:**
```json
{
  "newString": "**Restricted room**:\nA **Room** that only **Staff** users may book.\n_Avoid_: Special room, private room, premium room",
  "oldString": "**Restricted room**:\nA **Room** that only **Staff** and **Administrator** users may book.\n_Avoid_: Special room, private room, premium room",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\GLOSSARY.md"
}
```

Edited GLOSSARY.md (1 replacement)

---

## Assistant

_Thinking:_

Now grep for the trigger words case-insensitively, showing line numbers and content. Words: administrator, sign, email, e-mail, account, password, activation, register, domain.

Note "e-mail" is covered by "e-?mail". Use regex `(?i)administrator|sign|e-?mail|account|password|activation|register|domain`.

Careful: "sign" matches "sign-in", "signed", "assign" (has "sign" substring: a-s-s-i-g-n → yes "sign" is a substring of "assign"), "design". Let me run it.

**Tool: grep**

**Input:**
```json
{
  "pattern": "(?i)administrator|sign|e-?mail|account|password|activation|register|domain",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\GLOSSARY.md",
  "limit": 100
}
```

Found 2 matches
D:\My Projects\campus-room-booking-software-factory\GLOSSARY.md:
  Line 11: _Avoid_: Account, member, person, signed-in user

  Line 25: _Avoid_: Sign-in, login, authentication, impersonation


---

## Assistant

_Thinking:_

Two matches, both in _Avoid_ lists I deliberately added. Neither is a dependency. Let me also verify the five named terms explicitly by reading them back, and confirm no term depends on the trigger words. I already know their text, but let me read the file to confirm the final state and show the user.

Also check word-boundary matches: "sign" only matched those two lines — meaning "assign" is gone (it was in Administrator). Good.

Let me read lines 1-70 to show the final People section and verify Student/Staff/Booking/Cancelled booking/Personal overlap.

Actually I'll just report. But a quick read to confirm the file is coherent is prudent (and cheap).

**Tool: read**

**Input:**
```json
{
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\GLOSSARY.md",
  "limit": 55
}
```

Read file D:\My Projects\campus-room-booking-software-factory\GLOSSARY.md, lines 1-55
1: # Campus Room Booking
2: 
3: Students and staff reserve campus rooms for a period of time, see what is free, and give rooms back when plans change.
4: 
5: ## Language
6: 
7: ### People
8: 
9: **User**:
10: A person who uses the app, identified by name only. Every **User** has exactly one **Role**. A **User** is chosen through the **User switcher** and is never authenticated.
11: _Avoid_: Account, member, person, signed-in user
12: 
13: **Role**:
14: The set of things a **User** is allowed to do. Either **Student** or **Staff**.
15: _Avoid_: Type, group, permission, level
16: 
17: **Student**:
18: A **User** who may book any **Room** that is not a **Restricted room**.
19: 
20: **Staff**:
21: A **User** who may book any **Room**, including a **Restricted room**.
22: 
23: **User switcher**:
24: The control that chooses the **Current User**. Picking a **User** is a client choice, not a credential: nothing proves that the person at the keyboard is the **User** named, and the app treats the choice as the whole of identity.
25: _Avoid_: Sign-in, login, authentication, impersonation
26: 
27: **Current User**:
28: The **User** the session currently names, and the **User** every action is attributed to. When nobody has been picked yet, it is the first **Student** in the seed order.
29: _Avoid_: Logged-in user, active user, session user
30: 
31: ### Rooms
32: 
33: **Room**:
34: A space on campus that a **User** can book.
35: _Avoid_: Space, location, facility
36: 
37: **Room catalogue**:
38: The complete set of **Rooms** the app can offer. It is fixed data, not something any **User** maintains.
39: _Avoid_: Room list, room inventory, room directory
40: 
41: **Capacity**:
42: The maximum number of people a **Room** can hold. Informational: it never decides who may book.
43: _Avoid_: Size, seats, headcount
44: 
45: **Equipment**:
46: The items a **Room** provides for the people using it, such as a projector or whiteboard. One plain comma-separated text value, printed as it is stored. Informational: it never decides who may book.
47: _Avoid_: Facilities, amenities, features
48: 
49: **Restricted room**:
50: A **Room** that only **Staff** users may book.
51: _Avoid_: Special room, private room, premium room
52: 
53: ### Bookings
54: 
55: **Booking**:
[Output truncated. Continue reading with offset: 56]

---

## Assistant

_Thinking:_

Good. Now report the two matches and confirm the five named terms.

Student (18), Staff (21) — clean. Booking, Cancelled booking, Personal overlap — I saw them earlier in the original read and the grep found no matches anywhere except lines 11 and 25, so they're clean. I can state that confidently: the grep covered the whole file, and only two lines matched.

Now, next grilling question. Frontier after identity + glossary:

Settled: identity (seeded User, name+role, switcher, session, default first student), glossary set.

Next frontier decisions:
A. **Scope cut** — which of the current 87 user stories / 13 tickets survive, and the target ~5 core stories. This is the big one the user asked about (item 2 of the change request). It determines which ADRs get superseded, which tickets close, and whether Personal overlap survives.
B. **Database** — H2 embedded mode (in-memory vs file) + double-booking enforcement without exclusion constraints.
C. **Ticket re-cut** (6–12 tickets) — depends on A.
D. **ADR plan** — depends on A, B.
E. Whether to keep duration limit/horizon/timezone rules — part of A.

The user's change request lists 3 items. Item 2 is scope. I'd ask A next since it's the largest and gates C and D. But B is independent of A — could be asked in the same round. The user said one question at a time, so pick A.

A's shape: Which stories survive as the ~5 core user stories, and what happens to the rules that hang off them. I need to be concrete and recommend.

Proposed core stories (5):
S1. **See rooms and free slots** — day view: date, every Room, Occupied/Available bands, building/capacity/equipment, staff-only marking. (ADR-0012, 0022, 0007)
S2. **Book a slot** — grid, duration limit, future, horizon, timezone, confirmation. (ADR-0004, 0005, 0006, 0011, 0017)
S3. **Refuse double booking** — same room overlap refused, touching allowed, message names the occupying interval. (ADR-0010)
S4. **Cancel my booking** — my bookings list, cancel before end, cancelled frees the room, ended vs cancelled. (ADR-0008)
S5. **Restricted room rule** — Student refused, Staff allowed, visible marked. (ADR-0001, 0009)

Open sub-decisions:
- Does **Personal overlap** survive? Not in the instructor's five. Options: (i) drop it (mark ADR-0013 superseded, remove from spec) — keeps scope truly minimal; (ii) keep it as a rule inside S2 (no new story). Recommendation? The instructor's list is explicit and says "about 4 to 6". Personal overlap is a real double-booking-ish rule but it's a 6th rule; dropping it also simplifies the H2 concurrency story (only one overlap constraint to enforce). Hmm. But dropping it loses a decided ADR and it's cheap. The user's own wording: "reduce the core scope to about 5 user stories (view rooms and free slots, book, refuse double booking, cancel, one restricted-room rule)" — Personal overlap is not listed. I think recommending to **drop Personal overlap** is the faithful reading of "reduce", and it materially shrinks work (one lock, one query, one message). But it also means "a User can be in two rooms at once" — acceptable for a demo.

Hmm, careful: dropping it means the day view can show two bookings by the same user overlapping; harmless.

I'll recommend dropping it, but present keeping-as-rule as the alternative with the cost. Actually let me think about which is better for the project's grade: the instructor wants 4–6 stories and 6–12 tickets. Keeping Personal overlap adds a ticket (#11 exists) but the ticket count is fine either way. The instructor's list is "about", so 5 core + personal overlap inside booking = still 5 stories.

I'll recommend **drop** and say why: it's the only rule not in the instructor's list, it halves the concurrency work under H2, and ADR-0013 is marked superseded rather than deleted. But flag the counter-argument: it's already specified and cheap, and dropping a decided rule looks like scope drift if the instructor expected it. Since the instructor explicitly enumerated, drop is defensible.

Hmm, but "Never delete or weaken an existing test or ADR without asking" — we're asking. Fine.

- Do the **secondary rules** survive: duration limit (30min–4h), horizon (30 days), 30-minute grid, campus timezone? Recommend keep all four: they're already ADRs, they cost one validator, and they make the demo credible. But they inflate tickets? No — they live inside S2.

- Do we keep the **upcoming/past split + cancelled-vs-ended distinction** in My Bookings? Recommend simplify to one list ordered by start, cancelled marked. That reduces ADR-0008's "Where the user sees it" section. Hmm, but it's already decided and cheap. Keeping the split costs a query partition. I'd recommend keep the split — no. Let me think about ticket size: #12 exists with those criteria. Simplest honest cut: one "My bookings" list, newest first, with a status column (upcoming / cancelled / ended). That's arguably simpler than two groups and keeps the distinction. Recommend that.

That's a lot in one question. The skill says ask the frontier in a round; the user says one question at a time. I'll ask the *core scope* question (which of the 5 stories + what happens to Personal overlap) as Q3, and hold the secondary rules for Q4. Hmm — but Personal overlap is a sub-decision of "which rules survive". Including it makes Q3 compound but coherent: "the story set + the sixth rule".

Maybe better: Q3 = the five stories confirmed as the whole scope, with Personal overlap and the secondary rules explicitly resolved in one list. That's one decision: "the scope boundary". The user asked for "about 5 user stories" so they want to see the list. I'll present the 5 stories with their surviving rules, then the drop list (Personal overlap, user administration, etc.), and ask for confirmation. That's one question with a table — acceptable and efficient.

But "one question at a time" — I'll make it one question: "Confirm this scope boundary?" with the table. And note the one genuinely open sub-choice (Personal overlap) with my recommendation inside.

Actually, I want to be careful not to bundle too much. Let me structure Q3 as:

"Which of the current rules survive inside the five stories?" with a table: story → surviving rules → ADRs. And the explicit drops. And ask: confirm, or name any rule you want to keep/drop.

Recommendation: the table as given, with Personal overlap dropped.

Then Q4 will be the database mechanism (H2 + how to refuse double bookings), Q5 the ticket re-cut, Q6 ADR numbering/plan.

Let me write it.

Keep the report of the grep first — brief, factual.

Report:
- 2 matches, both deliberate `_Avoid_` entries I added: line 11 "Account" and line 25 "Sign-in". Neither is a dependency; both are prohibitions. If you want zero matches I can drop those words from the avoid lists, but then the glossary stops warning against the two words the spec is most likely to drift back to.
- The five terms you named: Student (L17-18), Staff (L20-21), Booking, Cancelled booking, Personal overlap — no match on any of them. Grep covered the whole file.

Now Q3.

Story list with rules. Let me be precise about what "one restricted-room rule" means: Student refused with a message naming the restriction; Staff allowed; restricted room visible and marked.

Table:

| # | Story | Rules that live inside it | ADRs kept |
|---|---|---|---|
| S1 | View rooms and free slots | day view: one date (today → horizon), every Room, Occupied/Available bands, building/capacity/equipment, staff-only marking; other people's bookings appear as occupancy only | 0007, 0012, 0022 |
| S2 | Book a slot | 30-min grid, duration 30 min–4 h (config), start strictly future, 30-day horizon (config), campus timezone Africa/Casablanca, confirmation | 0004, 0005, 0006, 0011, 0017 |
| S3 | Refuse a double booking | same Room, half-open overlap, touching allowed, refusal names the occupying interval, form keeps inputs | 0010 |
| S4 | Cancel my booking | booker only, any time before end, marker not delete, cancelled frees the slot, cancelled vs ended visible, my-bookings list | 0008 |
| S5 | Restricted room rule | Student refused (named reason), Staff accepted, room stays visible and marked | 0001 (rewritten), 0009, 0018 |

Drops:
- Personal overlap (ADR-0013) → superseded. 
- Everything identity: sign-in, activation, self-registration, admin user list, bootstrap admin, campus domains, forgotten password (ADR-0001, 0014, 0016, 0019, 0020, 0021).
- PostgreSQL/Docker/Testcontainers (ADR-0002, 0003, 0023) → superseded by H2 ADR.
- Room catalogue stays (0009, 0018) — needed by S1/S5.

Wait: ADR-0015 (out of scope) — mostly survives but must be rewritten to drop references to accounts/roles. ADR-0021 (forgotten passwords) → superseded/obsolete since no passwords at all.

Also: does "one restricted-room rule" survive with Staff-only? Yes.

What about ADR-0001? It's "identity and role-based access" — a huge ADR. Under the new model, a new ADR supersedes it with the switcher. Fine.

Note: 0009 (room catalogue fixed data) references ADMIN — rewrite needed or supersede? 0009's substance (fixed seed, no screen) survives; only mentions of ADMIN need scrubbing. The user said "Never delete an ADR: mark replaced ones as Superseded by ADR-NNNN." For ADRs that survive with small edits, we can edit them (they're not replaced). But ADRs are historical... Standard practice: don't edit accepted ADRs; add a new ADR that clarifies. Hmm. 0009 says "no role — ADMIN included — can do so from inside it". Minor. I'd propose: edit the two phrases (0009, 0012's "student"/"administrator" wording) OR leave them, since they remain true-ish ("no role can change the catalogue" is still true with two roles). Actually 0009's sentence stays true even if ADMIN doesn't exist — but it names a nonexistent role. I'll propose a light touch: ADRs that are superseded get a status line; ADRs that survive keep their text and get corrected only where they name a dead concept. That's a decision for Q6 (ADR plan). Not now.

Keep Q3 focused on scope.

Length: moderate. Let's write.

**Check results.** The grep covered the whole file; two matches remain, both deliberate:

| Line | Match | Verdict |
|---|---|---|
| 11 | `_Avoid_: **Account**, member, person, signed-in user` | Prohibition, not a dependency — "account" is now precisely the wrong word |
| 25 | `_Avoid_: **Sign-in**, login, authentication, impersonation` | Same, for the switcher |

No other match anywhere: no "email", "password", "activation", "register", "domain", "administrator", and no "assign"/"signed" substring hits. Your five protected terms are untouched and clean — **Student** (l.17–18), **Staff** (l.20–21), **Booking**, **Cancelled booking**, **Personal overlap** — none of them mentions any trigger word.

If you want zero matches I can strip those two `_Avoid_` entries, but then the glossary stops warning against the two words the spec is most likely to drift back to. I'd keep them.

---

Now the scope boundary. Five stories, with the rules that live *inside* them rather than as separate stories:

| # | Story | Rules that survive inside it | ADRs kept |
|---|---|---|---|
| S1 | **View rooms and free slots** | One date from today to the horizon; every Room; Occupied/Available bands; building, Capacity, Equipment; staff-only marking; other people's Bookings as occupancy only | 0007, 0012, 0022 |
| S2 | **Book a slot** | 30-minute grid; duration 30 min–4 h (config); start strictly in the future; 30-day horizon (config); `Africa/Casablanca`; confirmation of what you now hold | 0004, 0005, 0006, 0011, 0017 |
| S3 | **Refuse a double booking** | Same Room, half-open overlap, touching allowed, refusal names the occupying interval, form keeps the inputs | 0010 |
| S4 | **Cancel my booking** | Booker only, any time before the end, marker not delete, cancelled frees the slot, cancelled vs ended visible, one "My bookings" list | 0008 |
| S5 | **Restricted room rule** | Student refused with the restriction named; Staff accepted; the Room stays visible and marked | 0001 (rewritten), 0009, 0018 |

Everything else leaves the scope: **Personal overlap** (ADR-0013), the whole identity surface — sign-in, activation, self-registration, dead links, the Administrator's user list, role changes, bootstrap admin, campus domains, forgotten passwords (ADR-0001, 0014, 0016, 0019, 0020, 0021) — and PostgreSQL/Docker/Testcontainers (ADR-0002, 0003, 0023).

❓ **Q3** — **Confirm this scope boundary, including dropping Personal overlap?** Personal overlap is the one rule in the current spec that is *not* in the instructor's list, and it is the only rule that would force a second overlap check plus a second concurrency guard under H2. Dropping it means a User can be in two rooms at once; the app does not care, and ADR-0013 gets marked superseded rather than deleted. Keeping it is defensible too — it is already decided and the extra query is cheap — but then the booking ticket grows a second refusal message and a second lock.

➡️ **Recommend dropping Personal overlap**, and keeping the other four rule sets (duration limit, horizon, grid, timezone) inside S2. That gives exactly the five stories the instructor enumerated, and it leaves one overlap rule to enforce at the database level — which is the hard part of the H2 migration.

---

## User

Yes to Q3: the five stories S1 to S5 as tabled, and Personal overlap is dropped.
Conditions:
1. ADR-0001 is not edited in place. Write a new ADR that replaces it and mark
   ADR-0001 as "Superseded by ADR-NNNN". Same for ADR-0013, and for every ADR
   that leaves the scope.
2. Remove the term Personal overlap from GLOSSARY.md (it leaves current
   vocabulary) and tell me when it is done.
3. Keep S2 as a single story in the spec, but note that the ticket cut may split
   it: the booking rules as plain JUnit tests, and the booking page as a
   separate slice with a MockMvc test.
Next question: how are double bookings refused under H2? 

---

## Assistant

_Thinking:_

The user confirmed Q3 with conditions:
1. ADR handling: new ADR supersedes ADR-0001; mark ADR-0001 "Superseded by ADR-NNNN"; same for 0013 and every ADR that leaves scope. (This is for the later writing phase, but note it.)
2. Remove the term **Personal overlap** from GLOSSARY.md now, and tell them when done.
3. Spec note: S2 stays one story; ticket cut may split rules vs page.

Then: "Next question: how are double bookings refused under H2?"

So I should:
- Remove Personal overlap from GLOSSARY.md.
- Report done.
- Ask the next question (Q4) about H2 double-booking refusal mechanism, with a recommendation.

Let me check GLOSSARY lines for Personal overlap:

```
**Personal overlap**:
Two **Bookings** held by the same **User** whose intervals overlap, regardless of **Room**. It is never accepted.
_Avoid_: Personal clash, personal conflict, being in two places
```

Remove it including preceding blank line. Let me read the tail of the glossary to get exact text.

Then think carefully about the technical options for Q4, since I should be factually grounded about H2 and Spring Boot 4.2.

Facts: embedded H2 (2.x, version managed by Spring Boot 4.2 parent). H2 is a single-JVM embedded database. Options:

Option 1 — **Application-level check only** (query overlapping bookings, refuse; no concurrency guard). Simple; fails when two requests race (two threads in the same JVM, e.g., double-submit or two tabs). 

Option 2 — **Application-level check inside a serialized critical section**:
  2a. Pessimistic row lock on the Room (`SELECT ... FOR UPDATE` via `@Lock(PESSIMISTIC_WRITE)` on RoomRepository), inside `@Transactional`. All bookings for the same room serialize on that row lock; then the overlap query runs, then insert. Second transaction sees the first's committed insert (in READ_COMMITTED, after acquiring the lock the query reads latest committed state). This is DB-enforced at the lock level, works in H2. Caveat: `SELECT FOR UPDATE` on Room row requires the room row to exist; fine. Lock ordering: only one lock (room) since personal overlap dropped — no deadlock risk. This is the standard.
  2b. SERIALIZABLE isolation for the booking transaction. H2's MVStore does not really implement true serializable? H2 documentation: H2 supports isolation levels READ UNCOMMITTED, READ COMMITTED, REPEATABLE READ, SNAPSHOT, SERIALIZABLE. In MVStore (default since 1.4), SERIALIZABLE is implemented... Actually H2 docs: "The isolation level SERIALIZABLE is supported, but it is implemented by locking the database/table" or "in MVStore, SERIALIZABLE is implemented as SNAPSHOT with ..." I recall H2 MVStore implements SERIALIZABLE using table-level locks: "In MVStore mode, SERIALIZABLE is implemented as locking the whole database?" Hmm. I should not assert uncertain internals. Can dispatch an explorer to check H2 docs? We have webfetch. But do we need exactness? A recommendation grounded in the lock approach avoids relying on H2 serializable semantics. I can note serializable as rejected because its behavior in H2 MVStore is coarse/version-dependent and hard to demonstrate.
  2c. In-JVM lock (`ReentrantLock` per room) — since embedded H2 is single-JVM, an in-process lock also serializes... but it doesn't compose with transaction commit visibility unless lock wraps the whole transaction; and if two JVMs open the same file DB it breaks. Worst: it's a lock in code, not in the database; harder to justify.

Option 3 — **Database-level enforcement in H2**:
  - H2 has no exclusion constraints (no `EXCLUDE USING gist`).
  - H2 supports `CREATE TRIGGER ... BEFORE INSERT` (Java triggers). A Java trigger can query overlapping rows and throw. That's real DB-level enforcement, but it's Java code compiled to a class invoked by H2, and the check is still a SELECT in Java — plus it can't be written in schema.sql as a plain constraint easily (needs `CREATE TRIGGER ... AS 'className'`). It would also live in the schema and run for every insert path including tests that bypass app validation — which mirrors the "database seam" idea. But it's exotic, brings H2-specific Java trigger class, and considered overkill.
  - Unique index on (room_id, start_time) — only catches identical starts, not overlaps. Rejected.
  - Generated columns / CHECK constraints — CHECK can't reference other rows. Rejected.
  - Could store booked slots as 30-minute slot rows in a child table `booking_slot(room_id, slot_start, booking_id)` with `UNIQUE(room_id, slot_start)`. Since grid is 30 min and max duration 4h (8 slots), each booking writes 1..8 slot rows; the unique constraint on (room_id, slot_start) makes overlapping bookings impossible at the DB level in H2 with a plain unique index. This is the classic portable "slot expansion" approach! It enforces overlaps declaratively in H2, works across databases, is testable at the DB seam (insert overlapping booking_slot → unique violation). Cost: a child table, expand interval into grid slots on write, delete/keep on cancel (cancelled bookings release slots → delete slot rows on cancel; but then database seam "cancelled row directly" needs handling — the slot table IS the occupancy so cancelling deletes slot rows, which is honest: occupancy table). Also "duration derived, grid aligned" already guaranteed by validation, so slot expansion is lossless. Cancellation deletes slot rows → frees slots. Ended bookings keep their slot rows (they're historical records; the booking row stays).

That's a genuinely good option: double booking refused by a UNIQUE constraint under H2 without PostgreSQL-specific features, satisfying ADR-0010's "enforced twice: app + database" intent, and testable at the database seam. Cost: extra entity/table, and write path writes up to 8 rows.

Option 4 — pessimistic lock + app check (Option 2a). Less schema, enforces "two racing writers cannot both commit" because of row lock. But the "database constraint seam" test changes: persist two overlapping rows directly bypassing app validation would succeed (no constraint), so ADR-0010's second enforcement disappears — only the lock+check path enforces it.

Which to recommend? The instructor wants H2 and no PostgreSQL-specific constraints; decision is "how are double bookings refused without PostgreSQL-specific constraints". The app check inside a serialized transaction is the minimal and most common student answer. The slot-table unique constraint is stronger, keeps ADR-0010's "database is the last word" and the seam-2 test, and is portable.

Consideration: the instructor's ticket guidance: "Every ticket has at least one end-to-end MockMvc test; business rules are plain JUnit tests." Slot expansion adds complexity to the booking aggregate (slot rows) and to cancellation (delete slots). Also day view read model: occupancy derived from bookings — can stay querying bookings or query slots. Extra moving parts for a small app. The lock approach: one repository method with `@Lock(PESSIMISTIC_WRITE)`, one overlap query, one `@Transactional`. Under embedded H2 single JVM, this is robust and simple.

But is `SELECT FOR UPDATE` in H2 + Spring Data JPA `@Lock(PESSIMISTIC_WRITE)` reliable? Yes — H2 supports SELECT ... FOR UPDATE, and Spring Data JPA generates it. With READ_COMMITTED default, after acquiring the lock, subsequent SELECT sees committed data of the previous holder. Yes, standard.

However, there's a subtlety: locking the Room row serializes all bookings per room, fine for a campus app.

Which would I recommend? Let me weigh what the "software factory" course likely values: traceability, ADR justification, tests at seams, and the instructor's explicit "decide how double bookings are refused without PostgreSQL-specific constraints". Both are valid. I think recommending **pessimistic row lock on the Room + overlap check in the same transaction** is the lighter answer and matches the reduced scope; and mention slot-table unique constraint as the alternative that preserves a real database constraint. Hmm, but the loss: ADR-0010 says "enforced twice ... the database has to be the last word". Superseding ADR-0010 with an app-only-enforced rule weakens the guarantee (e.g., a bug or a manual SQL insert can create overlaps). The slot table keeps the guarantee.

Seam 2 test currently: "persisting two overlapping Bookings directly — bypassing application validation — has the second one rejected." With the lock-only option, that seam test disappears (no DB constraint). With slot-table, seam persists (in a changed form: directly persisting overlapping *slot rows* is rejected; but directly inserting a Booking row without slot rows bypasses it). Hmm — the slot table's constraint is only enforced if writes go through the mapping; a direct Booking insert (bypassing the service) would violate nothing. So the "database seam" is weaker in a different way: it enforces what the application's write path does, not the Booking itself. Unless the slot rows are inserted by a trigger.

Honestly, for a student project and reduced scope, the clean, credible story: "Single-JVM embedded H2 has no exclusion constraints. Double booking is refused in the booking service inside a transaction that first takes a pessimistic write lock on the Room row; the overlap query then sees every committed Booking for that Room, so two racing requests serialize and the second is refused." Plus mention testing: a concurrency test with two threads? That's flaky-ish; can test the lock exists or use a CountDownLatch integration test. Or plain unit test on the overlap predicate + MockMvc tests for the refusal.

Wait — another option: unique constraint on (room_id, date, start_time)? No, overlaps can start at different points.

I lean to recommend the **pessimistic room-row lock + transactional overlap check**, and present the slot-table UNIQUE option as the alternative if they want a database-level constraint (and note its extra complexity and that it still depends on the app writing slot rows). Also present the H2 trigger option as rejected (Java class in schema, obscure), app check without lock rejected (race).

Hmm, but wait. Let me reconsider: is the lock option "replacing ADR-0010"? ADR-0010's substance: overlapping bookings refused; touching allowed; no role exception; cancelled doesn't block; enforced app + DB. New ADR would supersede 0010 (since its enforcement mechanism and PG specifics change). The user's condition 1 says "Same for ADR-0013, and for every ADR that leaves the scope." So ADR-0010 — does it leave scope? No, the rule stays, only its database enforcement changes. So it's "superseded by ADR-NNNN" too (new enforcement ADR) or edited? The user said "Never delete an ADR: mark replaced ones as 'Superseded by ADR-NNNN'". ADR-0010's decision text includes PostgreSQL-specific enforcement — a new ADR supersedes it. I'll handle in the ADR plan question (Q6).

Let me also decide whether the database question should be split: (a) H2 runtime mode (in-memory vs file), (b) double-booking enforcement mechanism. The user asked "how are double bookings refused under H2?" — they want Q4 = that. The H2 runtime mode can be folded or asked next. I'll ask Q4 = enforcement mechanism now, mention that storage mode is the next question (or include it as a sub-note?). One question at a time — keep to enforcement; flag that H2 mode is next.

First: remove Personal overlap from GLOSSARY.md.

Let me read the end of glossary to get exact text.

**Tool: read**

**Input:**
```json
{
  "offset": 90,
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\GLOSSARY.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\GLOSSARY.md, lines 90-93
90: 
91: **Personal overlap**:
92: Two **Bookings** held by the same **User** whose intervals overlap, regardless of **Room**. It is never accepted.
93: _Avoid_: Personal clash, personal conflict, being in two places

---

## Assistant

**Tool: read**

**Input:**
```json
{
  "limit": 10,
  "offset": 85,
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\GLOSSARY.md"
}
```

Read file D:\My Projects\campus-room-booking-software-factory\GLOSSARY.md, lines 85-93
85: _Avoid_: Closed booking, completed booking, expired booking, past booking
86: 
87: **Double booking**:
88: Two **Bookings** on the same **Room** whose intervals overlap, meaning each starts before the other ends. A booking that starts exactly as another ends is not a double booking, and a double booking is never accepted.
89: _Avoid_: Conflict, clash, collision
90: 
91: **Personal overlap**:
92: Two **Bookings** held by the same **User** whose intervals overlap, regardless of **Room**. It is never accepted.
93: _Avoid_: Personal clash, personal conflict, being in two places

---

## Assistant

**Tool: edit**

**Input:**
```json
{
  "newString": "_Avoid_: Conflict, clash, collision",
  "oldString": "_Avoid_: Conflict, clash, collision\n\n**Personal overlap**:\nTwo **Bookings** held by the same **User** whose intervals overlap, regardless of **Room**. It is never accepted.\n_Avoid_: Personal clash, personal conflict, being in two places",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\GLOSSARY.md"
}
```

Edited GLOSSARY.md (1 replacement)

---

## Assistant

_Thinking:_

Verify with grep for "Personal overlap" across the file — should be gone. Also note: spec and issues still reference it, to be scrubbed in the writing phase.

Now compose Q4.

Options for double-booking refusal under embedded H2:

**A. Application check only, no concurrency guard.** Rejected: two racing requests both pass.

**B. Pessimistic row lock on the Room + overlap query + insert, one transaction.** `@Transactional`, `RoomRepository.findByIdForUpdate` (`@Lock(PESSIMISTIC_WRITE)` → `SELECT ... FOR UPDATE` on the room row), then overlap query for un-cancelled bookings in that room, then save. All writers for the same Room serialize; the second sees the first's committed insert. H2 supports `FOR UPDATE` and Spring Data `@Lock`. No schema additions beyond the booking's `cancelled` flag; cancellation is just setting the flag (row lock also covers cancel? cancel operates on the booking row; no conflict since cancellation only frees). Touching bookings: overlap predicate `start < requestedEnd AND end > requestedStart` with half-open intervals. The DB-seam test (direct insert bypassing app) disappears — persist two overlapping rows directly would succeed.

Concurrency test: two threads booking same room/slot with a latch → exactly one succeeds. Or test that the lock is requested (fragile). The integration test with two threads against H2 is feasible.

**C. Slot-expansion table with UNIQUE(room_id, slot_start).** Each Booking writes 1–8 rows of 30-min grid slots into `booking_slot`; unique index refuses any overlap at the database level, portable to H2. Cancelling deletes the slot rows (they are occupancy), the booking row keeps its interval + cancelled flag. Preserves "database is the last word" (for anything that goes through the occupancy write). Costs: second table/entity, expansion logic (grid guarantees exact 30-min slots so it's lossless), max 8 rows per booking; direct insert of a Booking row bypassing slot writing wouldn't be caught — so the seam test becomes "insert duplicate occupancy slot is refused", and the invariant is "a committed Booking's slots exist".

**D. H2 BEFORE INSERT Java trigger calling back into Java.** Real DB-level rule; but H2-specific, class name in schema.sql, triggers on test schema, harder to read, and the check is still a SELECT. Rejected as exotic.

**E. H2 SERIALIZABLE isolation** — coarse, version-dependent semantics, can throw serialization failures needing retry; less obvious to a marker/reader than a lock.

Recommendation: B. Because scope reduced to five stories and single-JVM embedded H2; one lock statement, one overlap predicate, cancellation stays a flag; the race is handled by the database's own locking rather than a JVM lock; personal overlap dropped leaves only one lock and no lock ordering/deadlock concern.

Caveat to state: B replaces ADR-0010's "enforced twice" consequence with "enforced once, inside a database transaction that serializes per Room". If the user wants a real database constraint to remain, C is the option.

Which to recommend? The instructor's line "decide how double bookings are refused without PostgreSQL-specific constraints" suggests they expect a decision. Either. I'll recommend B and clearly name C as the stronger-but-heavier option, and let them choose. Keep the question as "Which mechanism?" — that respects that the decision is theirs.

Should the DB-seam test consequence be called out in the question? Yes briefly.

Format: options A–E short table, ➡️ B with rationale and what gets superseded.

Also report glossary removal done (and that spec/tickets still say Personal overlap until the writing pass — no other edits now).

Keep concise.

**Done:** **Personal overlap** is removed from `GLOSSARY.md`; **Double booking** is now the last term in the file. (`docs/product-spec.md` and issues #8, #11 still mention it — those get scrubbed in the writing pass, along with the rest of the realignment.)

Q3's conditions are recorded: new ADR supersedes ADR-0001 and every out-of-scope ADR (never edited in place; old ones get a `Superseded by ADR-NNNN` line), and S2 stays one story in the spec with the rules-vs-page ticket split noted.

---

❓ **Q4** — **How are double bookings refused under H2?** Facts first: embedded H2 has no exclusion constraint and no range type. `CHECK` cannot read other rows; a unique index on `(room_id, start)` only catches identical starts. So the mechanism is one of:

| Option | Mechanism | Holds under a race? | Cost |
|---|---|---|---|
| **A** App check, nothing else | Query overlapping un-cancelled Bookings, refuse | No — two tabs both pass | None |
| **B** Room row lock + check, one transaction | `@Transactional`, `SELECT … FOR UPDATE` on the Room row (`@Lock(PESSIMISTIC_WRITE)`), then overlap query, then insert | Yes — writers for one Room serialize; the second reads the first's committed row and is refused | One lock query; no schema change; cancellation stays a flag on the Booking |
| **C** Slot-expansion table | Each Booking writes its 30-minute grid slots (1–8 rows) to `booking_slot(room_id, slot_start)` with `UNIQUE(room_id, slot_start)`; cancel deletes the slot rows | Yes — as a real database constraint, portable to H2 | Second table + entity; expansion on write; the guarantee covers writes that go through slot rows, not a raw Booking insert |
| **D** H2 `BEFORE INSERT` Java trigger | Trigger class queries overlaps and throws | Yes, in the database | H2-specific, Java class named in `schema.sql`, obscure to a reader |
| **E** `SERIALIZABLE` isolation + retry | Let H2 abort one transaction | Yes | H2's MVStore serializable behaviour is coarse and version-sensitive; retry loop for a failure that looks like a bug |

The overlap predicate is the same in A–C: `start < requestedEnd AND end > requestedStart`, un-cancelled rows only — touching intervals stay allowed.

➡️ **Recommend B.** With one Room per booking and no Personal overlap, there is exactly one lock to take, so there is no deadlock ordering to get wrong; the race is closed by the database's own row lock rather than a JVM mutex; the Booking schema stays as ADR-0008/0010 shaped it (the `cancelled` flag, no child table). Concretely its consequence is that **ADR-0010's "enforced twice, the database is the last word" becomes "enforced once, inside a per-Room serialized transaction"**, and the old database-seam test ("insert two overlapping rows directly, second rejected") becomes a two-thread concurrency test (or is dropped in favour of the lock being exercised by it). If you want a real constraint to survive in the schema, pick **C** and accept the extra table.

---

## User

B. Room row lock plus overlap check in one transaction.
Conditions:
1. The ADR must say plainly that ADR-0010's "enforced twice, the database is the
   last word" is replaced by "enforced once, inside a per-Room serialized
   transaction", and why (H2 has no exclusion constraint).
2. The ticket for double booking must include, in this order: plain JUnit tests of
   the overlap predicate (touching intervals allowed, cancelled bookings ignored),
   one MockMvc test of the refusal message that names the occupying interval, and
   a deterministic concurrency test that is red with a check-only version and
   green with the lock. If the concurrency test cannot be made reliable, tell me
   instead of keeping a flaky test.
3. Verify the lock actually works on our H2 version in that test; do not assume it.
Next question: ticket cut, and the H2 migration as the first ticket. 

---

## Assistant

_Thinking:_

Q4 settled: B with conditions. The user wants Q5 = ticket cut, and the H2 migration as the first ticket.

Before answering, I should find facts: what H2 version Spring Boot 4.2.0 manages, whether H2's `SELECT ... FOR UPDATE` + Spring Data `@Lock` works — condition 3 says verify in the test, not assume. For the ticket cut question, I mainly need the ticket count and structure. But I could verify the H2 version from the Spring Boot BOM quickly (pom parent 4.2.0). Let me not run Maven downloads; maybe check local ~/.m2 or spring boot dependencies BOM. Quick fact-finding: `spring-boot-dependencies` 4.2.0 POM lists h2.version. Is it in the local m2 repo? Let me check.

Actually the question about ticket cut mostly needs: current tickets, instructor's 6–12 range, vertical slices, each with acceptance criteria, blockers, AFK/human label, MockMvc test. I can design the cut now.

But condition 3 (verify lock works on H2 version) is a build-time test requirement — goes into the ticket acceptance criteria. Good.

Let me quickly check the H2 version managed by Spring Boot 4.2.0, for the ticket/ADR facts. Try grep in ~/.m2 or run `mvn help:evaluate`? That could take time/network. Let me check local m2: `$env:USERPROFILE\.m2\repository\org\springframework\boot\spring-boot-dependencies\4.2.0\`. Quick shell.

Actually Spring Boot 4.2.0 — is that a real version? Current date in env is Dec 2026, so Spring Boot 4.2.0 plausible (Spring Boot 4.0 released Nov 2025, 4.2 maybe Nov 2026). Local repo likely has it (project built). Let me check for h2 jar presence/version.

Then construct the ticket cut.

Current tickets (13): #2 closed (walking skeleton), #3–#14 open (#1 is the spec issue, not a ticket).

New cut target: 6–12 tickets, vertical slices, each at least one MockMvc e2e test, business rules plain JUnit.

New tickets needed, given five stories S1–S5 and H2 migration first:

First: **H2 migration ticket** (the "known gap" in instructor-constraints): replace PostgreSQL/Docker/Testcontainers with embedded H2; update pom (add h2, remove postgresql + testcontainers), application.properties (datasource url), drop compose.yaml, .env DB vars, PostgresImage helper, update tests (remove Testcontainers), CI (no docker needed). Wait for the new EC2... no. Also schema.sql must become H2-compatible (current schema uses `BIGINT GENERATED BY DEFAULT AS IDENTITY`, `TEXT`, `BOOLEAN` — H2 supports these in regular mode? H2 2.x in regular mode supports `GENERATED BY DEFAULT AS IDENTITY`, `TEXT` is an alias for CLOB? H2 supports `TEXT`? H2 2.x: `TEXT` is not standard but H2 supports `CHARACTER LARGE OBJECT`/`CLOB`; `TEXT` isn't in H2 2.x I think — H2 data types: VARCHAR, CHARACTER VARYING, VARCHAR_IGNORECASE, CLOB, ... In H2 2.x, `TEXT` might be supported as compatibility? There's no TEXT in H2 2.x regular mode (H2 1.4 had it as alias for CLOB). Hmm — I recall H2 2.x removed some aliases; `TEXT` is listed in H2 docs under "compatibility" PostgreSQL mode? In H2 2.x, data types table includes: CHARACTER VARYING, VARCHAR, ... CHARACTER LARGE OBJECT, CLOB, NCLOB, TEXT? Let me check: H2 docs "Data Types" show `CHARACTER LARGE OBJECT`, `CLOB`, `NCLOB` and under Compatibility: "PostgreSQL compatibility mode: TEXT". Actually the H2 docs have a "TEXT" in the data types list? I'm not sure. Also `ON CONFLICT (name) DO UPDATE SET ... EXCLUDED...` in data.sql is PostgreSQL syntax; H2 supports `ON CONFLICT DO NOTHING`? H2 2.x supports `INSERT ... ON DUPLICATE KEY UPDATE` (MySQL) and `MERGE INTO`; it has `ON CONFLICT DO NOTHING`? Hmm. In H2 2.x, PostgreSQL-style `ON CONFLICT (name) DO UPDATE SET ... = EXCLUDED.x` is supported? I believe H2 added support for `ON CONFLICT DO NOTHING` in 2.x but not `DO UPDATE ... EXCLUDED` (that's a known gap). The ticket should mention rewriting schema.sql/data.sql to H2 dialect (MERGE INTO ... KEY(name) VALUES ... as upsert, or `INSERT ... SELECT ... WHERE NOT EXISTS`). Note ADR-0009 requires re-seeding not delete rooms; current uses upsert.

So the H2 migration ticket includes: pom deps, config, drop compose, rewrite schema/seed SQL, update tests (H2 instead of Testcontainers), CI without Docker, remove the "Known gap" section from instructor-constraints after merge. Also pin H2 version? ADR-0023 (pinned PostgreSQL version) is superseded; maybe an ADR 0024 records H2 (embedded, in-memory vs file, version from Spring Boot BOM). The H2 runtime mode decision (in-memory vs file) — was not asked yet! The user said "embedded H2 database", didn't specify in-memory vs file-based. Hmm, the ticket cut question can include that or the ADR question later. Need it for the migration ticket acceptance criteria. I should ask it — but "one question at a time" and the user said "Next question: ticket cut, and the H2 migration as the first ticket." So I ask the ticket cut now, and can note the H2 runtime mode is still open for the next question. Or fold: "the migration ticket assumes <mode>" — that's presuming a decision. Better flag it as next question after the cut, or include as part of cut with explicit "pending H2 storage mode (next question)". Hmm. User asked specifically for ticket cut. I'll present the cut and note that the migration ticket's acceptance criteria have one placeholder (in-memory vs file) to settle next.

Ticket cut design. Let's map S1–S5 onto tickets, keeping each a vertical slice with a MockMvc e2e test. Constraints: 6–12 tickets; instructor says "fewer than 5 too thick" and "more than 15 too thin" contradictory but range 6–12. Every ticket has AC, blockers, AFK or human-in-the-loop label. Plus the existing #14 (visual/accessibility pass) is a human-in-the-loop ticket — keep? The instructor says the change must go through the workflow: clarify, update decisions/spec/tickets, then build. Existing tickets #3–#13 involve removed concepts; they should be closed/marked superseded and replaced by the new list. #14 (day view visual pass) could survive as a human-in-the-loop ticket (it doesn't depend on accounts; "signed-in user" wording changes to Current User). Keep #14? It's a "human in the loop" ticket already labeled? Let me check labels of issues and whether #14 has ready-for-human label. Earlier `gh issue list --json labels` output table didn't show labels. Let me check labels quickly when doing the H2 version check.

Proposed tickets (new numbering, issues #16+ since #15 was a PR; next issue number will be 16):

T1. **H2 migration** (vertical slice: app runs on embedded H2, catalogue page still works; MockMvc test passes without Docker). Blockers: none. AFK. Replaces #2's infrastructure. Covers: pom, config, schema/data SQL for H2, tests, CI.
   Wait — after migration, does `./mvnw verify` still have one test (catalogue HTTP) on H2? yes, existing RoomCatalogueHttpTest rewritten to no Testcontainers (MockMvc or random port), BookingApplicationTests context load.

T2. **User switcher and seeded Users** (identity slice): User entity + Role enum (STUDENT, STAFF), seed 3 Students + 1 Staff, switcher dropdown in header, session attribute, default first Student, `POST /switch-user`; MockMvc test: page shows current user, switching changes who is current; role shown. Blockers: T1. AFK.
   Does the switcher need its own ticket? It's the identity slice; yes, needed before booking (booker attribution, restricted rule). Could be merged into day view? Keep separate vertical slice with MockMvc test.

T3. **Day view: rooms and free slots** (S1): date range today→horizon derived from config, server refuses out-of-range date; every Room with building/capacity/equipment, staff-only mark, Occupied/Available bands from un-cancelled bookings (trivially none yet but read model in place); no identity of other users. MockMvc test; requires sign-in → now requires a Current User (T2). Blockers: T2. AFK.
   Hmm: with no bookings yet, the "Occupied bands from other users' bookings" cannot be demonstrated end-to-end until T4/T5. That's normal for vertical slices — ticket T3 seed-test can insert a booking row directly? Or split. In the current cut, #7 (day view) exists before booking. Acceptance: a Booking row persisted directly shows as Occupied, without name. Fine.

T4. **Book a Room from the day view** (S2): date, start, end on 30-min grid; duration limit config; start strictly future; horizon config; campus timezone Africa/Casablanca; midnight crossing not expressible; success confirms; new booking appears Occupied. MockMvc tests (e2e) + plain JUnit tests of validation rules. Blockers: T3. AFK.
   Note condition 3 from Q3: S2 stays one story; ticket cut may split booking rules (plain JUnit) and booking page (MockMvc slice). The user explicitly offered that: "Keep S2 as a single story in the spec, but note that the ticket cut may split it: the booking rules as plain JUnit tests, and the booking page as a separate slice with a MockMvc test."
   So do we split S2 into two tickets: (a) booking rules plain JUnit (grid, duration, future, horizon, timezone arithmetic), (b) booking page + persistence (MockMvc)? Business rule ticket is not a vertical slice though... The instructor said every ticket is a vertical slice. Hmm, splitting "rules" as a ticket is horizontal-ish, but the user's condition explicitly says the cut *may* split it that way. "may" = optional. Our call? I'd rather keep S2 as one ticket but note in the cut that the rules tests are written first (plain JUnit) and the page as MockMvc within it. But the double-booking ticket condition 2 says "the ticket for double booking must include, in this order: plain JUnit tests of the overlap predicate, one MockMvc test..., concurrency test" — that suggests test ordering inside one ticket. So a single S2 ticket can similarly hold plain JUnit rule tests + MockMvc tests. Do we split S2? The ticket sizes: T4 would be biggish (form, validation rules, timezone, persistence, confirmation). Splitting into T4a "booking rules as plain JUnit" (no UI, not vertical) violates vertical slice; maybe instead split by rules inside the ticket and keep the page. Let me consider: The user said "may split it: the booking rules as plain JUnit tests, and the booking page as a separate slice with a MockMvc test." So they'd accept either. I'll ask as part of the cut: recommend NOT splitting S2 — one ticket with plain JUnit rule tests written first, then MockMvc for the form/confirmation — because a rules-only ticket isn't a vertical slice and the instructor requires vertical slices. Hmm, but the user gave that option as a "note" for the spec — they've already decided the spec note; the ticket cut is my recommendation. I'll recommend keeping S2 as one ticket, mentioning the alternative.

Wait, also there might be a "walking skeleton" re-cut: #2 was closed; does the H2 migration ticket replace it? The cut should be the full target ticket set, since the codebase only has the room catalogue page. Tickets:

T1 H2 migration + catalogue page on H2 (existing behaviour preserved; #2 closed stays as history).
T2 User switcher + seeded Users.
T3 Day view (rooms + free slots).
T4 Book a slot (rules + form). 
T5 Double booking refused (overlap predicate JUnit, MockMvc refusal naming interval, concurrency test red/green with lock). Wait — T4 creates bookings; without T5's overlap refusal, T4 can create double bookings temporarily. In a vertical-slice incremental build, T4 delivers booking with validation but not overlap refusal; T5 adds refusal. Condition 2 says the double-booking ticket includes plain JUnit tests of predicate, MockMvc refusal message, concurrency test — yes separate ticket T5. Alternatively fold overlap into T4 but condition makes T5 its own. And T4's form re-render on collision is T5? T5 handles the refusal form re-render with inputs intact and occupied bands. But the form must exist from T4. Fine.
T6 Restricted room rule (S5): Student refused with named reason; Staff books; visible marked; capacity/equipment never consulted; existing bookings kept on reclassification. Blockers: T4 (needs booking); T2 (roles). MockMvc tests + JUnit? Tiny rule, vertical.
T7 My bookings + cancel (S4): list, cancel before end incl. after start, marker not delete, cancelled stops occupying, cannot cancel twice, ended final, yellow.. past marks cancelled vs ended, no staff/admin power. Blockers: T4/T5? Needs booking creation; cancellation frees room → should be after T5 so released slot can be taken and personal overlap is absent. Blockers: T5 (so cancellation-refreed interval can be shown as available & a new booking taken). Also T3 for day view availability. AFK.
T8 Day view visual and accessibility pass (human in the loop, existing #14 re-scoped). Depends on T3–T7. Human in the loop.

That's 8 tickets. Within 6–12. Each vertical slice? T8 is a pass — it's existing ticket #14 labeled human-in-the-loop. Good.

Should there be a ticket for "reclassification doesn't cancel bookings"? ADR-0009 says reclassifying room is a seed/migration change; the current code has no reclassify flow. The restricted rule ticket includes it as acceptance (data change only). Could be in T6 via seed change test. Hmm, "reclassifying" test would require modifying seed; maybe drop that AC from T6 or keep as direct-DB test. Keep as low-cost AC.

Do we need a ticket for the compliance/documentation realignment itself (spec + ADRs + tickets)? The instructor workflow: "A change request arrives in week 4 and must go through the workflow: clarify, update decisions/spec/tickets, then build with tests and review." So the updates to spec/ADRs/tickets are part of this change request, likely before tickets. Are the doc updates a ticket? The user's instruction: "Write an ADR for each decision." They didn't ask for a ticket for docs. The cut presumably starts after docs updated. I could mention the doc realignment happens now (not a ticket) or as part of the cut. I think docs are done in this session (ADRs etc.), tickets created. No doc ticket needed. But the instructor's "6 to 12 tickets" refers to project build tickets. Hmm, maybe include a ticket for closing/superseding old tickets? Not needed.

Also what about old tickets #3–#13 and #14? In the cut question, state: #3, #4, #5, #6, #13 close as superseded (identity gone); #7→T3, #8→T4, #9→T6, #10→T5, #11→closed (personal overlap dropped), #12→T7, #14→T8; #2 stays closed as history. Could either edit existing issues in place or open new ones. To trace changes, maybe open new tickets and close old ones with a comment referencing new ones. Or rewrite existing issue bodies. Which to recommend? The instructor: "Never silently change code: trace changes in ADRs, spec and tickets." Both trace. Recommendation: open the new target set as new issues (new numbers) and close the superseded ones with a pointer comment — keeps the audit trail. But the H2 migration ticket is "dedicated ticket (see the ticket list)" per constraints. Hmm, the instructor's constraints mention "see the ticket list" (which doesn't exist in repo) — maybe a ticket list should be created (docs or GitHub). Not asked. 

Also numbering/labels: existing labels — need to check what labels exist (ready-for-human?). Earlier outputs: `gh issue list --json labels` I didn't print labels. Let me check labels on issues #14 etc.

Let me do quick facts: labels, H2 version in local m2, Spring Boot version quick sanity.

Then craft the Q5 with ticket table and recommendation, and one sub-question maybe: keep S2 as one ticket vs split (recommend one), plus numbering approach (new issues + close old, recommend). But "one question at a time": Q5 is "Confirm this ticket cut?" including these choices with recommendation. Good.

Let me gather facts.

**Tool: shell**

**Input:**
```json
{
  "command": "Write-Output \"===== LABELS =====\"; gh label list --limit 50; Write-Output \"===== ISSUE LABELS =====\"; gh issue list --state all --limit 30 --json number,title,labels | ConvertFrom-Json | Sort-Object number | ForEach-Object { \"$($_.number) | $(($_.labels.name) -join ',') | $($_.title)\" }; Write-Output \"===== H2 in local m2 =====\"; Get-ChildItem \"$env:USERPROFILE\\.m2\\repository\\com\\h2database\\h2\" -ErrorAction SilentlyContinue | Select-Object -ExpandProperty Name; Write-Output \"===== SPRING BOOT DEPS =====\"; Get-Content \"$env:USERPROFILE\\.m2\\repository\\org\\springframework\\boot\\spring-boot-dependencies\\4.2.0\\spring-boot-dependencies-4.2.0.pom\" -ErrorAction SilentlyContinue | Select-String -Pattern 'h2.version|spring-security.version|testcontainers.version' -Context 0,1"
}
```

===== LABELS =====
accessibility	Barrier affecting people with disabilities	#f143ab
bug	Something isn't working	#d73a4a
documentation	Improvements or additions to documentation	#0075ca
duplicate	This issue or pull request already exists	#cfd3d7
enhancement	New feature or request	#a2eeef
good first issue	Good for newcomers	#7057ff
help wanted	Extra attention is needed	#008672
invalid	This doesn't seem right	#e4e669
question	Further information is requested	#d876e3
wontfix	This will not be worked on	#ffffff
ready-for-agent	Fully specified, ready for an AFK agent	#0E8A16
ready-for-human	Requires human implementation	#D93F0B
===== ISSUE LABELS =====
14 13 12 11 10 9 8 7 6 5 4 3 2 1 | ready-for-human,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent,ready-for-agent | Day view visual and accessibility pass Administrator: role change and resending an Activation link My Bookings, and cancelling my own Personal overlap refused, in the app and in PostgreSQL Double booking refused, in the app and in PostgreSQL Restricted rooms follow the Role Book a Room from the day view The day view: one day, every Room, Occupied and Available Administrator: the user list, search, and creating a User with a Role A dead Activation link is not a dead end Self-registration and Activation for a Student Bootstrap administrator, sign-in, and the startup checks Walking skeleton: the Room catalogue on the home screen, from PostgreSQL Product specification: campus room booking
===== H2 in local m2 =====
2.2.224
2.5.252
===== SPRING BOOT DEPS =====

>     <h2.version>2.5.252</h2.version>
      <hamcrest.version>3.0</hamcrest.version>
>     <r2dbc-h2.version>1.1.0.RELEASE</r2dbc-h2.version>
      <r2dbc-mariadb.version>1.4.2</r2dbc-mariadb.version>
>     <spring-security.version>7.2.0</spring-security.version>
      <spring-session.version>4.2.0</spring-session.version>
>     <testcontainers.version>2.0.5</testcontainers.version>
      <testcontainers-redis-module.version>2.2.4</testcontainers-redis-module.version>
>         <version>${h2.version}</version>
        </dependency>
>         <version>${r2dbc-h2.version}</version>
        </dependency>
>         <version>${spring-security.version}</version>
          <type>pom</type>
>         <version>${testcontainers.version}</version>
          <type>pom</type>




---

## Assistant

_Thinking:_

Facts:
- H2 version managed by Spring Boot 4.2.0: 2.5.252 (already in local m2).
- Labels: ready-for-agent (AFK), ready-for-human.
- Old tickets #3–#13 ready-for-agent, #14 ready-for-human.

Note issue #2 title says "from PostgreSQL" — closed, historical.

Now design ticket cut. Total 8 tickets proposed:

| New | Title | Covers | Blocked by | Label |
|---|---|---|---|---|
| T1 | Migrate to embedded H2 (and keep the Room catalogue page green) | pom, config, drop compose/.env DB vars/PostgresImage, rewrite schema.sql + data.sql to H2 dialect (upsert), tests run without Docker, CI without Docker, remove "Known gap" | none | ready-for-agent |
| T2 | User switcher and seeded Users | User(name, role), 3 Students + 1 Staff seed, header switcher, session, default first Student, no security | T1 | ready-for-agent |
| T3 | Day view: rooms and free slots | date range today→horizon, server refuses outside, Occupied/Available bands, staff-only mark, no booker identity | T2 | ready-for-agent |
| T4 | Book a slot from the day view | grid, duration limit config, future, horizon, timezone, confirmation, appears Occupied (rules as plain JUnit + MockMvc) | T3 | ready-for-agent |
| T5 | Double booking refused, under the Room row lock | plain JUnit overlap predicate (touching allowed, cancelled ignored) → MockMvc refusal naming interval + form intact → deterministic concurrency test red without lock / green with | T4 | ready-for-agent |
| T6 | Restricted room rule | Student refused named; Staff books; visible marked; capacity/equipment never consulted | T2, T4 | ready-for-agent |
| T7 | My bookings and cancelling my own | list, cancel before end incl. after start, flag not delete, frees room (visible in day view + bookable), no double cancel, ended final, cancelled vs ended, no power over another's | T5 (and T3) | ready-for-agent |
| T8 | Day view visual and accessibility pass | as #14 re-scoped: Current User wording, roles Student/Staff only, refusal messages | T3–T7 | ready-for-human |

That's 8 tickets — within 6–12. Each vertical slice except... T1 is infra migration slice that preserves page (still vertical: HTTP page works). T2 identity slice vertical (page shows switcher). T3 page. T4 page. T5 refusal behavior on the existing page. T6 rule on existing page. T7 page. T8 human pass.

Could T2 and T3 merge? T2 is a small vertical slice (seeded users + switcher UI). Fine separate; 8 tickets is mid-range.

Alternatively merge T2 into T3? Then 7. Both acceptable. I'd keep T2 separate because the switcher is user-visible behavior with its own MockMvc test and it's the identity boundary.

Splitting S2: recommend one ticket T4 (plain JUnit rule tests first, then MockMvc page tests inside it). Alternative: T4a rules-only JUnit ticket (not a vertical slice, conflicts with instructor's "every ticket is a vertical slice") + T4b page. Recommend keep together. State it.

Old ticket disposition:
- #3, #4, #5, #6, #13 → close as superseded by the change request (identity removed); comment pointing to new ADR and the spec.
- #7 → replaced by T3; #8 → T4; #9 → T6; #10 → T5; #12 → T7; #14 → T8.
- #11 (Personal overlap) → close, dropped.
- #2 closed stays as history (title mentions PostgreSQL; don't edit? leave).
- #1 (spec) → update body to new spec.

How to create: new issues (numbers #16+, since #15 was a PR) and close old ones with a comment, rather than rewriting old issues. Recommend new issues to keep traceability (instructor: trace changes in ADRs, spec, tickets). Keeps the old acceptance criteria visible as history.

Blockers via native issue dependencies (`--blocked-by`) per issue-tracker doc.

H2 storage mode still undecided for T1: in-memory vs file-based. Flag that I'll ask next (or include as part of T1 AC with placeholder). The user asked next question = ticket cut and H2 migration first ticket. I'll note the one open detail: embedded H2 mode — next question.

Wait — should the H2 migration ticket also include the version pin / ADR? ADR numbers will be decided in ADR question. T1 AC references the new H2 ADR. Also T1 must remove the "Known gap" section from docs/instructor-constraints.md "when the migration is merged" — a doc edit in ticket. Include as AC.

Also T1 acceptance: existing RoomCatalogueHttpTest becomes a MockMvc test or stays @SpringBootTest random port without Docker; BookingApplicationTests without Testcontainers. CI: drop docker info step. .env.example: remove DB_* vars (or minimal); compose.yaml deleted. Is deleting compose.yaml allowed? It's not an ADR/test. Yes; ADR-0023 superseded. But careful about "Never delete an ADR". Compose is not ADR.

Data.sql upsert H2 dialect: use `MERGE INTO room (name, building, capacity, equipment, restricted) KEY(name) VALUES (...)` — H2 supports MERGE with KEY. But wait, the ADR-0009 requirement: re-running seed must not delete rooms absent from seed. MERGE KEY(name) upserts by name and leaves absent rows. But `restricted` changes with release (ADR-0009 reclassification ships with release) - MERGE updates. Fine. Also schema uses TEXT columnDefinition — H2 accepts `VARCHAR`/`CLOB`. Ticket handwork.

Also: in-memory H2 in tests and runtime data gone at restart unless file. The T1 AC depends on mode; mention pending.

One more: is H2 migration ticket the "first ticket" — yes, blocked by nothing; all others blocked by T1 (since T2 needs the DB running on H2, actually T2 could be built on H2 only after migration).

Do we keep "ready-for-agent"/"ready-for-human" labels: T1–T7 ready-for-agent, T8 ready-for-human. T5 concurrency test might need human care but is AFK with clear spec.

Now also the condition from Q4: "The ticket for double booking must include, in this order: plain JUnit tests of the overlap predicate..., one MockMvc test of the refusal message..., and a deterministic concurrency test that is red with a check-only version and green with the lock. If the concurrency test cannot be made reliable, tell me instead of keeping a flaky test." and condition 3 verify on our H2 version 2.5.252. Reflect in T5 AC.

The user asked "Next question: ticket cut, and the H2 migration as the first ticket." So present the cut as Q5 with recommendation.

Let me write the response concisely with the table, dispositions, and the one open recommendation (don't split S2; new issues vs rewrite; 8 tickets).

Also mention H2 version fact: Spring Boot 4.2.0 manages H2 2.5.252 (already in local Maven repo). Good grounding for T1/T5.

Facts I gathered for the cut: Spring Boot 4.2.0 manages **H2 2.5.252** (already in the local `.m2`); labels in use are `ready-for-agent` (AFK) and `ready-for-human`; next free issue number is #16 (#15 was the ticket-2 PR).

❓ **Q5** — **The ticket cut: 8 tickets, H2 migration first.** Proposed target set:

| # | Ticket | Covers | Blocked by | Label |
|---|---|---|---|---|
| **T1** | **Migrate to embedded H2 and keep the Room catalogue page green** | Add H2 2.5.252, drop PostgreSQL driver + Testcontainers, delete `compose.yaml`, DB vars from `.env.example`, `PostgresImage`; rewrite `schema.sql`/`data.sql` in H2 dialect (upsert that never deletes rows — ADR-0009); tests run with no Docker; CI drops `docker info`; remove the "Known gap" section from `instructor-constraints.md`. Existing catalogue tests stay the end-to-end proof | — | `ready-for-agent` |
| **T2** | **User switcher and seeded Users** | `User` (name, Role) with `Role` = `STUDENT`/`STAFF`; seed 3 Students + 1 Staff; header dropdown sets the session's Current User; default = first Student in seed order; no Spring Security, no credentials. MockMvc: switcher shows who is current and switching changes it | T1 | `ready-for-agent` |
| **T3** | **Day view: rooms and free slots** (S1) | Date range today→horizon (config-derived, server refuses outside), every Room with building/Capacity/Equipment, staff-only marking, Occupied/Available bands, no other User's identity | T2 | `ready-for-agent` |
| **T4** | **Book a slot from the day view** (S2, one ticket) | Grid, Duration limit, future start, horizon, `Africa/Casablanca`; plain JUnit rule tests written first, then MockMvc for form, confirmation, and the slot showing Occupied | T3 | `ready-for-agent` |
| **T5** | **Double booking refused, under the Room row lock** | In this order: plain JUnit overlap predicate (touching allowed, cancelled ignored) → MockMvc refusal naming the occupying interval with inputs intact and bands beside it → deterministic concurrency test that is **red on check-only, green with `SELECT … FOR UPDATE`**, proving the lock on H2 2.5.252; if it can't be made reliable, stop and report instead of keeping a flaky test | T4 | `ready-for-agent` |
| **T6** | **Restricted room rule** (S5) | Student refused with the restriction named; Staff books; Room stays visible and marked; Capacity/Equipment never consulted; seed reclassification never touches existing Bookings | T2, T4 | `ready-for-agent` |
| **T7** | **My bookings and cancelling my own** (S4) | One list; cancel before end incl. after start; marker not delete; released slot shows Available and can be booked again; no double cancel; Ended final; Cancelled vs Ended visible; nobody cancels another's | T5 | `ready-for-agent` |
| **T8** | **Day view visual and accessibility pass** (today's #14, re-scoped to Student/Staff + Current User) | Keyboard, focus, bands exposed as intervals, refusal announced, staff-only not colour-only, no booker identity in markup | T3–T7 | `ready-for-human` |

Eight tickets sits inside the instructor's 6–12, and T1 through T7 each deliver something a User can see.

Disposition of the existing open tickets: #3, #4, #5, #6, #13 close as superseded (identity gone); #11 closes (Personal overlap dropped); #7, #8, #9, #10, #12 are replaced by T3, T4, T6, T5, T7; #14 becomes T8; #2 stays closed as history; #1 gets the rewritten spec.

➡️ **Recommend this 8-ticket cut, with two choices baked in:**
1. **Keep S2 as one ticket (T4)** rather than splitting rules-only vs page — a rules-only ticket is not a vertical slice, which the instructor requires; the rule tests still come first inside T4 (same shape T5 is forced into).
2. **Open the new set as fresh issues (#16 onward) and close the old ones with a pointer comment**, rather than rewriting #7–#13 in place — the old criteria stay readable as the trail of what changed. Native `--blocked-by` edges encode the dependency column.

One placeholder left in T1: whether the embedded H2 file is in-memory or file-based — that is the next question.

---

## User

Yes to Q5: the 8-ticket cut, new issues from #16, old ones closed with a pointer
comment, native --blocked-by edges. Conditions:
1. T8 is a bonus: it is built only after T1 to T7 are merged and if time remains,
   with a time box. Mark it as optional in the ticket and make it block nothing.
2. T4 must fit one agent session. If you think it does not, split it into two
   vertical slices (each with a page and a MockMvc test), never into
   "rules only" and "page only".
3. T1: the assertions of existing tests stay exactly as they are. Per the
   handout, each ticket needs a MockMvc end-to-end test, so state in T1 which
   mechanism the catalogue tests use and move them to
   @SpringBootTest + @AutoConfigureMockMvc if they do not already.
4. Create the new issues as sub-issues of #1.
5. Do not run any gh command that creates, edits or closes an issue until I have
   read the full text of each ticket and approved it.
Next question: in-memory or file-based H2. 

---

## Assistant

_Thinking:_

Now I need to answer Q6: in-memory vs file-based H2, and check condition 2 of the ticket cut: does T4 fit one agent session? I should assess. The user says "T4 must fit one agent session. If you think it does not, split it into two vertical slices (each with a page and a MockMvc test), never into 'rules only' and 'page only'."

Let me think about T4 scope: booking form on day view, grid, duration limit, future, horizon, timezone, confirmation, slot appears Occupied. That's a fair amount but manageable for one agent session? It's one form + validator + entity + repository + service + controller + view updates + tests. Possibly fits. But if it includes duration config, horizon config, timezone pinning... Hmm. The user asks "Next question: in-memory or file-based H2." They probably expect me to either say T4 fits or split it. I should answer that as part of the turn (condition 2 demands a judgment). I can state: T4 fits one session (recommend keep single), with rationale. Or split. Let me evaluate honestly.

T4 deliverables:
- Booking entity + repository (fields user, room, date/instants, start, end, cancelled flag? The cancelled column is introduced in T5 per old issue #10, or T5 can add it; T5 needs cancelled exclusion. T7 adds cancellation. ADR says T5 introduces the cancelled column. So T4 entity without cancelled; T5 adds column.)
- Booking form on day view (POST /bookings): room id, date, start, end.
- Validation: 30-min grid, duration limit (30 min–4h config), start strictly future, horizon 30 days config, midnight not expressible (a booking carries one date), campus timezone Africa/Casablanca conversion.
- Persistence; confirmation; redirect/re-render.
- Tests: plain JUnit for rules (grid, duration, future, horizon, timezone), MockMvc for form success/validation failures + availability shows Occupied.

That is a decent chunk but comparable to a normal session ticket — likely fits one agent session using the standard workflow (TDD). I'd say it fits. But risk: timezone handling + configuration properties + form + view. Could split vertically: T4a "book a slot on the grid" (day view, form, grid/date/midnight/confirmation/persisted/occupied) and T4b "duration limit + horizon + future rules" (same page, more validation)? Hmm, the user said vertical slices each with a page and a MockMvc test. Possible split: (a) book a slot within same day: form, grid, one date, confirms and persists; (b) booking policy limits: duration min/max, strictly future, horizon, config-driven. Both touch page + tests. But T5 is double booking; if T4a books without future/horizon rules, users can book past/too-far bookings temporarily — acceptable in incremental build? It's a slice: booking works but policy not applied yet. Eh, that feels like splitting rules off, dressed as vertical slices.

I'll say: T4 fits one session as specified; no split. If evidence later shows it overruns, the fallback split is by coverage not by layer: (a) same-day booking on the grid (page + MockMvc), (b) policy limits (duration, future, horizon, config) on the same page + MockMvc. But recommend not pre-splitting.

Now Q6: in-memory vs file-based H2.

Facts/considerations:
- "embedded H2" required by instructor. H2 embedded modes: `jdbc:h2:mem:booking` (in-memory, vanishes when JVM stops) or `jdbc:h2:file:./data/booking` (file-based, persists across restarts in a single file, still embedded — same JVM).
- ADR-0002 previously rejected in-memory H2 as scaffolding (accounts/bookings vanish on restart, contradicts "who has this room across a boot"). But ADR-0002 is superseded by H2 ADR; still the concern is real: demo bookings should survive app restart.
- File-based H2 keeps the demo credible: stop app, restart, bookings still there; single-file embedded, no server, works on instructor's laptop; tests use `jdbc:h2:mem:` (per test context or unique name) for isolation.
- Risks of file-based: file lock prevents two JVMs opening the same file (embedded H2 allows only one process; actually H2 file DB can be opened by multiple processes if AUTO_SERVER=TRUE, else locked); need to gitignore the data directory; tests must never point at the file; schema init (spring.sql.init) runs every startup — data.sql needs idempotent upsert (already planned MERGE KEY(name)); `ddl-auto=validate` with `schema.sql` fine.
- Also H2 file path: configurable via property `spring.datasource.url` in application.properties (e.g., `jdbc:h2:file:./data/campus-booking`), dev data dir ignored. In prod? Out of scope (deployment out of scope per instructor).
- The instructor out-of-scope list says deployment/hosting out of scope, so file-based embedded is the "real" storage for demo.

Potential gotcha: instructor's wording "embedded H2" — both are embedded. File-based better matches "the persistent state lives in embedded H2". Recommendation: **file-based for the app, in-memory for tests**.

Also DEFAULT: two instances booting simultaneously? Not a concern now (no bootstrap admin). Single process. H2 file DB locked to one process; Spring Boot devtools restart? None.

Mention ADR should state the reversal of ADR-0002's rejection of in-memory/file H2 and why: instructor requires embedded H2.

Also: does the file DB survive `./mvnw verify`? Tests use in-memory, so yes no interference.

Wait one more nuance: `spring.sql.init.mode=always` + MERGE upsert works fine on file DB across restarts.

And config: DB path in property (not env var) — no credential needed for embedded H2. Keep `spring.datasource.url=jdbc:h2:file:./data/booking` in application.properties, tests override with `jdbc:h2:mem:booking;DB_CLOSE_DELAY=-1` etc. Good.

Also mention: `data/` added to .gitignore.

Now, answer format: acknowledge Q5 conditions (T4 fit judgment + T8 optional etc.) — brief. Then Q6 with recommendation.

Keep concise.

Q5 conditions recorded: T8 is optional, blocks nothing, runs only after T1–T7 merge, with a time box; fresh issues #16+ as sub-issues of #1 via `--add-sub-issue`; nothing touching `gh` until you approve each ticket's full text; T1 keeps existing test assertions byte-for-byte and states that the catalogue tests move from the HTTP-client-in-`@SpringBootTest` shape to `@SpringBootTest` + `@AutoConfigureMockMvc` (assertions unchanged, only the transport changes — that is what makes them MockMvc end-to-end tests as the handout requires).

**On condition 2:** I judge **T4 fits one agent session** and needs no pre-split. Its new code is one entity + repository, one config-bound validator with four rules, a form on the existing day view, and the tests — the timezone conversion is the only piece with real subtlety, and it is already pinned by ADR-0017. If it overruns, the fallback split is by coverage, not layer: (a) same-day booking on the grid (page + MockMvc), (b) the policy limits — duration, strictly future, horizon, config-driven (same page + MockMvc). Not "rules only".

---

❓ **Q6** — **In-memory or file-based embedded H2?**

| | In-memory (`jdbc:h2:mem:…`) | File-based (`jdbc:h2:file:./data/…`) |
|---|---|---|
| Embedded, no server, no Docker | Yes | Yes |
| Bookings survive an app restart | **No** — every boot is an empty timetable | **Yes** — the point of a persistent store holds |
| Demo for the instructor | Stop and start loses everything | Restart and the booked slot is still Occupied |
| Risk | None, but contradicts the "who has this room across a boot" concern that motivated ADR-0002 | One process at a time (H2 file lock; no `AUTO_SERVER`); the `data/` directory must be gitignored; tests must never point at it |
| Tests | Ideal — fresh database per context | Never used in tests |

What survives either way: `schema.sql` + `data.sql` re-run at startup, so the seed must be an idempotent upsert (H2 `MERGE INTO … KEY(name)`), which ADR-0009's "re-seeding never deletes a Room row" already demands.

➡️ **Recommend file-based for the running app, in-memory for tests.** `spring.datasource.url=jdbc:h2:file:./data/booking` in `application.properties`, `data/` in `.gitignore`, no credentials or environment variables for the datasource any more; tests override to `jdbc:h2:mem:…`. The ADR records the reversal of ADR-0002 explicitly: embedded H2 is the instructor's requirement, data across restarts is kept by choosing the file mode, and the old "two instances share one database" rationale is dropped because deployment is out of scope and H2 embedded is single-process by contract.

---

## User

Q5 conditions, corrected: T8 is dropped entirely, not optional. The handout puts
polished design out of scope. The set is 7 tickets (T1 to T7), and nothing refers
to a visual or accessibility pass. Fine on T4: one session, with your fallback
split by coverage (same-day booking on the grid, then the policy limits), never
"rules only" and "page only".

Q6: in-memory H2 (jdbc:h2:mem), for the running app and for tests. Reasons: the
schema grows ticket by ticket and a persistent file would go stale on each pull,
the demo must start from a clean timetable, and H2 file mode locks to one process.
Bookings do not survive a restart: record that as an accepted limitation in the
ADR, which supersedes ADR-0002 and ADR-0023. With an empty database at each start
there is no need for an upsert that never deletes rows or for the rule about seed
reclassification vs existing Bookings: simplify T1 and T6 accordingly, and tell me
which ADRs that touches (superseded, never edited in place).

The port stays 8083 (the instructor accepted it). Do not change it.
Show me the full ticket texts before any gh command. 

---

## Assistant

_Thinking:_

Now the user has settled Q6: in-memory H2 for both running app and tests. Consequences:
- T8 dropped; 7 tickets T1–T7.
- T1 simplified: no upsert needed (in-memory DB always empty at start; schema.sql + data.sql run once at startup). So `data.sql` can be plain INSERTs; no "never delete rows" rule.
- T6 simplified: no reclassification-vs-existing-bookings rule.
- Which ADRs this touches: 
  - ADR-0002 (PostgreSQL via Docker Compose) → superseded by new H2 ADR.
  - ADR-0023 (Pinned PostgreSQL version) → superseded by same H2 ADR.
  - ADR-0003 (tests on PostgreSQL Testcontainers) → also superseded? Hmm: the new H2 ADR could supersede 0002, 0003, 0023. The user says "which supersedes ADR-0002 and ADR-0023" and "tell me which ADRs that touches (superseded, never edited in place)". Also ADR-0009 (room catalogue fixed data) — its consequence "every environment must be seeded with same catalogue" and "re-seeding must not delete a Room row absent from seed", plus "reclassifying a room does not cancel existing bookings". With in-memory DB, seed re-run concern disappears and reclassification concern disappears. Does that mean ADR-0009 is superseded? Partially. The core of 0009 (catalogue is fixed data, fields informational, no screen) survives. The "removing a room from seed must not delete its row" consequence becomes moot. Per rule "superseded, never edited in place" — we could write a clarifying ADR or a new ADR superseding 0009? Hmm. ADR-0009's decision stands (fixed catalogue, no admin screen, restricted flag sole rule input). Its consequences that depended on persistent data become moot. The user asks: "With an empty database at each start there is no need for an upsert that never deletes rows or for the rule about seed reclassification vs existing Bookings: simplify T1 and T6 accordingly, and tell me which ADRs that touches (superseded, never edited in place)."

So the affected ADRs:
- ADR-0002 (PostgreSQL via Docker Compose) → Superseded by new ADR (embedded in-memory H2).
- ADR-0003 (tests on PostgreSQL Testcontainers) → Superseded by the same new ADR or a companion ADR (tests on in-memory H2, no Docker).
- ADR-0023 (pinned PostgreSQL 17 version) → Superseded by the H2 ADR.
- ADR-0009 (room catalogue is fixed data) → its "re-seeding never deletes a room row" and "reclassifying a room does not cancel bookings" consequences depend on persistence across boots. Does it get superseded? The decision "catalogue arrives via seed data or migration, fixed, no screens" survives; but the specific consequences about row deletion and reclassification are void. Options: (a) leave 0009 in force and note in the new ADR that the in-memory store voids those consequences (a "Clarifies/Amends" ADR); (b) supersede 0009 with a rewritten ADR containing the fixed-catalogue decision without the persistence clauses. Since "superseded, never edited in place" is the user's rule for ADRs that leave the scope or are replaced. Is 0009 "replaced"? Not wholly. Hmm. But we also have another new ADR for the switcher identity? Which ADRs does the change touch overall:
  - 0001 → superseded by new user-switcher ADR.
  - 0002, 0003, 0023 → superseded by new H2 ADR (maybe 0002+0003+0023 all by one "embedded in-memory H2" ADR — or two: runtime and tests? one ADR fine).
  - 0009 → revised? "ADR-0009 room-catalogue-is-fixed-data" includes re-seeding/reclassification consequences. In-memory H2 and "removal from seed" — rows never survive anyway. I'd mark a new ADR "Clarifies ADR-0009" that voids the deletion/reclassification consequences? Or supersede 0009 with a new one. Let me think about what's cleanest: A new ADR (e.g., "Room catalogue in a boot-fresh database") that supersedes the persistence-dependent consequences of 0009 while the catalogue decision stays. Simpler: list ADR-0009 as "Superseded by ADR-NNNN" with new ADR containing the whole fixed-catalogue decision minus the dead clauses. That's cleaner under the "never edit in place" rule and the user's framing ("which supersedes ... and which ADRs that touches"). I'll propose superseding 0009 too, with the new ADR restating the surviving decision (fixed catalogue, no screens, informational fields, only restricted read). Wait but ADR-0018 (equipment comma-separated + seed catalogue of 8 rooms, 3 restricted) clarifies 0009; if 0009 is superseded, 0018 should be referenced or superseded/absorbed too. Hmm, this is spiralling. Maybe better: do not supersede 0009 wholesale; instead the new H2 ADR explicitly notes ADR-0009's consequences about re-seeding/deletion/reclassification are moot because there is no persistent store to go stale; that is a precision, not a replacement. The user asked to tell which ADRs are touched. Let me present it clearly and recommend.

  - ADR-0010 (overlapping bookings refused): the rule survives, the PG enforcement is replaced by the Room row lock + app check → superseded by new double-booking ADR (per Q4 condition 1: "The ADR must say plainly that ADR-0010's 'enforced twice...' is replaced"). So 0010 → Superseded by new ADR.
  - ADR-0011 (campus timezone) and 0017 — survive, but their storage claim `timestamptz` (instant storage) — H2 has `TIMESTAMP WITH TIME ZONE`. Still fine. They survive. No edit needed? 0011 says "Times are stored as absolute instants (timestamptz)" — PostgreSQL type name; H2 supports `TIMESTAMP WITH TIME ZONE`. Might need clarification later, not now.
  - ADR-0012 (daily availability view) — survives, but mentions "students", "staff only"... fine; mentions "restricted room stays visible to everyone, marked as staff only" — fine. It mentions "names the reason". Fine. Mentions no ADMIN? It says "a booking attempt by a student is refused". OK.
  - ADR-0013 (personal overlap) → superseded (dropped; because the rule is dropped, maybe superseded by scope ADR? "Superseded by ADR-NNNN" pointing to the new scope ADR? Hmm. The user said mark ADR-0013 as superseded. Which new ADR supersedes it? A scope ADR could be one ADR recording the realignment — "Core scope reduced to five stories; Personal overlap and identity surface dropped"? Or point it to the ADR that lists out-of-scope. ADR-0015 (out of scope) and 0021 extend it. New out-of-scope ADR could supersede 0015, 0021, and 0013? Hmm, 0013 is a rule decision; mark "Superseded by ADR-NNNN" where NNNN is the new scope/cut ADR. That works.
  - ADR-0014 (user administration) → superseded by switcher ADR.
  - ADR-0015 (out of scope) → superseded by new out-of-scope ADR (rewritten list without accounts/email/etc; with Personal overlap added out).
  - ADR-0016 (campus email domains) → superseded by switcher ADR.
  - ADR-0018 → survives? Equipment text format and seed catalogue 8 rooms (3 restricted) — survives. The seed is now in-memory re-inserted each boot; unchanged otherwise. Fine.
  - ADR-0019 (self-registration replaces expired link) → superseded by switcher ADR.
  - ADR-0020 (bootstrap admin) → superseded by switcher ADR.
  - ADR-0021 (forgotten passwords out of scope) → superseded by new out-of-scope ADR (no passwords exist at all).
  - ADR-0022 (day view date range) → survives.
  - ADR-0008 (booker-only cancellation) → survives (maybe edits for "Staff and administrators" wording: "Staff and administrators have no power" — mentions administrators; light edit? ADRs never edited in place per user's rule for superseded ones; but 0008 not superseded. Hmm. The rule "Never delete an ADR: mark replaced ones as Superseded" doesn't forbid editing surviving ADRs. Earlier in Q3 the user said "ADR-0001 is not edited in place... Same for ADR-0013, and for every ADR that leaves the scope." Surviving ADRs can be edited or clarified. I'll address the ADR plan in the next question.)
  - ADR-0004, 0005, 0006, 0007 → survive (wording tweaks like "signed-in" maybe).
  - ADR-0012 mentions "students"/"staff only"; survives.

Now for this turn: respond to corrections; answer "which ADRs that touches" for the in-memory simplification:
- ADR-0002 → superseded (new H2 ADR).
- ADR-0003 → superseded (same H2 ADR; tests on in-memory H2, no Docker/Testcontainers).
- ADR-0023 → superseded (pinned PostgreSQL version; H2 version pinned by Spring Boot BOM 2.5.252 in the ADR or the H2 ADR).
- ADR-0009 → the two consequences die; propose either supersede 0009 with a rewritten fixed-catalogue ADR (also folding 0018?) or a "clarifies" note. Also ADR-0018 has a consequence "A Room's equipment can only change by editing the seed and shipping a release" — still true (seed is code). And 0018's consequence "every environment seeds same catalogue" fine. 0009's consequences: "reclassification waits for a release" still true; "removing a room from the seed must not delete its row" dies; "Every environment must be seeded with same catalogue" fine; "restricted status is a property of seeded data... depends on seed containing one" fine; "reclassifying a room does not cancel bookings already made in it" dies.
  Since only two consequences die and the decision stands, I'd propose: don't supersede 0009; record in the new H2 ADR that those two consequences are moot with an in-memory boot-fresh database. But the user asked "tell me which ADRs that touches (superseded, never edited in place)" — maybe they expect 0009 to be touched. I'll flag it explicitly as a decision for them: option (a) leave ADR-0009 in force and have the H2 ADR note the two dead consequences; option (b) supersede ADR-0009 with a rewritten fixed-catalogue ADR. Recommend (a)? Hmm. "Superseded, never edited in place" applies to replaced ones. 0009 isn't replaced — its decision is untouched. I lean (a) with clear pointer from the H2 ADR: "ADR-0009's consequences about re-seeding/removal/reclassification are moot because each boot starts empty." And ADR-0018 untouched.

Also note ADR-0004's consequence "PostgreSQL can enforce declaratively" — dead since 0010 superseded; 0004 says "which PostgreSQL can enforce declaratively rather than trusting every code path to remember it" — that's a consequence in 0004! In-memory H2 breaks that statement. Hmm — 0004's consequence mentions PostgreSQL enforcement. And ADR-0008's "The record still spans the original interval", fine. ADR-0007? no PG. ADR-0011: "stored as timestamptz" ok-ish in H2? H2 has TIMESTAMP WITH TIME ZONE, so fine. ADR-0012: no PG. ADR-0006 no. So ADR-0004 has a stale PostgreSQL sentence. Should we supersede 0004? Its decision (free intervals on 30-min grid) is unchanged; only a consequence sentence is obsolete. Approach: the new H2/double-booking ADR notes it supersedes the enforcement-related parts. Or a general principle: "superseding ADR replaces the whole decision; clarifications record the pointer." I need to present a coherent ADR plan anyway. The user asked "tell me which ADRs that touches (superseded, never edited in place)."

I think the right answer: list supersessions and the ADRs whose text references dead concepts (to be decided as either superseded or annotated). But user wants a clear statement. Let me carefully produce the full ADR disposition:

New ADRs to write (from grilling):
1. **User switcher replaces accounts** (supersedes 0001, 0014, 0016, 0019, 0020; and effectively the identity parts of 0007? no 0007 survives).
   Wait, which supersedes 0003? H2 test ADR. Could be same H2 ADR supersedes 0002, 0003, 0023. And 0023 is "pinned PostgreSQL version 17" → superseded by pinned-H2 ADR or H2 ADR.
2. **Embedded in-memory H2** (supersedes 0002, 0003, 0023; notes 0009/0004 consequences moot).
3. **Double booking enforced by Room row lock** (supersedes 0010; also touches 0004's consequence sentence — mention).
4. **Reduced scope / out of scope** (supersedes 0013, 0015, 0021). Does it supersede 0013? Personal overlap dropped → yes 0013 superseded by the scope ADR.
   Also 0001 is superseded by the switcher ADR (0001 also includes role ladder; new ADR restates roles = Student/Staff).
5. Maybe **room catalogue in a boot-fresh database**? as discussed, or notes in H2 ADR.

Does anything supersede 0012? no.
Does 0017 survive? yes.
Does 0018 survive? yes.
Does 0011 survive? yes.
Does 0005, 0006, 0009, 0022, 0008, 0007, 0004 survive? yes, with only wording mentions (e.g., 0008 says "Staff and administrators" — light in-place wording edit or leave? The instruction: "Never delete an ADR: mark replaced ones as superseded" — it doesn't bar small factual corrections to surviving ADRs like removing "Administrator". But earlier "Never silently change code" and ADRs are historical. Editing a surviving ADR to remove mention of a removed role... The user in Q3 said: "ADR-0001 is not edited in place... Same for ADR-0013, and for every ADR that leaves the scope." So for in-scope ADRs, editing is allowed. I think we'll handle exact edits in the next question (ADR plan) — but the user asked now "tell me which ADRs that touches (superseded, never edited in place)". So answer specifically for the in-memory simplification: superseded: 0002, 0003, 0023; plus consequences in 0009 and 0004 mentioned as moot. I'll also give the full supersede map briefly since I have it, or defer? The user said "tell me which ADRs that touches" — scoped to the in-memory/seed simplification. I'll answer that and offer the full map as the next question.

Now also the user says: "The port stays 8083 (the instructor accepted it). Do not change it." — fine, note it.

"Show me the full ticket texts before any gh command." — So next I could show ticket texts, but they also asked questions sequentially; the last instruction is "Show me the full ticket texts before any gh command." It's not "next question: X" except they gave instructions. Remaining frontier:
- ADR plan / numbering + which existing ADRs supersede which, and exact wording edits to surviving ADRs.
- Spec update? The spec rewrite is part of the change; parameters settled.
- Ticket texts (T1–T7) before gh.
- Also whether seed roster specifics: names of the 3 Students and 1 Staff (I proposed "say 4 users"). Ticket T2 needs names. Need to ask? Could propose names in ticket text and get approval when they read the full ticket texts. Fine — details in ticket draft; user approves.
- The implementation area: how the switcher works on pages (e.g., dropdown + POST), labels; likely fine in tickets.
- Whether repo gets a ticket list? Not asked.

Next question: I think the ADR plan (numbering, supersede map, and what happens to surviving ADRs' stale wording) is the next open decision. But also the user might expect me to proceed to show ticket texts soon. The instruction "Show me the full ticket texts before any gh command" suggests when I get to creating issues. The natural next turn after answering "which ADRs" is the ADR plan question, then ticket texts.

Let me answer now:
1. Confirm corrections: 7 tickets T1–T7, T8 dropped; no visual/accessibility pass anywhere; T4 one session with fallback split by coverage.
2. Q6 accepted: in-memory H2 `jdbc:h2:mem`, running app and tests. Record accepted limitation in ADR.
3. Simplified T1 and T6:
   - T1: no upsert — plain `INSERT`s into `data.sql`; schema+data initialized once per boot (fresh empty DB each start); tests each get fresh in-memory DB; no deletion/idempotence requirements; no `data/` dir or gitignore. T1 still: H2 dependency, drop PG driver + Testcontainers, delete compose.yaml, DB env vars out of .env.example, delete PostgresImage, move catalogue test to @SpringBootTest + @AutoConfigureMockMvc keeping assertions identical, CI without Docker, remove Known gap section. Also port 8083 stays — assertion? no change.
   - T6: drop reclassification AC; the rest.
4. ADRs touched by the in-memory simplification:
   - **Superseded:** ADR-0002 (PostgreSQL/Compose), ADR-0003 (Testcontainers tests), ADR-0023 (pinned PostgreSQL 17) — by the new embedded-H2 ADR.
   - **Moot consequences, decision survives:** ADR-0009 ("re-seeding must not delete a row absent from the seed"; "reclassifying a Room does not cancel existing Bookings") and ADR-0004 ("PostgreSQL can enforce the overlap rule declaratively"). Propose: ADR-0009 and ADR-0004 are *not* superseded; the new H2 ADR records that those consequences are voided because each boot starts empty and the rule is enforced by the Room lock (the lock ADR). Or, should 0004 be superseded by 0010's replacement? 0004's decision is grid; only its consequence mentions PG. Note it.
   - Maybe also ADR-0009's "every environment must be seeded with the same catalogue" — still true (seed in repo runs each boot). "Removing a room from the seed must not delete its row" → moot. Good.
5. The rest of ticket texts: offer to handle next — I should ask the next question: ADR plan? Or just say "ready to show ticket texts"? Since user said "Show me the full ticket texts before any gh command", they want to review tickets. But the remaining decisions: ADR numbering and exact supersede mapping is a decision to grill. Could ask it as Q7. Alternatively, drafting tickets doesn't require the ADR numbering if we use placeholders "the new H2 ADR". Hmm, tickets reference ADRs. Let me ask the ADR plan question first (one question), then produce tickets.

Let me formulate Q7 (ADR plan) — but the user's last line was instruction not question. Still I should continue the grill one question at a time. I'll ask: "Confirm the ADR plan?" with a table:

New ADRs (next free numbers: 0024–0028):
- 0024 **User switcher replaces accounts and roles-based sign-in** — supersedes 0001, 0014, 0016, 0019, 0020. Decides: seeded User (name, Role: Student|Staff), 3 Students + 1 Staff, header switcher, session attribute, default first Student in seed order; no passwords, no email, no Spring Security; explicitly a demo choice, not security; current user is client-chosen. Also references glossary terms removed.
- 0025 **Embedded in-memory H2 for the app and the tests** — supersedes 0002, 0003, 0023. H2 2.5.252 (Spring Boot BOM); `jdbc:h2:mem`; fresh empty DB each boot; accepted limitation: data/bookings do not survive restart; tests same engine, no Docker/Testcontainers; seed is plain INSERTs run at startup; no re-seed rules needed (moots ADR-0009's two consequences and ADR-0004's PG sentence? no, that's 0010). Maybe combine: mentions ADR-0009 consequences moot and ADR-0004 consequence.
- 0026 **Double booking refused by a per-Room serialized transaction** — supersedes 0010. Plain statement: replaces "enforced twice, database last word" with "enforced once, inside a per-Room serialized transaction"; `SELECT … FOR UPDATE` on Room row via `@Lock(PESSIMISTIC_WRITE)`; overlap predicate `start < requestedEnd AND end > requestedStart`, un-cancelled only; touching allowed; no H2 exclusion constraint; deterministic concurrency test.
- 0027 **Reduced core scope: five stories, Personal overlap dropped** — supersedes 0013, 0015, 0021 (and maybe 0019? no 0019 identity). Wait, 0015 out-of-scope list is bigger than scope; the new out-of-scope ADR supersedes 0015 and 0021. Does 0013 get superseded by 0027? yes. Hmm, maybe 0027 = "Core scope is five stories; ..." supersedes 0013, 0015, 0021. Also does it supersede 0001? No, 0024 does.
  What about ADR-0014 (user administration) — superseded by 0024. ADR-0016, 0019, 0020 — superseded by 0024.
- Maybe 0028 **Room catalogue in a boot-fresh database**? If we don't supersede 0009, no need. Let me recommend 4 new ADRs (0024–0027).

Surviving ADRs with stale wording needing a small edit or left alone:
- 0004 (consequence "PostgreSQL can enforce declaratively") — decision to be recorded as superseded by 0025/0026 pointer? I'd say note in 0026: "This ADR and 0025 record that ADR-0004's consequence about PostgreSQL enforcement no longer holds." Or should we just not edit.
- 0008: mentions "Staff and administrators have no power over another user's booking" — Administrator gone. Edit to "Staff have no power..." or leave as historical? Leaving says administrators have no power — harmless but references nonexistent role. The user's rule: "Never delete an ADR: mark replaced ones as 'Superseded by ADR-NNNN'". In-place edits to surviving ADRs weren't forbidden. But the spirit of ADRs is immutable records. I'd propose a light scrub of dead role/concept mentions in surviving ADRs (0005? no; 0006? no; 0007? "any signed-in user" yes; 0008 "Staff and administrators", "user's own bookings are shown..."; 0009 "no role — ADMIN included"; 0011? "campus"; 0012 "students", "staff only"? "students" is fine, "a booking attempt by a student"; 0012 says "Which rooms a user may actually book follows their role"; mentions "Restricted room stays visible to everyone" fine; 0009 says "no role — `ADMIN` included"), or leave them as originally written. Options for Q7: (a) edit surviving ADRs' wording in place (minimal scrub of dead roles/terms); (b) leave surviving ADRs untouched and let the new ADRs note the current vocabulary. Recommend? Hmm. The user said earlier in Q3 condition 1: "ADR-0001 is not edited in place. ... Same for ADR-0013, and for every ADR that leaves the scope." — implying in-scope ADRs may be edited. And the spec says "Vocabulary is the glossary's, exactly". I think a light edit of surviving ADRs to drop dead references (ADMIN, signed-in, PostgreSQL where stale) is fine and desirable. But careful: "Never silently change code: trace changes in ADRs, spec and tickets" — edits are visible in git history. I'll ask in Q7 with recommendation (a): scrub surviving ADRs of dead roles/terms where the decision stands, and record each supersession line.

Hmm, the amount here is getting big. But it's a real decision set. Let me keep the Q7 table compact and ask to confirm the plan + the scrub choice.

Also the ADR file naming: `0024-user-switcher-replaces-accounts.md` etc. Marking superseded ADRs: add line near the top: `_Superseded by [ADR-0024](0024-...).md._` (they already use `Clarifies` headers with that link style).

Let me also verify next free ADR number: existing up to 0023, so 0024–0027. Good.

One more check: the user said Q6 ADR "supersedes ADR-0002 and ADR-0023" — they didn't mention 0003. I think 0003 must be superseded too (Testcontainers on PostgreSQL). Yes include it; they'll confirm.

Now compose the response. Keep it tight but complete. Answer the ADR-touched question first (they asked directly), then Q7.

Wait — should I put the full superseded map into the answer or into Q7? The direct ask: "tell me which ADRs that touches (superseded, never edited in place)". So answer: 0002, 0003, 0023 superseded by the new H2 ADR; plus note 0009/0004 consequences moot (not superseded since decisions stand — flag if they want those superseded too). Then Q7 is the full ADR plan for confirmation.

Maybe merge: the full map is exactly what they need. Present as answer + Q7 confirm.

Let me write.

For Q7 table:

| New ADR | Title | Supersedes |
|---|---|---|
| 0024 | User switcher replaces accounts, sign-in and roles ladder... | 0001, 0014, 0016, 0019, 0020 |
| 0025 | Embedded in-memory H2 for app and tests | 0002, 0003, 0023 |
| 0026 | Double booking refused by per-Room serialized transaction (Room row lock) | 0010 |
| 0027 | Core scope cut to five stories; Personal overlap dropped | 0013, 0015, 0021 |

Surviving untouched: 0004, 0005, 0006, 0007, 0008, 0009, 0011, 0012, 0017, 0018, 0022 — with a light wording scrub (dead roles/terms) where they mention ADMIN/Administrator/sign-in/PostgreSQL as the enforcer: 0004 (one consequence), 0007 ("signed-in"), 0008 (Staff and administrators), 0009 (ADMIN included; two boot-persistence consequences noted in 0025), 0012 ("signed-in"? let me check: 0012 mentions "a user" mostly; "students" - fine; "staff only" fine; "follows their role" fine. It says "a restricted room stays visible to everyone" fine), 0007 says "Any signed-in user" and "signed-in users" - scrub. 0011 says timestamptz — H2 has TIMESTAMP WITH TIME ZONE, so maybe clarify; leave. 0017 fine. 0005/0006/0022 fine. 0018 fine. 0008 mentions "Staff and administrators have no power" and "Staff and administrators see..." hmm that's 0007: "Staff and Administrators see other people's bookings". scrub.

Alternatively don't scrub and list them as historical. Which to recommend? Hmm. The user is strict about ADRs: "Never delete an ADR: mark replaced ones as 'Superseded by ADR-NNNN'". They allowed edits to ADR-0001? No—they said ADR-0001 is not edited in place. For surviving ADRs they haven't spoken. Given the glossary's exactness requirement, I think light scrub is right: an in-force ADR should not name a role that no longer exists. But it also risks "editing history". Standard ADR practice: accepted ADRs are immutable; corrections happen via new ADR. Since the user chose immutability for superseded ones, I think they'd prefer new-ADR clarifications for surviving ones too? Hmm. But there's a middle: the "Superseded by" marker is itself an edit to the old ADR (allowed/required). So editing old files is acceptable when marking status. For in-force ADRs, a wording scrub could be considered a change of the record.

I'll present both and recommend: **light scrub of dead-role/term wording in the surviving ADRs**, because the spec header says ADRs are authoritative and must speak current vocabulary; the decisions don't change, only role names ("Administrator" → removed) and a couple of dead consequences get a pointer. And note the alternative (leave untouched, let 0024–0027 carry the correction).

Hmm wait: The user did say "Never delete an ADR: mark replaced ones as 'Superseded by ADR-NNNN'." and in Q3 "for every ADR that leaves the scope" supersede. The surviving ones are 0004–0012, 0017, 0018, 0022 minus 0010, 0013 → 0004,0005,0006,0007,0008,0009,0011,0012,0017,0018,0022. Good.

Also note: ADR-0012 has a sentence: "Which rooms a user may actually book follows their role, not the view: a restricted room stays visible to everyone, marked as staff only, and a booking attempt by a student is refused with a message that names the reason." — fine with Student/Staff.

ADR-0008: "Staff and administrators have no power over another user's booking" → "Staff have no power..." Also "A user's own bookings are shown on one screen, split into upcoming and past" — S4 keeps one list; the new spec says one "My bookings" list; is split upcoming/past still required? Earlier I proposed "one My bookings list" not split. ADR-0008 says split into upcoming and past in "Where the user sees it". Does S4 keep the split? In my Q3 table I wrote "one 'My bookings' list". Hmm, the ADR-0008's "Where the user sees it" says split upcoming/past and cancel action only on upcoming. If we keep ADR-0008 and the ticket T7 says one list, that contradicts ADR-0008 lightly. Options: keep the split (upcoming/past) as ADR-0008 says; it's not much work. In my Q3 table I wrote "one 'My bookings' list" — ambiguous, could still be one screen split in two groups (ADR-0008 says "shown on one screen, split into upcoming and past"). Yes! "one screen, split into upcoming and past" — that matches. Good, T7 says one screen split upcoming/past. I earlier wrote in Q3 "one 'My bookings' list" and in T7 "One list" — should be "one screen split into upcoming and past groups" per ADR-0008. I'll make T7 text follow ADR-0008. Fine, note in ticket draft.

Also ADR-0008 says "The cancel action exists only on the upcoming group" — fine, keep.

Now, write answer + Q7.

Keep it reasonably concise. Let me draft.

Also respond to port: "Port stays 8083, untouched." Good.

One more thing: with in-memory H2 and tests, the tests could use `jdbc:h2:mem:testdb` etc. Spring context caching shares DB across test classes in same context — each ticket's tests should be isolated. Ticket T1 can state: each test class uses its own in-memory database name or `@Sql` cleanup, since the same JVM context can be reused. Actually different contexts per configuration (same properties → same cached context → same in-memory DB persists across test classes within a run!). Since DB is `jdbc:h2:mem:booking`, all @SpringBootTest with same context share the DB. Tests may create bookings → interference across test classes. Need a strategy: use `@DirtiesContext`? or unique DB name per test class via `@DynamicPropertySource`/`spring.datasource.url=jdbc:h2:mem:${random.uuid}`, or `@Sql` truncate. Ticket T1 should state how: each test class gets a fresh database (e.g. `spring.datasource.url=jdbc:h2:mem:testdb-${random.uuid}` or `@DynamicPropertySource`). Good detail to include in T1 AC — I'll mention when drafting ticket texts. Not needed for Q7.

Write now.

All corrections recorded: **7 tickets (T1–T7)**, T8 deleted rather than demoted, no visual/accessibility pass anywhere in the spec or tickets; T4 one session with the coverage-based fallback if it overruns; port **8083** untouched. Q6 settled: `jdbc:h2:mem` for both the running app and tests, clean timetable at each boot, and the ADR states the limitation plainly — bookings do not survive a restart.

**T1/T6 simplifications:** T1 loses the upsert — `data.sql` becomes plain `INSERT`s run once against the fresh database; no never-delete rule, no `data/` directory, no `.gitignore` entry. T6 loses the reclassification-across-bookings criterion entirely.

**ADRs the in-memory decision touches:**
- **Superseded:** ADR-0002 (PostgreSQL/Compose), **ADR-0003** (Testcontainers against PostgreSQL — it must go too, not only 0002 and 0023), ADR-0023 (pinned PostgreSQL 17). All by the new H2 ADR.
- **Decision stands, consequence dies:** ADR-0009's last two consequences ("removing a Room from the seed must not delete its row"; "reclassifying a Room does not cancel existing Bookings") have no subject in a boot-fresh database; ADR-0004's consequence "PostgreSQL can enforce declaratively" is no longer true (the lock ADR replaces it). I would **not** supersede 0009 or 0004 for this — their decisions are untouched and the new ADRs note the dead consequences — unless you prefer them rewritten too.

---

❓ **Q7** — **Confirm the ADR plan: four new ADRs, 0024–0027.** Next free number is 0024; all references use relative links like the existing `Clarifies` headers.

| New ADR | Decision it records | `Superseded by` stamped on |
|---|---|---|
| **0024** — User switcher replaces accounts, sign-in and activation | Seeded `User` (name, Role) with Role = Student or Staff; 3 Students + 1 Staff in seed order; header switcher storing the choice in the HTTP session; default = first Student; no email, no password, no Administrator, no Spring Security; explicitly a demo identity — a client choice, not a security mechanism (your Q1 limitation stated verbatim) | 0001, 0014, 0016, 0019, 0020 |
| **0025** — Embedded in-memory H2 for the app and the tests | H2 2.5.252 via the Spring Boot BOM; `jdbc:h2:mem`; schema + plain seed run at each boot; tests on the same engine with no Docker/Testcontainers; accepted limitation: Bookings vanish on restart; notes ADR-0009's two seed-persistence consequences and ADR-0004's PostgreSQL-enforcement sentence are void | 0002, 0003, 0023 |
| **0026** — Double booking refused inside a per-Room serialized transaction | Replaces ADR-0010's "enforced twice, the database is the last word" with "enforced once, inside a per-Room serialized transaction" because H2 has no exclusion constraint; `SELECT … FOR UPDATE` on the Room row (`@Lock(PESSIMISTIC_WRITE)`), then overlap query (`start < requestedEnd AND end > requestedStart`, un-cancelled rows), then insert; touching allowed; deterministic concurrency test required, verified on H2 2.5.252 | 0010 |
| **0027** — Core scope is five stories; Personal overlap dropped | S1–S5 as tabled; Personal overlap leaves the product; rewritten Out-of-Scope list (no accounts/activation/mail/domains/administrator/passwords/role changes; adds Personal overlap and the dropped identity surface) | 0013, 0015, 0021 |

**Surviving in force, no supersession:** 0004, 0005, 0006, 0007, 0008, 0009, 0011, 0012, 0017, 0018, 0022. Several still name dead concepts in passing: 0007 ("signed-in user", "Staff and Administrators see…"), 0008 ("Staff and administrators have no power…"), 0009 ("no role — `ADMIN` included"), 0004 (the PostgreSQL sentence). Two choices: **(a)** scrub those phrases in place — the decision is unchanged, only a removed role/engine name goes; or **(b)** leave them untouched and let 0025/0026 carry the correction. I lean (a) for a readable set of authoritative ADRs, but (b) is the stricter immutability line.

➡️ **Recommend the table as written, new ADRs 0024–0027, and (a) light scrub of the six dead phrases** in surviving ADRs. After you confirm, the next thing I show you is the full text of T1–T7 — nothing touches `gh` until you approve each.

---

## User

Yes to Q7: four new ADRs 0024 to 0027 as tabled, with these conditions.
1. Carry forward what survives. ADR-0024 must restate the restricted-room rule
   from ADR-0001 (a Student is refused with the restriction named, Staff may book,
   the Room stays visible and marked), since ADR-0001 is superseded. ADR-0026 must
   restate the non-database parts of ADR-0010: touching intervals allowed, the
   refusal names the occupying interval, the form keeps the inputs, cancelled
   bookings free the slot. Check every other superseded ADR the same way and list
   what each new ADR takes over.
2. Choice (b), not (a): do not edit any phrase inside a surviving ADR. Add only a
   one-line "Clarified by ADR-00NN" header to ADR-0004, ADR-0007, ADR-0008 and
   ADR-0009, following the existing "Clarifies" header format, and let the new
   ADRs carry the correction.
Then show me the full text of T1 to T7. Nothing touches gh until I approve each. 

---

## Assistant

_Thinking:_

The user says yes to Q7 with conditions:
1. Carry forward what survives from each superseded ADR into the new ones. ADR-0024 must restate the restricted-room rule from ADR-0001. ADR-0026 must restate non-database parts of ADR-0010. Check every other superseded ADR the same way and list what each new ADR takes over.
2. Choice (b): don't edit any phrase inside surviving ADR. Add only a one-line "Clarified by ADR-00NN" header to ADR-0004, ADR-0007, ADR-0008 and ADR-0009, following existing "Clarifies" header format.

Then show full text of T1 to T7.

Wait — the order: they say "Then show me the full text of T1 to T7." Should I do the carry-forward analysis and the header changes now and show ticket texts? The instruction is to show the full ticket text. I need to:

1. Perform the supersession carry-forward listing (analysis text in my reply + the ADR writing comes later when we write ADRs; but the user asks "Check every other superseded ADR the same way and list what each new ADR takes over"). Do this now.
2. Do the "Clarified by" header edits to ADR-0004, 0007, 0008, 0009? They asked to "Add only a one-line 'Clarified by ADR-00NN' header..." — should I apply that now? It's a doc edit decided. Yes, apply those 4 line edits (no phrase edits inside). That's part of the plan confirmation, allowed now.
3. Show T1–T7 full text, not yet touching gh.

Wait — which ADRs need clarified-by headers?
- ADR-0004 (consequence "PostgreSQL can enforce declaratively") → clarified by ADR-0025 or 0026? The H2 ADR (0025) or lock ADR (0026). The sentence is in ADR-0004: "The double-booking rule is one interval-intersection predicate, which PostgreSQL can enforce declaratively rather than trusting every code path to remember it." That's about enforcement → ADR-0026 (double booking), or 0025 (H2). I'd say 0026.
- ADR-0007 ("signed-in user", "Staff and Administrators see...") → clarified by 0024 (switcher).
- ADR-0008 ("Staff and administrators have no power") → clarified by 0024.
- ADR-0009 ("no role — ADMIN included", re-seeding consequences) → clarified by 0024 for ADMIN mention and 0025 for seed persistence. Hmm one-line header; can list both? "Clarified by ADR-0024 and ADR-0025." The user said one-line "Clarified by ADR-00NN" header. I can write `_Clarified by [ADR-0024](...) and [ADR-0025](...)._` Let me think: 0009's dead things: "no role — ADMIN included" (0024); "removing a Room from the seed must not delete its row" / "reclassifying ..." (0025 in-memory). So list both 0024 and 0025.
- Also ADR-0004: only 0026? ADR-0004 consequence mentions PostgreSQL; 0025 replaces the engine; 0026 replaces enforcement. I'd add both 0025 and 0026? Hmm "Clarified by ADR-0026" may suffice, but the engine change is 0025 too. Let me decide: ADR-0004's stale text is exactly the enforcement sentence → 0026. I'll use 0026 only. Hmm, but "Clarified by ADR-0025 and ADR-0026" is more complete. The user named four files: 0004, 0007, 0008, 0009. They didn't specify which target. I'll pick: 0004 → 0026 (enforcement); 0007 → 0024; 0008 → 0024; 0009 → 0024 and 0025. Should I explain in reply. Good.

Also the header format from existing ADRs: e.g., ADR-0016:
```
_Clarifies [ADR-0001](0001-identity-and-role-based-access.md): the campus domain check on both account-creation paths._
```
The header is italic line right after the title (H1). So for old ADRs: `_Clarified by [ADR-0024](0024-...).md: ..._`? Wait "following the existing 'Clarifies' header format". Inverse: `_Clarified by [ADR-0024](0024-...): ..._`. I'll write one line, e.g.:

ADR-0004:
`_Clarified by [ADR-0026](0026-double-booking-per-room-lock.md): enforcement is the Room row lock, not a PostgreSQL constraint._`

Hmm "one-line 'Clarified by ADR-00NN' header" — keep it short. File naming: I need future ADR filenames. Decide now: 
- 0024-user-switcher-replaces-accounts.md
- 0025-embedded-in-memory-h2.md
- 0026-double-booking-per-room-lock.md
- 0027-core-scope-five-stories.md

These will be linked. Since ADRs 0024–0027 don't exist yet, links will be created later when we write them. Should I create ADRs now? The user says "Then show me the full text of T1 to T7." The grilling session's goal is doc updates. Order: the user probably expects messages showing ticket text for approval before gh; and ADRs written too. Hmm. The user's instruction: "Yes to Q7: four new ADRs 0024 to 0027 as tabled, with these conditions. 1. ... 2. ... Then show me the full text of T1 to T7."

Do I now write the 4 ADRs? They approved the plan. The user said earlier "Write an ADR for each decision." I think yes: write ADR-0024..0027 now with the carry-forward content, add the Clarified-by headers to 0004/0007/0008/0009, add Superseded-by lines to 0001, 0002, 0003, 0010, 0013, 0014, 0015, 0016, 0019, 0020, 0021, 0023. Then show ticket texts T1–T7 for approval.

Hmm, but did the user ask me to apply the Superseded markers now? They said "Yes to Q7: four new ADRs 0024 to 0027 as tabled, with these conditions." Yes, so writing the four ADRs and stamping the superseded ones and clarification headers is approved. That's a lot of writing but it's the actual task. Then tickets shown in chat for approval (no gh yet). Also update GLOSSARY (done) and product-spec? The spec rewrite — is that approved? Not yet reviewed. Hmm. The order in the user's flow: "Show me the full ticket texts before any gh command." Product spec: earlier they said "update decisions/spec/tickets". We've settled all decisions for the spec. I could rewrite product-spec now too — but it's large and not explicitly approved. Let's focus on what the user asked in this turn: ADRs 0024–0027 (approved by answering yes to Q7), the Clarified-by headers (explicitly requested), carry-forward list, then ticket texts T1–T7 in chat.

Actually — "Write an ADR for each decision" was in the original request. Yes, writing ADRs is the intended deliverable. Let me write them well.

Also "Never delete an ADR: mark replaced ones as 'Superseded by ADR-NNNN'". So add to the 12 superseded ADRs a line right under the title: `_Superseded by [ADR-00NN](file.md)._`

Which superseded by which:
- 0001 → 0024
- 0002 → 0025
- 0003 → 0025
- 0010 → 0026
- 0013 → 0027
- 0014 → 0024
- 0015 → 0027
- 0016 → 0024
- 0019 → 0024
- 0020 → 0024
- 0021 → 0027
- 0023 → 0025

Clarified by:
- 0004 → 0026
- 0007 → 0024
- 0008 → 0024
- 0009 → 0024, 0025

Wait, should 0007 mention "signed-in user" → clarified by 0024, yes. 0008 "Staff and administrators" → 0024. Good.

Now, condition 1: carry forward what survives. Need to go through each superseded ADR and extract what moves into the new ADR:

**ADR-0001 (identity and RBAC)** → into **0024**:
- Role ladder idea replaced; what survives:
  - Roles: Student or Staff (Administrator gone); every User has exactly one Role.
  - Student may book any Room that is not a Restricted room.
  - Staff may book any Room, including a Restricted room.
  - Restricted room rule (from ADR-0001 + ADR-0012? that's 0012 not superseded): a Student attempting a restricted room is refused with a message that names the restriction, distinguishable from other refusals; the restricted room stays visible in day view marked staff only; the restriction governs creation, not ownership (0009 survives).
  - Booking ownership fixed at creation; cancellation booker-only (ADR-0008, not superseded).
  - Who is booking known via User.
  - No auth decisions etc.

**ADR-0014 (user administration)** → into 0024: surviving pieces? Users are seeded, fixed data — no create/edit/delete/role change; roster = seed data, 3 Students + 1 Staff. Users never deleted (no admin). Nothing else really.

**ADR-0016 (campus email domains)** → into 0024: nothing survives (no email at all). State explicitly: nothing carried forward.

**ADR-0019 (self-registration re-register)** → into 0024: nothing survives. Nothing carried.

**ADR-0020 (bootstrap admin)** → into 0024: nothing carried (no admin, no startup credential). Note startup check gone; the only startup checks remaining? The timezone startup check (ADR-0011/0017) survives — not superseded.

**ADR-0002 (PostgreSQL/Compose)** → into **0025**:
- What survives: Spring Data JPA as persistence approach (entities, repositories, services keep their shape — only the database underneath changes). Data lives in a database the app cannot start without? Hmm — in-memory H2 embedded: the app always has a DB (auto-configured). Do we keep "no credential in source tree" — no credentials at all now. What survives: persistence through Spring Data JPA; schema explicit (schema.sql) + seed data; `ddl-auto=validate`; the configuration idea? Nothing about docker/env.
- Actually ADR-0002's decision: "Persistent state lives in PostgreSQL run via Docker Compose with named volume; datasource config from env; Spring Data JPA remains the persistence approach." Carried: Spring Data JPA remains the persistence approach; schema/seed live in the source tree; no credential in the source tree (trivially, none at all). Rejected options: maybe carry the considered-option reasoning about in-memory H2? No — now in-memory H2 is chosen, though with limitation accepted.

**ADR-0003 (tests on Testcontainers)** → into 0025:
- What survives: integration tests run against the same database engine as production (same engine, fresh/isolated data per test run, no shared leftovers); `./mvnw verify` gate; tests isolated per run. We carry: tests run on H2 the same engine as the app; each test gets an isolated, empty database (fresh in-memory per test class/context so no test depends on another's leftovers); no Docker needed. The old considered option "H2 for unit and slice tests, Testcontainers for repository tests" → rejected, now single engine everywhere.

**ADR-0023 (pinned PostgreSQL version)** → into 0025:
- What survives: single pinned version, declared in one place, so app and tests cannot drift. Carried: H2 version is whatever Spring Boot 4.2.0's BOM manages (2.5.252), not typed into the source; one place (the parent BOM) pins it and both app and tests use it.

**ADR-0010 (overlapping bookings refused)** → into **0026**:
- Carry: overlap definition: each starts before the other ends; refusal of the later request; touching allowed, no buffer; no exception for any Role; cancelled booking no longer occupies its room and does not block a new one; refusal must reach user as clear, specific message distinguishable from field validation and restricted-room refusal (also 0012); on refusal the form keeps inputs and shows occupied bands (from 0010? that's 0012 mostly, but Q user says "the form keeps the inputs").
- Dropped: PostgreSQL exclusion constraint/range type/btree_gist/"enforced twice".

**ADR-0013 (personal overlap)** → into **0027**:
- Carry: nothing as a rule; the refusal distinctness from 0010 ("different message") is now moot because pure personal overlap isn't refused. What survives? The concept of "a user may hold several non-overlapping bookings on a day in different rooms" is simply normal. Also the concurrency rationale ("double-submitted form or two open tabs") — now only the double-booking rule guards it. Carry forward: explicit statement that a User may hold overlapping Bookings in different Rooms. Also glossary removal.

**ADR-0015 (out of scope)** → into **0027**:
- Carry forward the out-of-scope items that still apply and drop the ones that no longer make sense:
  Old list:
  - Email notifications — now no mail at all (any notification out of scope).
  - Recurring/series bookings — keep.
  - Searching/filtering rooms — keep.
  - Managing room catalogue — keep.
  - Deleting users, or resetting/viewing passwords — now no passwords, and users are seed data; carry as "user administration of any kind (create/edit/delete Users, roles)" — well, role changes are gone too. Rewrite item: "Editing the User roster or Roles in the app" out of scope.
  - Minting additional administrators — moot (no Administrator) — could be absorbed.
  - Per-user timezones — keep.
  - Buffers between bookings — keep.
  - Administrators cancelling/editing other people's bookings — now "Staff cannot cancel or edit another User's Booking" — keep adapted ("Nobody cancels another User's Booking").
  - Anonymous browsing; day view requires signing in → now: day view requires a Current User (always the default first Student if none picked). Hmm — is anonymous browsing still out of scope? With switcher, there is always a Current User. So "anonymous browsing" doesn't exist; drop or restate: "No anonymous session: the Current User defaults to the first Student."
  - Bookings that cross midnight — keep.
  - Suggesting free gaps / adjusting requested interval — keep.
  - Analytics, exports, reporting — keep.
  - Forgotten passwords (ADR-0021) — moot (no passwords) — becomes part of no-accounts.
  - Add: Personal overlap not enforced (a User may hold overlapping Bookings in different Rooms).
  - Add: real accounts, sign-in, passwords, activation, self-registration, email, Administrator (all replaced by switcher).
  - Add: visual/accessibility polish? Hmm, "polished design" is out of scope per instructor. Should the out-of-scope list mention visual/accessibility pass? The user said T8 dropped and "nothing refers to a visual or accessibility pass." So do NOT include a visual/accessibility pass item. Right — nothing refers to it. So don't mention it.

**ADR-0021 (forgotten passwords)** → into 0027: nothing to carry except the out-of-scope note that there are no credentials to recover; the "operator action" limitation dies. Keep as out-of-scope list item? Since no passwords exist, we can just include "any credential recovery" no. Better: 0027 records that ADR-0021 is moot because there are no passwords or accounts; the identity surface is replaced by 0024.

Also ADR-0024 carry from ADR-0014: user list admin gone; Users are seed data fixed like room catalogue. Any surviving constraint: "users never deleted; promotion keeps bookings" moot.

**ADR-0027** carries from 0013, 0015, 0021, and also states the five stories S1–S5 and what dropped.

Also note: **0000? no**.

Also new ADR-0025 must say accepted limitation: bookings do not survive restart; and that H2 embedded is the instructor requirement; reason for in-memory (schema grows ticket by ticket; demo clean start; file mode locks one process). And that it supersedes 0002, 0003, 0023. And the seed simplification (plain INSERTs, no upsert/never-delete; every boot re-creates rows) and points to ADR-0009 clarified-by.

ADR-0026: mechanism: `@Transactional`, Room row lock via `SELECT ... FOR UPDATE` on Room, overlap query on un-cancelled bookings, insert. H2 has no exclusion constraints/range types. Consequence: replaced "enforced twice..." with "enforced once, inside a per-Room serialized transaction". Cancellation marker column introduced in T5 (wait—do we still need the cancelled flag in T5 if personal overlap dropped? yes for double booking: cancelled booking frees the room, so overlap query filters cancelled=false; the column gets added in T5 per old ticket). Tests: plain JUnit predicate, MockMvc refusal, deterministic concurrency test red on check-only green on lock, verified on H2 2.5.252; if cannot be reliable, report not keep flaky test.

Also 0024 should mention: Current User default = first Student in seed order; switcher stores in HTTP session; client choice not credential; no Spring Security; no email; User has name + Role only; 3 Students + 1 Staff seed; Role enum; the restricted-room rule carried; bookings booker-only (refer 0008); no Administrator.

Hold on: "Carry forward what survives... list what each new ADR takes over." They asked to list; this list will be in my reply and reflected inside the new ADRs ("What it takes over from..." sections). Good idea to put a "Carried forward from superseded ADRs" section in each new ADR.

Let me also double check filenames/naming convention: files are `0001-identity-and-role-based-access.md`, etc. So:
- `0024-user-switcher-replaces-accounts.md`
- `0025-embedded-in-memory-h2.md`
- `0026-double-booking-per-room-lock.md`
- `0027-core-scope-five-stories.md`

Check the markdown link format used in existing ADRs: `_Clarifies [ADR-0001](0001-identity-and-role-based-access.md): ..._`. For supersede header: `_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._`

Note: the ADRs have weird encoding (em-dashes rendered as replacement chars — files seem to be Windows-1252/UTF-8 mix). When I edit ADRs, I'll insert plain ASCII text after the title. Let me check actual bytes/encoding of an ADR header to insert line properly. Reading with `read` tool showed characters like "�?"" meaning the file is likely UTF-8 with em-dash? The read tool displayed `�?"` from a UTF-8-decoded file... The actual files might be cp1252. Let me check bytes of a file header to avoid messing encoding. Use PowerShell to read first lines. Actually earlier `Get-Content` output showed "Ǹ" for "é" etc. — indicating files are UTF-8 read by PowerShell as something else, or cp1252. The `read` tool showed proper text mostly except em-dashes as `�?"` and some French in ADR-0018 garbled. The `edit` tool handles matching and preserves? The `edit` tool says it matches text; with non-ASCII it could be tricky. I'll anchor edits on ASCII-only lines: e.g., the H1 line `# Identity and role-based access control` (check exact text), and insert after it.

Let me check exact first lines of the 12 superseded + 4 clarified files (ASCII anchor). Use PowerShell with explicit encoding to inspect; or use `read` tool which worked. From the earlier dump:

- 0001: `# Identity and role-based access control`
- 0002: `# PostgreSQL in Docker, configured from the environment`
- 0003: `# Integration tests run against PostgreSQL via Testcontainers`
- 0004: `# Bookings are free intervals on a 30-minute grid`
- 0007: `# Bookings are visible as occupancy, not as their booker`
- 0008: `# Only the booker may cancel, any time before the end`
- 0009: `# The room catalogue is fixed data, not a feature`
- 0010: `# Overlapping bookings are refused; touching ones are allowed`
- 0013: `# A user cannot be in two rooms at once`
- 0014: `# User administration is a list, a search, and a role change`
- 0015: `# What this version deliberately does not do`
- 0016: `# Campus email domains are matched exactly`
- 0019: `# Registering again replaces the Activation link of an inactive account`
- 0020: `# Bootstrap administrator: environment or refuse startup`
- 0021: `# Forgotten passwords are out of scope for this version`
- 0023: `# Pinned PostgreSQL version is 17, read from Compose`

I can use `edit` with oldString = the H1 line, newString = H1 + "\n\n" + line. Since H1 lines are ASCII, safe.

Wait: on 0016, 0019, 0020, 0021, they already have a `_Clarifies ..._` line right after the title (e.g., 0016 line 3: `_Clarifies [ADR-0001](...): ..._`). So inserting the Superseded line right after the H1 puts it before the Clarifies line. Good.

Now — should I write the 4 ADRs now, or just show the carry-forward list and tickets? The user said "Yes to Q7: four new ADRs ... with these conditions." I believe writing them is right. The grilling reach: every decision settled. Remaining: ticket texts approval and then issue creation; spec rewrite. Let me now:

1. Write the 4 ADR files (0024–0027) with carry-forward.
2. Add Superseded-by lines to 12 ADRs and Clarified-by lines to 4 ADRs.
3. Verify via grep.
4. Show the carry-forward list in reply (as requested "list what each new ADR takes over") — concise.
5. Show full ticket texts T1–T7 in reply, formatted as they'll be posted (titles + bodies). That's long but requested. Need to include: Parent (#1), What to build, Acceptance criteria, Blockers, label (ready-for-agent), and T8 dropped. Each ticket at least one MockMvc test; business rules plain JUnit. Let me draft carefully.

Also ticket condition details already agreed:
- T1: existing test assertions stay exactly as they are; catalogue tests moved to `@SpringBootTest` + `@AutoConfigureMockMvc` (mechanism stated); T1 includes: H2 2.5.252 from BOM (managed by parent, no version typed), in-memory `jdbc:h2:mem`; remove postgres driver + Testcontainers; delete compose.yaml; remove DB_* from .env.example; delete PostgresImage; schema.sql/data.sql rewritten for H2 (plain INSERTs); `spring.sql.init` runs schema + data at boot; tests isolated fresh in-memory DB (state how: unique db per test class/context, e.g. `jdbc:h2:mem:test-${random}` or `@DynamicPropertySource` fixed per class?); CI drop docker info (still runs `./mvnw verify`); remove "Known gap" section from docs/instructor-constraints.md; app starts with no Docker and no env file; port 8083 unchanged.
  Also T1 says which mechanism the catalogue tests use: currently `@SpringBootTest(webEnvironment=RANDOM_PORT)` + java.net.http HTTP client. T1 moves to `@SpringBootTest` + `@AutoConfigureMockMvc` using MockMvc (assertions identical: same status 200, same contains checks, same count of "staff only" marks = 3). BookingApplicationTests contextLoads just uses H2 now.
  Wait: T1's tests isolation: `RoomCatalogueHttpTest` and `BookingApplicationTests` share context? Different annotations → different contexts. With `@AutoConfigureMockMvc` maybe context differs. If both use `jdbc:h2:mem:booking` same name, two contexts in same JVM would connect to the same DB; schema.sql/data.sql with `spring.sql.init.mode=always` run per context — data.sql plain INSERTs would fail on unique ROOM name conflict when second context runs! Important. So T1 must make each test context use its own in-memory DB name or `DB_CLOSE_DELAY`... Simplest: in `src/test/resources/application.properties` (or properties) set `spring.datasource.url=jdbc:h2:mem:${random.uuid};DB_CLOSE_DELAY=-1`? Property placeholder in datasource url: `jdbc:h2:mem:test-${random.uuid}` — Spring Boot supports `${random.uuid}` in properties (RandomValuePropertySource). But evaluated once per Environment, each Spring context has own Environment → own uuid. That gives per-context fresh DB. Good: T1 can set test datasource URL in `src/test/resources/application.properties` (or per-class `@DynamicPropertySource`). I'll state in T1: "every test context opens its own fresh in-memory H2 database (unique `jdbc:h2:mem:` name per context, e.g. `src/test/resources/application.properties` using `${random.uuid}`), so the plain seed `INSERT`s never collide and no test sees another's rows." That's a real acceptance detail. Hmm, `${random.uuid}` in `spring.datasource.url` works? `random.uuid` is provided by RandomValuePropertySource in Spring Boot. Yes.

  Also note default `spring.datasource.url=jdbc:h2:mem:booking` in main application.properties. H2 console? No.
  `ddl-auto=validate` vs schema.sql: current app uses `spring.sql.init` with schema.sql and `ddl-auto=validate`. Keep. `open-in-view=false` keep.
  H2 `TEXT` columns in entity `columnDefinition="text"` — T1 will fix (e.g., use `VARCHAR` or drop columnDefinition / `CLOB`). Acceptance can say "schema.sql/entities rewritten so Hibernate validation passes on H2 2.5.252 (no PostgreSQL-only types or SQL)". Good.
  Also: instructor's constraints say remove "Known gap" section when migration merged. Include AC.
  Also: `.env.example` — now only...? It had DB_* vars only. After T1, `.env.example` loses DB vars; nothing remains → delete the file? Hmm. T2 seeds don't need env. I'd say remove DB_* entries; the file may be deleted if empty. Let me state: "`.env.example` contains no datasource settings (delete the file if nothing remains)". And `spring.config.import=optional:file:.env[.properties]` in application.properties — keep? It's harmless; maybe keep. Eh — ticket can say app starts without `.env`. I'll leave the import line alone? The instructor says DB credentials not needed. I'll mention "no `.env` file is needed to start the app or run the tests". Good.

- T2: User switcher & seeded Users.
  - `User` entity: id, name (unique), role (STUDENT/STAFF). Seed 3 Students + 1 Staff. Names? Pick e.g. Students: "Aïcha Benali", "Omar El Idrissi", "Salma Tazi"; Staff: "Karim Alaoui"? Hmm, the repo has garbled encoding issues; avoid accents to be safe? The seed already has French accents (broken encoding). Maybe use plain ASCII names to avoid encoding issues: "Student One"? Better realistic names without accents: "Yassine Amrani" (Student), "Salma Tazi" (Student), "Omar Bennis" (Student), "Nadia Idrissi" (Staff). Keep deterministic order (seed order by id).
  - Seed order: first Student is the default current User.
  - Switcher: visible on every page header: shows current User name + Role, dropdown of all Users, form POST `/switch-user` with chosen user id; session attribute; after switch redirect back to referring page (or home). If no session user, default = first Student in seed order (does not need to be written to session, resolved each request? "the first Student in the seed order"). If posted user id unknown → 404/400 refusal? Keep simple: refuse unknown user (400/not found) and leave current unchanged. Maybe don't overload; AC: choosing a seeded User switches subsequent pages.
  - No Spring Security dependency; no password/email columns; no activation/sign-in paths.
  - MockMvc test: unauthenticated request shows first Student as Current User; switching to Staff changes header/Current User on next request; switching back.
  - Blocked by T1. label ready-for-agent.
  - "Every authorisation decision is a Role check" — in code: check currentUser.role() == STAFF etc. No Spring Security.

- T3: Day view: rooms and free slots.
  - Requires Current User (always exists via default).
  - Date param default = today in Africa/Casablanca; range today..today+horizon (config `booking.horizon-days=30` maybe config names settled in T4? horizon is config; T3 derives picker end from same config). Hmm config naming: define in ADR/spec: properties e.g. `booking.horizon-days`, `booking.min-duration-minutes`, `booking.max-duration-minutes`, `booking.timezone` (campus timezone). T3 needs horizon + timezone. Let T3 introduce `booking.timezone` and `booking.horizon-days` config? Or T4? T3's range is derived from horizon config, so T3 introduces those properties (timezone Africa/Casablanca, horizon 30 days). Good.
  - Out-of-range date refused by server (e.g., 400 or redirect? "refused by the server as well as absent from the picker" — return 400 Bad Request with message? Or 302 to today? Decide: refuse with 400 and a message "date outside the booking window" — hmm need test. Let's say: a date outside the range is refused with a 400 response naming the range; not silently clamped. Fine.
  - Each Room: name, building, capacity, equipment printed as stored, and if restricted marked "staff only"; all rooms including restricted visible to everyone.
  - Occupied bands: derived from all un-cancelled Bookings for that date (in campus timezone), shown as intervals; Available = the rest of the day? "Occupied and Available intervals". Day bounds: grid 00:00–24:00? Or show occupied bands and state the rest is available. T3 AC: "Each Room shows its Occupied bands for the day (start–end in campus time), derived from un-cancelled Bookings; no name, role or identity of another User appears anywhere in the response." At T3 there are no Bookings yet (none can be created until T4) — test inserts a Booking row directly via repository (no validation) to prove Occupied rendering and no identity leak. That's how #7 acceptance was testable. Should we specify seed of a booking? A test can save a Booking directly — but Booking entity doesn't exist until T4! Hmm. T3 before T4 → no Booking entity. To show Occupied bands, T3 would need the Booking entity/table. Options: (a) move Booking entity introduction to T3 (schema only, read side), (b) T3 renders all Available with no bands yet and T4's acceptance adds Occupied rendering check. Original spec #7 had "Booking that started before today and is still running stays Occupied". In the old cut, #7 before #8 too — with no Booking entity at all, how did #7 test occupied bands? Perhaps by having the booking table existing from #2? No, #2 was catalogue only. The old issues may be a bit idealized. Hmm. For our ticket cut, cleaner: T3 introduces the Booking entity + table (persistence) plus read model; T4 introduces creation. Or T3 relies on T4? Can't (blocked-by order). Let's have T3 own the `booking` table/entity (read side) and insert a row directly in the test to prove Occupied bands; T4 then adds the service/controller to create them. That's a coherent vertical slice: the day view shows occupied slots; data comes from the booking table. Acceptable. AC in T3: "the `booking` row/entity exists so the day view can read it; no creation UI yet (T4)". And the "restricted marked staff only" is display too.
  Also T3: "No other User's name/Role/contact appears anywhere in the response" — read model holds only occupancy intervals (projection), not User. Good AC.
  - "A Booking that started before today and is still running stays Occupied on today's view until its end" — with today's date only... day view is a single date; a booking belongs to a date? ADR-0004: booking carries one date; a booking doesn't cross midnight. "started before today and still running" would be a booking from yesterday crossing midnight — which isn't expressible (no cross-midnight). Wait, ADR-0022 says: "A Booking that started before today and is still running is a different case from a past date: today is in the range, and that Booking stays Occupied on today's view until its end (ADR-0006)". Hmm, but ADR-0004 says bookings do not cross midnight (a booking carries one date). So a booking can't start yesterday and still be running today. Contradiction in the existing docs? ADR-0022's scenario is actually impossible under ADR-0004 (one date, no crossing midnight). Unless "started before today" means earlier today... "started before today" is impossible. So in T3 I should drop that impossible AC. Also ADR-0022 is surviving and contains this contradictory sentence. Hmm. Not asked; leave ADR-0022 untouched (it wasn't in the clarified list; we could note it). Actually let me re-read ADR-0022: "A **Booking** that started before today and is still running is a different case from a past date: today is in the range, and that Booking stays Occupied on today's view until its end". Since booking can't cross midnight (ADR-0004: "Booking a room for a plan that crosses midnight is not expressible, because a booking carries one date"), such a booking is unrepresentable. It's a contradiction in the old docs. I should flag it to the user in the reply — maybe as a small note (not a question) or include in ticket T3 by only handling same-day bookings. I'll note it: "ADR-0022 contains one sentence about a Booking that started before today and is still running; ADR-0004 makes that unrepresentable, so T3 does not test it." Should I ask whether to supersede/clarify ADR-0022? Maybe just flag; keep the spec consistent: day view shows Occupied bands for the chosen date from un-cancelled Bookings on that date; a booking in progress today (started earlier today, ends later today) stays Occupied until its end (this is the sensible reading and testable in T3: insert booking today 09:00–11:00, "now" fixed at 10:00, still Occupied). Good, I'll phrase it as "a Booking that is currently in progress stays Occupied until its end".

  Timezone: times entered/displayed in Africa/Casablanca; stored absolute instants (TIMESTAMP WITH TIME ZONE in H2). T3 read model converts.

- T4: Book a slot from the day view.
  - Form on day view: room, date, start, end (times on 30-min grid). POST /bookings. Success: confirmation page/redirect showing what is held (room, date, start–end in campus time) and the slot shows Occupied to others.
  - Rules: date in range today..horizon; start strictly in future (campus clock); ends on same date (crossing midnight refused/not expressible); both on 30-min boundary; duration 30 min..4 h config (shared by all rooms); config properties: `booking.timezone`, `booking.horizon-days`, `booking.min-duration-minutes`, `booking.max-duration-minutes`.
  - Duration derived, never an input.
  - Plain JUnit tests for rules (boundaries: 30 min accepted, 4 h accepted, 4h30 refused, off-grid refused, start now/past refused, 30 days accepted, 31 refused, crossing midnight refused) + MockMvc tests (form success, field validation refusals distinct; confirmation; other page shows Occupied).
  - Refusal keeps date/times in form? That's T5 for collisions; validation refusals also keep inputs presumably. Fine AC.
  - Not in T4: double booking refusal (T5) and restricted rule (T6). Note: without restriction check in T4, a Student could book restricted room until T6 — fine incremental.
  - Clock: inject `Clock` bean/zone to test determinism ("now" fixed in tests). AC: tests control the clock, no sleeping.
  - Fallback split note? The user said fine on T4 one session. Include note in ticket? Probably not needed in ticket text. Could add "If this overruns one session, split by coverage — same-day grid booking vs policy limits — never rules-only/page-only" as an implementation note. The user might appreciate; but conditions said "T4 must fit one agent session" and we judged fits. I'd add a short "Note" line in the ticket: split rule if needed. The user said "Fine on T4: one session, with your fallback split by coverage..." Could include in ticket as a note. I'll include it.

- T5: Double booking refused, under the Room row lock.
  Order per condition: plain JUnit overlap predicate (touching allowed, cancelled ignored) → MockMvc refusal naming occupying interval with form inputs intact and that room's occupied bands beside it → deterministic concurrency test red on check-only, green with lock; verify lock on H2 2.5.252; if unreliable tell user, don't keep flaky test.
  Also: adds `cancelled` marker column to booking (since the constraint/query excludes cancelled rows; nothing writes it until T7) — from old #10 acceptance: "introduces the cancellation marker column, because the constraint has to exclude cancelled rows; nothing writes that marker until the cancellation ticket." In the JUnit predicate "cancelled bookings ignored" can be tested by predicate receiving/flag. And MockMvc: can it test ignored cancelled? No UI to cancel yet; could persist cancelled row directly in test. Old #10 had: "The constraint excludes Cancelled rows; proven ... by persisting a Cancelled row directly ... because no screen can cancel before the cancellation ticket." We can put such AC in T5: Test inserts a cancelled booking row directly and shows a new overlapping booking is accepted (service-level). Good.
  - No adjusting interval, no nearest-free suggestion, no gap suggestions; refusal is a new request by user (carry from old #10). 
  - Error messages distinct from field validation and restricted-room refusal.
  - Concurrency test mechanics: two threads, latch, each submits overlapping booking on same room; exactly one persisted; other refused with "room taken" message; assert on results. Red with a check-only (no lock) version: with H2 default Read Committed, two concurrent transactions each check then insert without lock → both can commit? Need to make sure the red test actually fails deterministically without the lock. Hmm. "deterministic concurrency test that is red with a check-only version and green with the lock". Designing a deterministic race: use a barrier inside? Can't hook the service. Options: test calls the service concurrently with a CountDownLatch: both start validation/query then insert. Without lock, two transactions under READ_COMMITTED both read no overlap, both insert, both commit — but "both commit" may not be deterministic if threads serialize naturally. To make deterministic, test can use two threads synchronized by a latch around the *check*?? Requires test hook in production code (e.g., a `BookingGate`/hook) — messy. Alternative: test at the repository/service level... The condition says the test must be red with a check-only version and green with the lock; if it cannot be made reliable, tell me instead of keeping flaky. So in the ticket, the AC can be written as: "deterministic concurrency test (not a sleep-and-hope race): two threads synchronized so both transactions are inside the overlap check before either inserts; asserts exactly one booking is stored and the other is refused; red against a check-only implementation and green with the Room row lock; verified against H2 2.5.252. If a deterministic test cannot be achieved, stop and report rather than commit a flaky test." Good. The mechanism to force both threads to the same point (e.g., a `CyclicBarrier` injected via test seam, or holding the check open) is the implementer's choice, but it needs a deterministic design. Since test hooks in production code are a design smell; maybe there's a cleaner deterministic way: hold an external transaction that acquires the room row lock? Hmm: e.g., test starts transaction A (via TransactionTemplate) that executes `SELECT ... FOR UPDATE` on room row and keeps it open; then thread B attempts booking → blocks; then test commits A inserting overlapping booking; B resumes, sees committed row and refuses. That tests the lock deterministically. But "red with a check-only version": check-only version doesn't take the lock, so B would not block and would insert → then... A commits insert overlapping → both succeed → test fails (red) = good. This is deterministic and needs no production test hook! Wait detail: A first locks room, then inserts booking and commits; B started before A commits, did its overlap query (sees nothing because A uncommitted) and inserts → in check-only implementation B inserts + commits → two bookings → red. With lock implementation: B blocks on the lock until A commits → then queries overlaps → sees A's booking → refuses → green. Deterministic via latch/TxTemplate in test. This is a solid design which requires the test to drive transactions directly (TransactionTemplate) and call the booking service. But the booking service is @Transactional itself; B in another thread calls service; A holds lock in its own transaction. The test can obtain EntityManager/TransactionTemplate from context to run "lock room row" in a background thread, then launch B, ensure B is blocked (small wait? or better: B signals after starting... determinism: we can assert B hasn't completed within X ms? that's timing; or B completes only after A commits; use future.get with timeout as the blocking proof). It's workable and mostly deterministic. Good enough; the ticket AC describes "red on a check-only implementation and green with the lock, verified on H2 2.5.252; if it cannot be made reliable, report instead of keeping a flaky test." Don't overspecify mechanism in ticket; keep AC outcome-based. Good.

- T6: Restricted room rule.
  - Student attempts restricted → refused naming restriction, distinguishable from field and double-booking refusals; date/times stay in form.
  - Staff can book restricted.
  - Restricted room stays visible in day view marked staff only.
  - Capacity & Equipment never consulted.
  - No Role exception beyond: only Staff may create in restricted.
  - (Reclassification rule dropped.)
  - MockMvc tests for Student refused / Staff accepted; plain JUnit for the rule? Small; "business rules plain JUnit" — the role check could be a JUnit unit test too. AC include at least one MockMvc end-to-end.
  - Blocked by T2, T4. Note: T4 does not yet have role check; T6 adds.

- T7: My bookings and cancelling my own.
  - One screen, own Bookings, split upcoming and past (ADR-0008). Cancel only in upcoming.
  - Cancel any moment before scheduled end, including after start.
  - Writes marker on existing row (cancelled flag), row not deleted, keeps original interval.
  - Cancelled stops occupying: released interval shows Available in day view and can be booked by someone else (needs T5's cancelled filter).
  - Cannot cancel again; ended final.
  - Past group marks Cancelled differently from ended normally; past not hidden.
  - No other User/Staff can cancel/edit/reassign another's Booking; cancel endpoint refuses anyone else's (both by not offering and enforced by check).
  - Full details only of own bookings.
  - Blocked by T5. Label ready-for-agent.
  - Note: "My bookings" requires current user identity (T2).
  - Also T7 relies on T5 adding `cancelled` marker column; T7 writes it.

Also each ticket body should include: Parent: #1 (sub-issue), Blocked by (native dependencies), Label, "What to build", "Acceptance criteria" checkbox list. Maybe "Out of scope" per ticket not needed.

Where do tickets say "Blockers"? The old ticket format just "Parent" and "What to build"; blockers were native dependencies per repo conventions. The instructor says "every ticket is a vertical slice with acceptance criteria, blockers and AFK or human in the loop". So tickets should explicitly list blockers too (native + mention in body). I'll include a line "Blocked by: #16 (T1)" etc. But numbers not yet created — when creating issues sequentially we'll know numbers. For showing text now, I can use T1..T7 placeholders and map to numbers on creation (e.g., T1=#16, T2=#17, ... assuming sequential creation and no other issues created). Since we create them in order, they'll be #16..#22. I can state that in the reply: T1=#16 ... T7=#22; and in bodies reference "Blocked by: #16" once created. But issue #16 doesn't exist yet when creating #17; we create T1 first then T2 etc. so references available. Or we create all then set dependencies via `gh issue edit --add-blocked-by`. I'll write ticket text with "Blocked by: T1 (#16)" style? On GitHub should be "#16". I'll present ticket texts with the planned numbers (#16–#22), noting numbers assigned on creation.

Wait, also: must new issues be sub-issues of #1? Condition 4 of Q5: "Create the new issues as sub-issues of #1." Use `gh issue edit 1 --add-sub-issue` or `gh issue create` then add. We'll handle at creation time.

Also labels: T1–T7 `ready-for-agent`. Old issues: closing with pointer comment. Also remove labels? closing enough.

Let me also think: does #1 spec body get updated? After ticket approval, yes (rewrite product-spec.md and update #1 body to match). The user hasn't explicitly said spec text approval needed; they said "update decisions/spec/tickets". I'll mention the spec rewrite follows the same approval flow as ticket texts? Better to ask/hold: I'll say product-spec.md rewrite will mirror the settled decisions and I'll show it/diff too. Hmm — user said "Show me the full ticket texts before any gh command." Nothing forbids writing local spec file. But safe: after ticket approval, do spec + ADR edits. Actually I can write product-spec now? Large effort; and user wants tickets shown next. Let me focus: write ADRs 0024–0027 + headers now, then show carry-forward list + ticket texts.

Wait — writing ADRs now is a big text output across 4 files. Let's compose them carefully following existing style: H1 title, supersedes/clarifies italic line, decision paragraphs, ## Considered Options, ## Consequences, maybe "### What it takes over from..." I'll add a "Carried forward from superseded ADRs" section in each to satisfy condition 1.

Let me draft each ADR.

---

### 0024-user-switcher-replaces-accounts.md

Title: `# User switcher replaces accounts, sign-in and activation`

Header: `_Supersedes [ADR-0001](0001-identity-and-role-based-access.md), [ADR-0014](0014-user-administration.md), [ADR-0016](0016-campus-email-domains.md), [ADR-0019](0019-self-registration-replaces-expired-activation-link.md) and [ADR-0020](0020-bootstrap-administrator-from-environment.md)._`

Body:

The app knows who is booking through a **User switcher**: a control on every page listing the seeded **Users**, whose choice is stored in the HTTP session and names the **Current User**. A **User** has only a name and exactly one **Role** — **Student** or **Staff**; there is no email address, no password, no account, no activation, no sign-in, no self-registration and no Administrator. Picking a User is a client choice, not a credential: nothing proves the person at the keyboard is the User named, and the app treats the choice as the whole of identity. That limitation is accepted for this instructor-approved demo: it is not a security mechanism, and no authorisation decision may pretend it is one.

The roster is seed data, like the Room catalogue: three Students and one Staff in a fixed seed order. Until somebody picks a User, the Current User is the first Student in the seed order. There is no screen to create, edit, delete or re-role a User, and no path that mints a privileged identity.

Roles: every User holds exactly one Role, either Student or Staff. A Student may book any Room that is not a Restricted room; a Staff member may book any Room, including a Restricted room. The restricted-room rule is enforced by a Role check on the Current User: a Student attempting a Restricted room is refused with a message naming the restriction (distinguishable from field validation and from the double-booking refusal), Staff members book it without ceremony, and the Room stays visible in the day view, marked staff only. Capacity and Equipment never decide who may book. The restriction governs who may create a Booking, not who may keep one, and ownership of a Booking is fixed at creation.

The User is supplied to the booking feature by the identity module; no Spring Security dependency is needed. ...

## Considered Options
- Real accounts (keep sign-in/passwords, remove only registration) — rejected instructor constraint...
- Free-text booker name per booking — rejected: no stable identity to hold cancellation or restrict room...
- Keep Spring Security with a pre-auth switcher — rejected: unnecessary layer over a client choice...
- Administrator role retained — rejected: user administration is out of scope...

## Consequences
- Every authorisation decision in the app is a Role check on the Current User (Student vs Staff), never a check against ... 
- Because the Current User is a client choice, any person can act as any User; accepted limitation for the demo...
- No password, hash, session login, activation link, mail domain or bootstrap credential exists anywhere; mail is not part of the stack...
- ... Seeded roster is short, 4 Users, fixed order; default first Student...
- The restriction is a creation-time rule on the Current User's Role; a demoted... wait role change doesn't exist.  skip.
- Users cannot be created/edited/deleted in the app.

### What it takes over from superseded ADRs
List per superseded:
- 0001: every User has exactly one Role; role-based booking permissions (Student vs Staff); restricted-room rule (refusal names restriction; Staff may book; Room stays visible marked staff only from 0012); knowledge of who is booking; ownership fixed at creation; Role check nature of authorisation.
- 0014: roster is fixed data with no admin screen; Users are never deleted; role changes/promotions keep booking history (moot—no role changes); no password viewing/reset (no passwords).
- 0016, 0019, 0020: nothing carried forward — no email, no registration, no bootstrap admin.

Maybe keep this list as its own section "What carries over" — good.

### 0025-embedded-in-memory-h2.md

Title: `# Embedded in-memory H2 for the app and the tests`

Header supersedes 0002, 0003, 0023.

Body:
Persistent state lives in an embedded H2 database opened in memory (`jdbc:h2:mem`), configured in `application.properties`, for the running app and for the tests alike. The H2 version is the one Spring Boot's dependency management pins (currently 2.5.252); it is not typed into the project, so the application and the tests always share the same version. No database server, no Docker, no Testcontainers, no datasource credentials, and no environment file are needed to start the app or run `./mvnw verify`.

The schema (`schema.sql`) and the seed (`data.sql`) are plain SQL in the source tree, run against the empty in-memory database at every start: `schema.sql` creates tables, `data.sql` inserts the Room catalogue (and, from the User-switcher ticket, the User roster) with plain `INSERT` statements. Nothing survives a restart, and nothing needs to: the database starts empty and is rebuilt by the same scripts each boot, so the schema and seed always match the code that ships with them, and the demo always starts from a clean timetable. Because no row survives a boot, there is no re-seed/upsert rule and no rule protecting existing Bookings from a change in the seed: a Room removed from the seed or reclassified as Restricted simply takes effect on the next start.

Tests use the same engine, each test context against its own fresh in-memory database, so no test depends on another's leftovers. Seam tests run without Docker. The Seam that previously proved the rule at the database constraint level (direct inserts bypassing validation) is replaced by the concurrency test in ADR-0026.

Accepted limitation: ... Bookings do not survive an application restart; a restart loses every Booking. The app is a single-process demo, so H2 file mode (which locks to one process) and persistence are not used.

## Considered Options
- In-memory H2 (chosen) vs file-based H2 — rejected: schema grows ticket by ticket and a persistent file would go stale on each pull; demo must start clean; file mode locks to one process.
- Keeping PostgreSQL/Compose/Testcontainers — rejected by instructor constraint (instructor requires embedded H2).
- H2 only for tests, PostgreSQL for app — rejected: two engines and Docker dependency remain (and instructor requires embedded H2 stack).
- Environment-supplied datasource config — rejected/moot: no credentials for embedded H2.

## Consequences
- `./mvnw verify` no longer needs a Docker daemon; CI runs it without Docker; `compose.yaml`, the PostgreSQL driver, Testcontainers and the `DB_*` variables are gone.
- Data is lost on every restart — accepted...
- The schema and seed are re-run at each startup; plain `INSERT`s are enough because the database is empty; no upsert...
- Two processes cannot share state... deployment out of scope.
- Tests: per-context fresh in-memory DB; ...
- ADR-0009's consequences about deleting a Room row / reclassifying vs existing Bookings no longer apply; ADR-0004's consequence about PostgreSQL enforcing the overlap rule no longer applies (clarified by headers).

### What it takes over
- From ADR-0002: Spring Data JPA remains the persistence approach (entities, repositories, services keep their shape); schema and seed live in the source tree; no credential in the source tree (now none at all).
- From ADR-0003: tests run against the same database engine as the app; each run's data is isolated so no test depends on another's leftovers; `./mvnw verify` gates every commit.
- From ADR-0023: one pinned database version, declared in one place (the Spring Boot BOM) so app and tests cannot drift.
- From ADR-0011? not superseded. no.

Hmm, ADR-0002 also mentions "The bootstrap administrator rule is untouched" — moot.

### 0026-double-booking-per-room-lock.md

Title: `# Double booking is refused inside a per-Room serialized transaction`

Header: `_Supersedes [ADR-0010](0010-overlapping-bookings-refused.md)._`

Body:
A **Double booking** is still two **Bookings** on the same **Room** whose intervals overlap — each starts before the other ends — and the later request is refused; a Booking that starts exactly as another ends is allowed, with no buffer. The rule has no exception for any Role, and a **Cancelled booking** no longer occupies its Room and does not block a new Booking.

Because embedded H2 has no exclusion constraint and no range type, and a `CHECK` constraint cannot read other rows, the rule is enforced once, inside the application, and not twice. This ADR replaces ADR-0010's "enforced twice, the database is the last word" with: enforced once, inside a per-Room serialized transaction. Concretely, creating a Booking runs in one transaction that first takes a write lock on the Room's row (`SELECT … FOR UPDATE` via Spring Data JPA `@Lock(PESSIMISTIC_WRITE)`), then queries the Room's un-cancelled Bookings for an overlapping interval (`start < requestedEnd AND end > requestedStart`), then inserts. Two requests racing for the same Room serialize on that row: the second waits, then reads the first's committed Booking and is refused. With only one overlap rule (Personal overlap is dropped, ADR-0027) there is exactly one lock to take and no lock-ordering deadlock.

A refusal names the interval that occupies the Room, leaves the requested date and times intact in the form, shows that Room's Occupied bands beside it, and is distinct from field validation and the restricted-room refusal. The app never adjusts the requested interval, never books the nearest free interval and never suggests gaps; every retry is a new, explicit request. The `cancelled` marker on the Booking row is introduced by this ticket so the overlap query can exclude Cancelled bookings, though nothing writes it until cancellation exists.

The rule is proven by a deterministic concurrency test: it must be red against a check-only implementation and green with the Room row lock, verified on the H2 version the project uses (2.5.252); if the test cannot be made reliable, it is reported rather than kept flaky.

## Considered Options
- Application check without a lock. Rejected: two racing requests both pass the query and both insert.
- Slot-expansion table with UNIQUE(room_id, slot_start). Considered: real DB constraint, but adds a second table/entity, expansion on write, and still only guards writes through slot rows.
- H2 BEFORE INSERT trigger. Rejected: H2-specific Java trigger class named in schema, obscure.
- SERIALIZABLE isolation + retry. Rejected: coarse, version-sensitive, retry for a bug-looking failure.
- Database exclusion constraint. Not available on H2 (why this ADR exists).

## Consequences
- Enforcement moved from "app + database" to "database-locked application transaction"; a raw `INSERT` into `booking` bypassing the service can still create a double booking — the guarantee is only as good as every creation path going through the locked service.
- All Bookings for one Room serialize on the Room row; throughput is bounded by transaction duration; no cross-Room contention.
- Cancellation must write the marker rather than delete the row, and the overlap query must filter cancelled rows, or a released slot would stay blocked or a cancelled row would block a new booking.
- The old database-seam test (insert two overlapping rows directly, second rejected) no longer exists; the lock is proven by the deterministic concurrency test.

### What it takes over
- From ADR-0010: overlap definition (half-open, each starts before the other ends); touching intervals allowed; no buffer; no role exceptions; cancelled booking does not block; refusal names the occupying interval and is a distinct message; form retains inputs; no silent adjustment.

### 0027-core-scope-five-stories.md

Title: `# Core scope is five user stories; Personal overlap is dropped`

Header: `_Supersedes [ADR-0013](0013-user-cannot-overlap-bookings.md), [ADR-0015](0015-out-of-scope.md) and [ADR-0021](0021-forgotten-password-out-of-scope.md)._`

Body:
The product scope is five core user stories: (S1) view rooms and free slots; (S2) book a slot; (S3) refuse a double booking; (S4) cancel my own booking; (S5) the restricted-room rule (Student refused, Staff may book). Rules already decided hang inside them: the 30-minute grid, Duration limit, Booking horizon, Campus timezone, Occupancy-only visibility, and a User's own Bookings screen split into upcoming and past (ADR-0008). About 4 to 6 core user stories per instructor constraints.

Personal overlap (ADR-0013) is dropped: a User may hold overlapping Bookings in different Rooms. There is one overlap rule (Double booking), no second refusal message, and only one lock in ADR-0026.

Everything below is deliberately out of scope... list:

- Real accounts, sign-in, passwords, self-registration, activation links, email, campus email domains, role administration and the Administrator role — replaced by the User switcher (ADR-0024). No credential recovery of any kind.
- Personal overlap — a User may hold overlapping Bookings in different Rooms.
- Email notifications of any kind (booking confirmations, refusals, reminders) — no mail in the stack at all.
- Recurring or series Bookings (ADR-0004, ADR-0006).
- Searching or filtering Rooms by Capacity, building or Equipment (ADR-0009, ADR-0012).
- Managing the Room catalogue in the app — no create/edit/delete screen (ADR-0009).
- Editing the User roster or Roles in the app — roster is seed data (ADR-0024).
- Per-user timezones (ADR-0011).
- Buffers between Bookings (ADR-0026).
- Cancelling, editing or reassigning another User's Booking, by any Role including Staff (ADR-0008).
- Anonymous browsing — the day view always has a Current User (default first Student) (ADR-0024).
- Bookings that cross midnight (ADR-0004).
- Suggesting free gaps or automatically adjusting a requested interval (ADR-0012).
- Analytics, exports or reporting on room usage.
- Persistence across restarts — the in-memory database is empty at every start (ADR-0025).

Consequences:
- Adding any of these back reopens this ADR (or the named one).
- Core scope stays within 6-12 tickets (7 target tickets T1-T7).
- There is one overlap rule ... etc.

### What it takes over
- From 0013: the decision that a User may hold several non-overlapping Bookings on a day, in different Rooms, and that there is no role exception (these are ordinary behaviour, not a second rule); nothing of its overlap refusal remains; a User may now also hold overlapping Bookings in different Rooms.
- From 0015: the out-of-scope list items that still apply: recurring bookings, room filtering, room catalogue management, per-user timezones, buffers, cancelling/editing another's Booking, bookings crossing midnight, gap suggestions, analytics/exports/reporting; plus anonymous browsing restated as the always-present Current User. Superseded items: email notifications (now no mail), delete users/password reset (no passwords/accounts), minting administrators (no Administrator), no-show moderation (no power).
- From 0021: no credential recovery path of any kind; there are no credentials to recover.

Also drop "polished design"? The handout out-of-scope includes polished design & mobile & deployment & payments. Did the old ADR-0015 not include those? Old 0015 doesn't include polished design/deployment/mobile/payments. Since 0027 is the out-of-scope ADR, should include those? The old spec/ADR may rely on instructor-constraints overriding. Hmm, "Out of scope" in product spec lists things considered; adding "deployment/hosting, payments, mobile, polished design" would be consistent with instructor constraints but the user said "nothing refers to a visual or accessibility pass" — mentioning polished design as out of scope is not referring to a visual pass, but cautious: the user said handout puts polished design out of scope and dropped T8. Mentioning "polished design" as out of scope might be okay but to be safe? "never refers to a visual or accessibility pass" — polished design ≠ visual/accessibility pass. Hmm, they said "nothing refers to a visual or accessibility pass." I'll avoid any mention of visual/accessibility pass; mentioning "deployment and hosting, payments, mobile" is from instructor constraints out of scope. I'll include a line: "Deployment and hosting, payments, and mobile apps — instructor constraints (out of scope)." Maybe skip "polished design" to avoid the word visual. I'd include it as the handout lists it; but risk of annoying. The handout says "Deployment and hosting, payments, mobile apps, polished design." I'll include "polished design" — it's the handout's own wording, not a "visual or accessibility pass". Hmm, the user said "The handout puts polished design out of scope." They're aware. Fine include.

Now also, "Never delete an ADR: mark replaced ones as Superseded by ADR-NNNN" — add headers.

Wait: should ADR-0001's old header? It has no Clarifies line; add `_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._` after H1.

Also, what about ADR-0024 references to 0012? fine.

Also check the "Carried forward" info: ADR-0001 also had "role ladder so a user never needs more than one" — restated as exactly one Role. "Every authorisation decision is a role check, never a check against a particular User" — survives as a consequence (role check on Current User). Include.

Also ADR-0014 carry: "user list ... promotion keeps bookings" — not really needed; I'll state "the roster is fixed seed data and User rows are never deleted; no screen administers Users".

Let me now also draft the tickets fully. They'll be posted as issue bodies. Tone matching existing issues: `## Parent`? Since they're sub-issues of #1, old tickets include `## Parent\n\nProduct specification: campus room booking (#1)`. We'll still be sub-issues. I'll include `## What to build` and `## Acceptance criteria` with `- [ ]` and `## Blocked by` maybe. Let me include a "Blocked by" line in body (in addition to native dependencies) like "Blocked by: #16". And label stated separately.

Full ticket texts:

---

**T1 = #16 — Migrate to embedded in-memory H2 and keep the Room catalogue page green**

Label: `ready-for-agent`; blocked by: nothing; sub-issue of #1.

What to build:
Replace PostgreSQL 17, Docker Compose and Testcontainers with an embedded in-memory H2 database (H2 version managed by the Spring Boot 4.2.0 BOM — currently 2.5.252 — not typed into the project), so the app and the whole test suite start and run with no database server and no Docker. The Room catalogue page keeps working unchanged: the same eight seeded Rooms with the same building, Capacity, Equipment and staff-only marking. This ticket closes the "Known gap" recorded in `docs/instructor-constraints.md`.

Acceptance criteria:
- [ ] H2 is the only database: `spring-boot-starter-data-jpa` persists to `jdbc:h2:mem:...` configured in `application.properties`; the PostgreSQL driver and both Testcontainers dependencies are removed; `compose.yaml` and `src/test/.../PostgresImage.java` are deleted (ADR-0025).
- [ ] The H2 version is the one Spring Boot 4.2.0 manages; no H2 version is declared in `pom.xml` (ADR-0025).
- [ ] `schema.sql` and `data.sql` are valid H2 2.5.252 SQL and run at every start against the empty in-memory database; the eight Rooms of ADR-0018 are inserted with plain `INSERT` statements; no PostgreSQL-only type or syntax remains, and `spring.jpa.hibernate.ddl-auto=validate` passes on H2 (ADR-0025).
- [ ] No datasource credential or environment variable is required to start the app or run the tests; the `DB_*` entries leave `.env.example` (delete the file if nothing remains) (ADR-0025).
- [ ] `./mvnw verify` passes with no Docker daemon running; the `docker info` step and the Docker requirement are removed from CI (ADR-0003 superseded by ADR-0025).
- [ ] The existing `RoomCatalogueHttpTest` assertions are unchanged — same status 200, same eight Rooms with the same name/building/Capacity/Equipment checks, same count of three staff-only markings — and the test now runs as an end-to-end MockMvc test using `@SpringBootTest` + `@AutoConfigureMockMvc` with `MockMvc` (it currently uses webEnvironment RANDOM_PORT and a `java.net.http.HttpClient`) (handout: every ticket has a MockMvc end-to-end test).
- [ ] `BookingApplicationTests.contextLoads` stays green against H2 with no Testcontainers.
- [ ] Every test context opens its own fresh in-memory database (unique `jdbc:h2:mem:...` name per context), so plain seed `INSERT`s never collide between contexts and no test sees another's rows (ADR-0025).
- [ ] The port stays 8083; `spring.jpa.open-in-view=false` and the `.env` optional import are unchanged.
- [ ] The "Known gap" section of `docs/instructor-constraints.md` is removed, as that file instructs once the migration is merged.

Wait: "the `.env` optional import are unchanged" — hmm, should I say they stay? Port 8083 stays. The `.env` import line — harmless; maybe remove? The ticket doesn't need to mention; but leaving it could be odd. I'd say leave as is. Do I need AC? maybe "the app starts without a `.env` file". Already said no credential/env required. Let me not mention .env import. Keep AC shorter.

Also "spring.jpa.hibernate.ddl-auto=validate passes on H2" — fine.

Also: should T1 change `Room` entity columnDefinition "text" to something H2-compatible. The AC "no PostgreSQL-only type or syntax remains, ddl-auto=validate passes on H2" covers.

Also H2 console? Not required.

---

**T2 = #17 — User switcher and seeded Users**

Blocked by: T1 (#16). Label ready-for-agent.

What to build:
The app knows who is using it through a simple User switcher, with no accounts and no credentials. A `User` has a name and exactly one `Role`, either `STUDENT` or `STAFF`; the seed holds three Students and one Staff in a fixed order. Every page carries the switcher in the header: it shows the Current User and their Role, and choosing another seeded User stores that choice in the HTTP session. Until someone picks, the Current User is the first Student in seed order. There is no email address, no password, no sign-in, no activation, no Administrator and no Spring Security (ADR-0024).

AC:
- [ ] `User` has an id, a unique name, and exactly one `Role` (`STUDENT` or `STAFF`); no email, password or activation column exists (ADR-0024).
- [ ] The seed inserts three Students and one Staff in a fixed seed order, in every environment and every test; the first Student in seed order is the default Current User (ADR-0024).
- [ ] Every rendered page shows the Current User's name and Role and a switcher listing every seeded User (ADR-0024).
- [ ] Choosing a User in the switcher changes the Current User for subsequent requests in the same session, and the header reflects the change (ADR-0024).
- [ ] An unknown User id in the switch request is refused and leaves the Current User unchanged.
- [ ] With no choice made in the session, requests are attributed to the first Student in seed order (ADR-0024).
- [ ] No Spring Security dependency, login form, password field or registration/activation route exists anywhere (ADR-0024).
- [ ] No screen creates, edits, deletes or changes the Role of a User (ADR-0024).
- [ ] A MockMvc end-to-end test proves the default Current User and switching to the Staff User and back (handout: MockMvc test).
- [ ] The identity boundary supplies the Current User to the rest of the app; authorisation decisions are Role checks on the Current User (ADR-0024).

---

**T3 = #18 — The day view: rooms and free slots**

Blocked by: T2 (#17). Label ready-for-agent.

What to build:
The home screen becomes the day view for the Current User: one date, every Room, and each Room's Occupied and Available intervals for that day. The date range runs from today on the Campus clock to the last date the Booking horizon reaches; the range comes from configuration. The day view is where a Room is chosen, so every Room shows its name, building, Capacity, Equipment (printed exactly as stored) and the staff-only marking for Restricted rooms. Other Users' Bookings appear only as Occupied bands — never a name, Role or any other identity. This ticket delivers the read model and the page; creating a Booking arrives in T4.

AC:
- [ ] The day view shows one date, default today in the Campus timezone (`Africa/Casablanca`); the Campus timezone and the Booking horizon (30 days) are configuration values (ADR-0011, ADR-0017, ADR-0006, ADR-0022).
- [ ] The selectable date range runs from today on the Campus clock to the last date the horizon reaches, derived from the horizon configuration; a date outside the range is refused by the server (400 naming the range), not clamped, and absent from the picker (ADR-0022).
- [ ] Every seeded Room appears — including Restricted rooms, never hidden — with its name, building, Capacity and Equipment, and each Restricted room is marked "staff only" (ADR-0012).
- [ ] Each Room shows its Occupied bands for the chosen date in Campus time; the rest of the grid is Available (ADR-0007, ADR-0012).
- [ ] Occupied bands are derived from un-cancelled Bookings; the `Booking` table/entity exists for the day view to read, with the `cancelled` marker column already present (ADR-0026) — no booking creation UI yet.
- [ ] A Booking in progress on today's view stays Occupied until its end (checked with the clock fixed in the test) (ADR-0006).
- [ ] No name, Role, user id or other identity of the User who holds a Booking appears anywhere in the response; the read model carries only occupancy intervals (ADR-0007).
- [ ] No time is printed raw from storage; every displayed time is converted to the Campus timezone and laid out on the 30-minute grid (ADR-0011).
- [ ] Equipment is printed exactly as stored; Capacity and Equipment decide nothing (ADR-0018, ADR-0009).
- [ ] MockMvc end-to-end tests cover: the page listing all eight Rooms with three staff-only marks, a date outside the range refused, an inserted Booking shown as Occupied without any holder identity (handout: MockMvc test).

Hmm wait "Booking table/entity exists for the day view to read, with the cancelled marker column already present" — earlier I said T5 introduces the cancelled column. If T3 creates the booking table incl. cancelled column, T5 doesn't need to add it. Which is better? The cancelled column was originally introduced in the #10 (double booking) ticket because constraint excluded cancelled rows. Our overlap query in T5 needs `cancelled`; if T3 creates booking table, it could include cancelled already, or T5 adds column. Simpler: T3 creates the Booking entity/table with the fields it needs to read: id, user_id, room_id, start, end, cancelled. Then T5 doesn't add the column. Adjust 0026 text ("The cancelled marker on the Booking row is introduced by this ticket" → change to "already exists from the day-view ticket"). Let me decide: T3 creates booking table with cancelled marker. Update ADR-0026 accordingly: "The Booking row carries a cancelled marker (present from the day-view ticket); the overlap query excludes Cancelled bookings, though nothing writes the marker until cancellation exists." Good. Also T5 AC doesn't introduce column.

Also, in T3, "a Booking in progress on today's view stays Occupied until its end" — how do we know in progress? With clock fixed in test. Since Bookings displayed as Occupied bands for the date regardless of "now" (the day view shows the whole day's bands). A started booking remains Occupied "until its end" simply because the band is shown as Occupied for its full interval; it's not treated as free. Fine — the test inserts a booking 09:00–11:00 today, clock 10:00, and asserts 09:00–11:00 Occupied. Good.

Also per ADR-0022, past dates not viewable; today is the first date. Good.

---

**T4 = #19 — Book a slot from the day view**

Blocked by: T3 (#18). Label ready-for-agent.

What to build:
The Current User chooses a Room on the day view and enters a date, a start and an end; the app validates the request, records the Booking and confirms what the User now holds. Everyone else sees the slot as Occupied. Validation rules: both ends on the 30-minute grid; the Booking carries one date and cannot cross midnight; duration derived from start and end (never an input) within the configured Duration limit (30 minutes to 4 hours shared by every Room); start strictly in the future on the Campus clock; start within the configured Booking horizon (30 days). All limits are configuration. This ticket does not yet refuse a Double booking (T5) or apply the Restricted room rule (T6).

AC:
- [ ] The booking form is on the day view: Room, date, start and end — no search form in between (ADR-0012).
- [ ] Plain JUnit tests cover the booking rules with the clock fixed and the Campus timezone pinned: both ends on the 30-minute grid (an off-grid time refused); 30 minutes accepted and 4 hours accepted, just outside refused; start strictly in the future (now and past refused); start within the horizon (the last date accepted, one day beyond refused); a request ending after midnight refused (ADR-0004, ADR-0005, ADR-0006, ADR-0011, ADR-0017).
- [ ] The Duration limit (minimum 30 minutes, equal to the grid step; maximum 4 hours) and the Booking horizon (30 days) are configuration values, shared by every Room; the Campus timezone is configured as `Africa/Casablanca`; tests read the configured values rather than hardcoding them (ADR-0005, ADR-0006, ADR-0011, ADR-0017).
- [ ] Duration is computed from start and end and is never an input (ADR-0004).
- [ ] A valid request records the Booking for the Current User and Room and confirms what the User now holds (Room, date, start, end in Campus time); the slot then shows as Occupied on the day view (ADR-0007, ADR-0012).
- [ ] A refused request re-renders the day view with the date and times intact and a distinct field-validation message; a refusal is never a stored Booking.
- [ ] Bookings store absolute instants (`TIMESTAMP WITH TIME ZONE` in H2) and derive their date in the Campus timezone; no stored instant is printed raw (ADR-0011, ADR-0017).
- [ ] Field-validation refusals are distinct from the restricted-room refusal (T6) and the Double booking refusal (T5).
- [ ] MockMvc end-to-end tests cover: a successful booking with confirmation and the slot appearing Occupied, an off-grid request refused, a past start refused, and a date beyond the horizon refused (handout: MockMvc test).
- [ ] The app never adjusts the requested interval on the User's behalf (ADR-0012).
- [ ] If this does not fit one agent session, split it by coverage — same-day grid booking first, then the policy limits — each slice with the page and its MockMvc test; never split into "rules only" and "page only".

Wait "a date beyond the horizon" T3 already refuses dates outside range at HTTP level (the day view). In the booking POST the date is part of the request, so server must refuse too. T4 covers. Also T3's server refuses date outside range on the GET day view. Both. OK.

Hmm — the fallback split note in ticket: okay? The user said "T4 must fit one agent session. If you think it does not, split it..." We judged fits. Including the fallback note is extra but harmless and follows instruction "Fine on T4: one session, with your fallback split by coverage". I'll include as a note; user can strike it when approving.

---

**T5 = #20 — Double booking refused, under the Room row lock**

Blocked by: T4 (#19). Label ready-for-agent.

What to build:
A Double booking — two Bookings on the same Room whose intervals overlap (each starts before the other ends) — is refused. The refusal names the interval that occupies the Room, re-renders the form with the requested date and times intact and that Room's Occupied bands beside it. A Booking that starts exactly as another ends is accepted, with no buffer, and the rule has no exception for any Role. Because embedded H2 has no exclusion constraint, the rule is enforced once, inside a per-Room serialized transaction: the creation transaction takes a write lock on the Room row (`SELECT … FOR UPDATE`), then checks for an overlapping un-cancelled Booking, then inserts (ADR-0026). Cancelled bookings do not block a new Booking. The tests are written in this order: plain JUnit tests of the overlap predicate, one MockMvc test of the refusal, then the deterministic concurrency test.

AC:
- [ ] First, plain JUnit tests of the overlap predicate: two intervals overlap when each starts before the other ends; a Booking starting exactly as another ends does not overlap; a Cancelled booking is ignored by the predicate (ADR-0026).
- [ ] Second, a MockMvc end-to-end test: an overlapping request on the same Room is refused with a message naming the interval that occupies the Room; the form comes back with the requested date and times intact and that Room's Occupied bands beside it; the message is distinct from field validation and from the restricted-room refusal (ADR-0012, ADR-0026).
- [ ] Third, a deterministic concurrency test: two requests race for overlapping intervals on the same Room; exactly one Booking is stored and the other is refused. The test must be red against a check-only implementation (no lock) and green with the Room row lock, and the lock must actually be shown to work on H2 2.5.252 — not assumed. If it cannot be made deterministic and reliable, stop and report rather than keeping a flaky test (ADR-0026).
- [ ] Creation runs in one transaction that takes the Room row write lock (`@Lock(PESSIMISTIC_WRITE)` / `SELECT … FOR UPDATE`), then queries the Room's un-cancelled overlapping Bookings, then inserts (ADR-0026).
- [ ] A Booking that starts exactly as another ends on the same Room is accepted; no buffer is required (ADR-0026).
- [ ] A directly persisted Cancelled booking (cancelled marker set, no cancellation screen yet) does not block a new overlapping Booking (ADR-0026).
- [ ] Every creation path applies the rule; a User's own Bookings in other Rooms are not affected — Personal overlap is out of scope and there is no second rule (ADR-0027).
- [ ] The app never adjusts the requested interval, never books the nearest free interval and never suggests free gaps; every retry is a new, explicit request (ADR-0012).
- [ ] A successful Booking after a refusal stores exactly the interval requested.

Hmm the directly persisted Cancelled booking AC needs `cancelled` column (from T3) and maybe a setter/repo save. Fine: test sets marker via repository (package-private test helper?). Fine.

---

**T6 = #21 — Restricted rooms follow the Role**

Blocked by: T2 (#17), T4 (#19). Wait should it also be blocked by T5? No; restriction rule is independent. Fine.

Label: ready-for-agent.

What to build:
The restricted-room rule: a Student attempting to book a Restricted room is refused with a message naming the restriction, distinguishable from field validation and from the Double booking refusal; a Staff member books the same Room without ceremony. The Restricted room stays visible in the day view, marked staff only. Capacity and Equipment never decide who may book — only the `restricted` flag and the Current User's Role are consulted (ADR-0024, ADR-0012, ADR-0009).

AC:
- [ ] A Student's booking request for a Restricted room is refused with a message naming the restriction; the requested date and times stay in the form; the refusal is distinct from field-validation and Double booking refusals (ADR-0024, ADR-0012).
- [ ] A Staff member can book a Restricted room through the same form (ADR-0024).
- [ ] The rule is a Role check on the Current User and has no exception: a Student cannot book a Restricted room by any request (ADR-0024).
- [ ] Capacity and Equipment are never consulted; only the `restricted` flag is read (ADR-0009, ADR-0018).
- [ ] A Restricted room remains visible in the day view, marked staff only, to every Current User (ADR-0012).
- [ ] Plain JUnit tests cover the decision for Student vs Staff on restricted and non-restricted Rooms (handout: business rules as plain JUnit tests).
- [ ] MockMvc end-to-end tests cover: Student refused on a Restricted room with the restriction named, Staff allowed on the same Room, Student allowed on a non-Restricted Room (handout: MockMvc test).

Hmm, "A Student cannot book a Restricted room by any request" maybe redundant. Fine.

Also do we want "The restriction governs membership...?"; reclassification dropped. Good.

---

**T7 = #22 — My bookings, and cancelling my own**

Blocked by: T5 (#20). Label ready-for-agent.

What to build:
One screen lists the Current User's own Bookings, split into upcoming and past. The booker can cancel their own Booking at any moment before its scheduled end — including after it has started — and the released interval becomes Available for everyone else. Cancellation writes a marker on the existing row and never deletes it; the row keeps its original interval. Past Bookings stay visible, and a Cancelled booking is marked differently from one that ended normally. Staff members have no power over another User's Booking.

AC:
- [ ] One screen lists the Current User's Bookings, split into upcoming and past groups (ADR-0008).
- [ ] The cancel action appears only on the upcoming group (ADR-0008).
- [ ] The booker can cancel their own Booking at any moment before its scheduled end, including after the start (checked with the clock fixed in the test) (ADR-0008).
- [ ] Cancellation sets the `cancelled` marker on the existing row; the row is not deleted and keeps its original interval (ADR-0008).
- [ ] A Cancelled booking stops occupying its Room: the released interval shows as Available on the day view and a new Booking for that interval is accepted (ADR-0008, ADR-0026).
- [ ] A Cancelled booking cannot be cancelled again.
- [ ] An Ended booking is an un-cancelled Booking whose end has passed; no stored transition marks it; it is final and cannot be cancelled (ADR-0008).
- [ ] The past group marks a Cancelled booking differently from one that ended normally (ADR-0008).
- [ ] Past Bookings are not hidden, and the Current User sees the full details only of their own Bookings (ADR-0007, ADR-0008).
- [ ] No Staff member (or any other User) can cancel, edit or reassign another User's Booking; the cancel request for someone else's Booking is refused and no such action is offered (ADR-0008).
- [ ] Plain JUnit tests cover the cancel-before-end and ended-is-final time logic; MockMvc end-to-end tests cover listing, cancelling, the released interval, and another User's refused cancel (handout: MockMvc test).

Wait: "the cancel request for someone else's Booking is refused" — what HTTP status? Not specified; refused is enough. Also the old ticket had "A User sees the full details of their own Bookings, and only their own (ADR-0007)". Good.

Also I should double check: T7 blocked by T5 — does it also need T3, T4? Transitive blockers: T5's blocker T4, T4's T3, T3's T2, T2's T1. `--blocked-by` native dependency typically lists direct blockers; transitively all covered? Unblocked when every blocker is closed — direct blocker closing implies its blockers closed. So listing T5 direct is fine. But note T7 also needs T2 for current user (transitive). Good.

T6: blocked by T2 and T4 (direct) — should it be blocked by T5? No. But wait T6's MockMvc tests after T5 will presumably run with the whole codebase (T5 merged). The order of ticket completion may be T6 before T5 or after; since blocked-by T2, T4 only, T6 can merge before or after T5. Fine.

Ticket numbers: #16–#22 in order T1..T7. Good.

Also ticket bodies should include `## Parent` like old? Condition 4 says create as sub-issues of #1. Old body has "## Parent\n\nProduct specification: campus room booking (#1)". I'll include that header for consistency. And "Blocked by: #16" line in body too, since instructor requires blockers stated. Maybe format: 

```
## Parent

Product specification: campus room booking (#1)

## Blocked by

- #16 (T1 ...)
```

Simpler: `**Blocked by:** #16 — ...`. I'll use the format seen in repo: "Blocked by: #n" per issue-tracker doc fallback: "Where dependencies aren't available, fall back to a `Blocked by: #<n>, #<n>` line at the top of the child body." So put `Blocked by: #16` near top. Include "Labels: ready-for-agent" not needed in body.

Now let me do the file edits. Sequence:
1. Write 4 ADRs.
2. Edit 12 ADRs to add Superseded-by lines after H1.
3. Edit 4 ADRs to add Clarified-by lines after H1. For those 4 (0004, 0007, 0008, 0009), they may also have existing header "Clarifies"? 0009 no; 0007 no; 0008 no; 0004 no. Just add.
4. Verify with grep.

Check the exact H1 lines + line endings. Files probably CRLF or LF; edit tool preserves. Use edit with oldString = H1 line text exactly; newString = H1 + "\n\n" + line. Need to ensure H1 text exact. Let me fetch first lines with `Get-Content -TotalCount 3` encoded properly (UTF-8) to confirm for each. Earlier output had em-dash garbling from PowerShell; the `read` tool output is trustworthy: showed e.g. `# Bookings are free intervals on a 30-minute grid` — pure ASCII. Let me verify quickly via read for the first 3 lines of each of the 16 ADRs? Could use grep for `^# ` to get all H1 lines.

**Tool: grep**

**Input:**
```json
{
  "include": "*.md",
  "limit": 100,
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr",
  "pattern": "^# "
}
```

Found 23 matches
D:\My Projects\campus-room-booking-software-factory\docs\adr\0003-tests-run-on-postgresql-testcontainers.md:
  Line 1: # Integration tests run against PostgreSQL via Testcontainers


D:\My Projects\campus-room-booking-software-factory\docs\adr\0005-booking-duration-limits.md:
  Line 1: # Booking duration is bounded by two configured limits


D:\My Projects\campus-room-booking-software-factory\docs\adr\0011-campus-timezone.md:
  Line 1: # One campus timezone; instants in the database


D:\My Projects\campus-room-booking-software-factory\docs\adr\0002-postgresql-via-docker-compose.md:
  Line 1: # PostgreSQL in Docker, configured from the environment


D:\My Projects\campus-room-booking-software-factory\docs\adr\0001-identity-and-role-based-access.md:
  Line 1: # Identity and role-based access control


D:\My Projects\campus-room-booking-software-factory\docs\adr\0004-bookings-are-free-intervals.md:
  Line 1: # Bookings are free intervals on a 30-minute grid


D:\My Projects\campus-room-booking-software-factory\docs\adr\0008-booker-only-cancellation.md:
  Line 1: # Only the booker may cancel, any time before the end


D:\My Projects\campus-room-booking-software-factory\docs\adr\0023-pinned-postgresql-version.md:
  Line 1: # Pinned PostgreSQL version is 17, read from Compose


D:\My Projects\campus-room-booking-software-factory\docs\adr\0010-overlapping-bookings-refused.md:
  Line 1: # Overlapping bookings are refused; touching ones are allowed


D:\My Projects\campus-room-booking-software-factory\docs\adr\0006-booking-horizon.md:
  Line 1: # Bookings start in the future and no more than 30 days ahead


D:\My Projects\campus-room-booking-software-factory\docs\adr\0009-room-catalogue-is-fixed-data.md:
  Line 1: # The room catalogue is fixed data, not a feature


D:\My Projects\campus-room-booking-software-factory\docs\adr\0007-bookings-visible-as-occupancy.md:
  Line 1: # Bookings are visible as occupancy, not as their booker


D:\My Projects\campus-room-booking-software-factory\docs\adr\0017-campus-timezone-africa-casablanca.md:
  Line 1: # The campus timezone is Africa/Casablanca


D:\My Projects\campus-room-booking-software-factory\docs\adr\0014-user-administration.md:
  Line 1: # User administration is a list, a search, and a role change


D:\My Projects\campus-room-booking-software-factory\docs\adr\0022-day-view-date-range.md:
  Line 1: # The day view spans today to the end of the Booking horizon


D:\My Projects\campus-room-booking-software-factory\docs\adr\0012-daily-availability-view.md:
  Line 1: # The main screen is one day of availability across all rooms


D:\My Projects\campus-room-booking-software-factory\docs\adr\0013-user-cannot-overlap-bookings.md:
  Line 1: # A user cannot be in two rooms at once


D:\My Projects\campus-room-booking-software-factory\docs\adr\0019-self-registration-replaces-expired-activation-link.md:
  Line 1: # Registering again replaces the Activation link of an inactive account


D:\My Projects\campus-room-booking-software-factory\docs\adr\0016-campus-email-domains.md:
  Line 1: # Campus email domains are matched exactly


D:\My Projects\campus-room-booking-software-factory\docs\adr\0020-bootstrap-administrator-from-environment.md:
  Line 1: # Bootstrap administrator: environment or refuse startup


D:\My Projects\campus-room-booking-software-factory\docs\adr\0021-forgotten-password-out-of-scope.md:
  Line 1: # Forgotten passwords are out of scope for this version


D:\My Projects\campus-room-booking-software-factory\docs\adr\0018-room-equipment-and-seed-catalogue.md:
  Line 1: # Room equipment is comma-separated text; the seed catalogue holds eight rooms


D:\My Projects\campus-room-booking-software-factory\docs\adr\0015-out-of-scope.md:
  Line 1: # What this version deliberately does not do


---

## Assistant

_Thinking:_

Good — all H1 lines ASCII. Note 0003, 0017, 0022 have trailing spaces? Doesn't matter; I'll match exact H1 text without trailing space — edit requires exact match; if trailing space exists oldString without it still matches as substring of line (it matches text in file; my oldString can be the H1 line text and newString replaces the line text; if there's trailing whitespace after it, it remains after the inserted text? Careful: replacing "# Title" with "# Title\n\n_Superseded..._" when the original is "# Title  \n" would yield "# Title\n\n_Superseded..._  \n". The trailing whitespace ends up at the end of my new line — harmless markdown. Actually it may make the italic line have trailing spaces (harmless). Fine.

Now write the four ADR files. Let me write carefully in the established style (H1, header line, paragraphs, ## Considered Options, ## Consequences). I'll use ASCII where possible? Existing ADRs use em dashes (encoded mess in repo). To avoid encoding issues, I'll write plain ASCII with hyphens/commas, and proper UTF-8 only if needed. New files written by `write` will be UTF-8. Existing ADRs may be cp1252 causing garbling; new files should be fine as UTF-8. Let me keep new ADRs in clean UTF-8, using simple punctuation (mostly ASCII; can use em dash? better avoid to keep clean). I'll use regular hyphens and commas.

Let me write 0024.

Now writing ADR-0024 to ADR-0027 with the carry-forward, then stamping the supersession and clarification headers.

**Tool: write**

**Input:**
```json
{
  "content": "# User switcher replaces accounts, sign-in and activation\n\n_Supersedes [ADR-0001](0001-identity-and-role-based-access.md), [ADR-0014](0014-user-administration.md), [ADR-0016](0016-campus-email-domains.md), [ADR-0019](0019-self-registration-replaces-expired-activation-link.md) and [ADR-0020](0020-bootstrap-administrator-from-environment.md)._\n\nThe app knows who is booking through a **User switcher**: a control on every page that lists the seeded **Users** and stores the choice in the HTTP session as the **Current User**. A **User** has only a name and exactly one **Role**, either **Student** or **Staff**. There is no email address, no password, no account, no activation, no sign-in form, no self-registration, no Administrator and no Spring Security.\n\nPicking a User is a client choice, not a credential. Nothing proves that the person at the keyboard is the User named, and the app treats the choice as the whole of identity. This limitation is accepted on purpose for this instructor-approved demo: the switcher is not a security mechanism, and no authorisation decision may pretend that it is one. Every authorisation decision is a Role check on the Current User, never a check against a particular User.\n\nThe roster is seed data, like the Room catalogue: three Students and one Staff member in a fixed seed order, identical in every environment and every test. Until somebody picks a User, the Current User is the first Student in the seed order. No screen creates, edits, deletes or changes the Role of a User, and no path mints a privileged identity.\n\nThe restricted-room rule is enforced as a Role check on the Current User. A Student attempting to book a Restricted room is refused with a message that names the restriction, distinguishable from field validation and from the Double booking refusal, and the requested date and times stay in the form. Staff members book any Room, including a Restricted room, without ceremony. A Restricted room stays visible in the day view to every User, marked staff only. Capacity and Equipment never decide who may book; only the `restricted` flag and the Current User's Role are consulted. The restriction governs who may create a Booking, not who may keep one, and ownership of a Booking is fixed at creation (ADR-0008).\n\n## Considered Options\n\n- **Real accounts with passwords, removing only registration and activation.** Rejected by the instructor constraint: real user accounts and passwords are out of scope; use a simple user switcher.\n- **A free-text booker name typed on each booking.** Rejected: there is no stable identity to hold booker-only cancellation, no Role to enforce the restricted-room rule, and \"who has this room\" becomes unreliable.\n- **Keep Spring Security in front of a switcher.** Rejected: it layers an authentication framework over a deliberate client choice that authenticates nobody, and invites the code to treat the choice as proof.\n- **Keep the Administrator Role without user administration.** Rejected: every power the Role carried was user administration, which is gone. Two Roles remain, Student and Staff.\n\n## Consequences\n\n- Every page carries the switcher; picking a User affects that session only, and another session is unaffected.\n- Anyone can act as any User, including Staff. This is the accepted price of the demo and must not be described as secure in the app or the docs.\n- A User holds exactly one Role: Student or Staff. There is no role ladder and no Administrator.\n- There are no passwords, hashes, activation links, email addresses, mail domains, bootstrap credentials, startup credential checks or Spring Security dependency; no credential exists to recover, view or reset.\n- The Booking code receives the Current User from the identity boundary; authorisation is a Role check on that User.\n- Bookings already held keep their owner when a Room is Restricted (ADR-0009); ownership never changes and nobody but the booker may cancel (ADR-0008).\n- A stable User row is still needed by future work on booker-only cancellation and the restricted-room rule; seeding a fixed roster is cheaper and more predictable than any account path.\n\n## What it takes over from superseded ADRs\n\n- **ADR-0001**: every User has exactly one Role; booking permission follows the Role (a Student may book any Room that is not a Restricted room; Staff may book any Room, including a Restricted room); the restricted-room refusal names the restriction and is distinguishable from field validation and the Double booking refusal; the Restricted room stays visible and marked staff only; authorisation is expressed as a Role check, never a check against a particular User; booking code receives an already-identified User; ownership of a Booking is fixed at creation.\n- **ADR-0014**: the User roster is fixed seed data; no screen lists, searches, creates, edits, deletes or re-roles a User; User rows are never deleted; a Role change never rewrites existing Bookings.\n- **ADR-0016**: nothing carries over. There is no email address at all, so no campus email domain and no domain check exist.\n- **ADR-0019**: nothing carries over. There is no Activation link and no self-registration.\n- **ADR-0020**: nothing carries over. There is no Administrator and no bootstrap credential; the timezone startup check (ADR-0011, ADR-0017) is unaffected and remains.\n",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0024-user-switcher-replaces-accounts.md"
}
```

Created file successfully: docs/adr/0024-user-switcher-replaces-accounts.md

---

## Assistant

_Thinking:_

Now 0025.

**Tool: write**

**Input:**
```json
{
  "content": "# Embedded in-memory H2 for the app and the tests\n\n_Supersedes [ADR-0002](0002-postgresql-via-docker-compose.md), [ADR-0003](0003-tests-run-on-postgresql-testcontainers.md) and [ADR-0023](0023-pinned-postgresql-version.md)._\n\nPersistent state lives in an embedded H2 database opened in memory (`jdbc:h2:mem:booking`), configured in `application.properties`, for the running app and for the tests alike. The H2 version is the one Spring Boot's dependency management pins (currently 2.5.252); it is not written into the project, so the application and the tests always use the same version. No database server, Docker daemon, Compose service, container, datasource credential or environment file is needed to start the app or run `./mvnw verify`.\n\nThe schema (`schema.sql`) and the seed (`data.sql`) sit in the source tree and run against the empty in-memory database at every start. `schema.sql` creates the tables; `data.sql` inserts the Room catalogue (and, once the User switcher exists, the User roster) with plain `INSERT` statements. Nothing survives a restart, and nothing needs to: the database starts empty and is rebuilt by the same scripts that ship with the code, so the schema and the seed always match the code and the demo always starts from a clean timetable. Because no row survives a start, there is no upsert rule and no rule protecting existing Bookings from a change in the seed: a Room removed from the seed or reclassified as Restricted simply takes effect on the next start.\n\nTests use the same engine. Every test context opens its own fresh in-memory database, so plain seed `INSERT`s never collide between contexts and no test can see another's rows.\n\n**Accepted limitation:** Bookings do not survive an application restart. Restarting the app loses every Booking. This is deliberate, not an oversight: the schema grows ticket by ticket and a persistent file would go stale on each pull, the demo must start from a clean timetable, and H2 file mode locks the database to one process.\n\n## Considered Options\n\n- **File-based embedded H2.** Rejected: the data directory goes stale as the schema changes ticket by ticket, the demo would not start clean, and file mode locks the database to one process.\n- **Keeping PostgreSQL, Docker Compose and Testcontainers.** Rejected by the instructor constraint: the stack requires embedded H2.\n- **H2 for tests, PostgreSQL for the app.** Rejected: it keeps the Docker dependency and two database dialects for a project whose persistence rules are small.\n- **Datasource URL and credentials from the environment.** Rejected as unnecessary: embedded H2 needs no credentials, and the in-memory URL is a plain setting in `application.properties`.\n\n## Consequences\n\n- `./mvnw verify` needs no Docker daemon; CI runs it without Docker, and `compose.yaml`, the PostgreSQL driver, Testcontainers and the `DB_*` environment variables are removed.\n- Data is lost on every restart. Any restart is a fresh timetable; nothing in the app may assume a Booking outlives a boot.\n- `schema.sql` and `data.sql` use plain H2 2.5.252 syntax and plain `INSERT`s; `spring.jpa.hibernate.ddl-auto=validate` must pass on H2, so no PostgreSQL-only type, SQL or Hibernate column definition remains.\n- Tests must pin the engine the app uses: each test context gets a unique in-memory URL (for example a per-context `jdbc:h2:mem:` name), so the seed runs independently per context and tests stay isolated.\n- One database process only; two instances cannot share state. Deployment is out of scope, so this costs nothing here.\n- The consequences of ADR-0009 about re-seeding never deleting a Room row, and reclassifying a Room not touching existing Bookings, no longer apply; ADR-0004's consequence that PostgreSQL enforces the overlap rule declaratively no longer applies. Both ADRs carry a \"Clarified by\" header pointing here.\n\n## What it takes over from superseded ADRs\n\n- **ADR-0002**: Spring Data JPA remains the persistence approach (entities, repositories and services keep their shape); schema and seed data live in the source tree; no database credential appears in the source tree (now there is none at all).\n- **ADR-0003**: tests run against the same database engine as the app; each test run's data is isolated so no test depends on another's leftovers; the suite needs no external daemon; `./mvnw verify` gates every commit.\n- **ADR-0023**: one database version, pinned in one place that both the app and the tests read (now the Spring Boot BOM), so the two cannot drift and no version is duplicated in the project.\n",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0025-embedded-in-memory-h2.md"
}
```

Created file successfully: docs/adr/0025-embedded-in-memory-h2.md

---

## Assistant

**Tool: write**

**Input:**
```json
{
  "content": "# Double booking is refused inside a per-Room serialized transaction\n\n_Supersedes [ADR-0010](0010-overlapping-bookings-refused.md)._\n\nA **Double booking** is two **Bookings** on the same **Room** whose intervals overlap, meaning each starts before the other ends. The later request is refused. A Booking that starts exactly as another ends is accepted, with no buffer, and the rule has no exception for any Role. A **Cancelled booking** no longer occupies its Room and does not block a new Booking.\n\nEmbedded H2 has no exclusion constraint and no range type, and a `CHECK` constraint cannot read other rows. The rule is therefore enforced once, in the application, and not twice. This ADR replaces ADR-0010's \"enforced twice, the database is the last word\" with: **enforced once, inside a per-Room serialized transaction**. Creating a Booking runs in one transaction that first takes a write lock on the Room's row (`SELECT ... FOR UPDATE`, through Spring Data JPA `@Lock(PESSIMISTIC_WRITE)`), then queries the Room's un-cancelled Bookings for an overlapping interval, then inserts. Two requests racing for the same Room serialize on that row: the second waits for the first to commit, then sees its Booking and is refused. With only one overlap rule in the product (Personal overlap is dropped, ADR-0027), there is exactly one lock to take and no lock-ordering deadlock.\n\nA refusal names the interval that occupies the Room, re-renders the form with the requested date and times intact and that Room's Occupied bands beside it, and is a distinct message from field validation and from the restricted-room refusal. The app never adjusts the requested interval, never books the nearest free interval and never suggests free gaps; every retry is a new, explicit request by the User.\n\nThe rule is proven by three kinds of test, in this order: plain JUnit tests of the overlap predicate (touching intervals allowed, cancelled Bookings ignored), one MockMvc test of the refusal naming the occupying interval, and a deterministic concurrency test that is red against a check-only implementation and green with the Room row lock, verified on the H2 version the project uses. If the concurrency test cannot be made deterministic and reliable, it is reported rather than kept flaky.\n\n## Considered Options\n\n- **Application check with no lock.** Rejected: two racing requests both pass the overlap query and both insert, which is exactly the double booking the rule exists to prevent.\n- **Slot-expansion table with a unique key on (Room, 30-minute slot).** Considered as the portable database constraint: each Booking writes its grid slots and a duplicate slot is rejected. Rejected as heavier than this product needs: a second table and entity, slot rows written and removed on every Booking and cancellation, and the guarantee still only covers writes that go through slot rows.\n- **H2 `BEFORE INSERT` Java trigger.** Rejected: an H2-specific Java class named in `schema.sql`, hard to read and to test, and its check is still a query.\n- **`SERIALIZABLE` isolation with retry.** Rejected: H2's snapshot isolation is coarse and version-sensitive, and a serialization failure that looks like a bug would need a retry loop.\n- **Database exclusion constraint.** Not available on H2; this is why the enforcement moved into the locked transaction.\n\n## Consequences\n\n- The guarantee is \"enforced once, inside a per-Room serialized transaction\": every creation path must go through the locked service. A raw insert into the `booking` table that bypasses the service can still store a Double booking.\n- All creations for one Room serialize on the Room row; throughput is bounded by transaction duration, and Rooms do not contend with each other.\n- The overlap query and the lock live in the same transaction, or the lock protects nothing.\n- Cancellation writes a marker on the existing row instead of deleting it (ADR-0008); the overlap query must exclude cancelled rows, or a released interval would keep blocking new Bookings.\n- The old database-constraint seam (persisting two overlapping rows directly and expecting the second to be rejected) no longer exists; the deterministic concurrency test replaces it.\n- If the concurrency test cannot be made deterministic, the rule is reported to the user instead of being backed by a flaky test.\n\n## What it takes over from ADR-0010\n\n- Intervals overlap when each starts before the other ends; a Booking starting exactly as another ends is not a Double booking.\n- The later request is refused; the rule has no exception for any Role.\n- A Cancelled booking no longer occupies its Room and does not block a new Booking.\n- A refusal names the interval that occupies the Room and reaches the User as a clear, specific message distinguishable from field validation and from the restricted-room refusal.\n- The requested date and times stay intact in the form on refusal, with that Room's Occupied bands shown beside it.\n- The app never adjusts the requested interval on the User's behalf; every retry is a new, explicit request.\n",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0026-double-booking-per-room-lock.md"
}
```

Created file successfully: docs/adr/0026-double-booking-per-room-lock.md

---

## Assistant

_Thinking:_

Now 0027. Need out-of-scope list, five stories, dropped personal overlap; carry from 0013, 0015, 0021. Also include "polished design"? Let me include the instructor out-of-scope list items: deployment and hosting, payments, mobile apps, polished design (from handout). But the user said nothing refers to a visual or accessibility pass — polished design is fine. Hmm, maybe include them for completeness of "Out of Scope". Old ADR-0015 didn't have those (instructor constraints file says they're out of scope). I'll add a short bullet: "Deployment and hosting, payments, mobile apps and polished design (instructor constraints)." That is fine and not a "visual pass".

Wait, risk: the user explicitly said "T8 is dropped entirely, not optional. The handout puts polished design out of scope. The set is 7 tickets (T1 to T7), and nothing refers to a visual or accessibility pass." Mentioning "polished design" as out of scope is consistent with their statement. Good.

Also "anonymous browsing": with Current User default, day view always has current user; is anonymous browsing still a thing? Record as: no anonymous session — the day view requires a Current User, and the default first Student supplies one.

Should the site require "signing in"? Gone. fine.

Write 0027.

**Tool: write**

**Input:**
```json
{
  "content": "# Core scope is five user stories; Personal overlap is dropped\n\n_Supersedes [ADR-0013](0013-user-cannot-overlap-bookings.md), [ADR-0015](0015-out-of-scope.md) and [ADR-0021](0021-forgotten-password-out-of-scope.md)._\n\nThe product scope is five core user stories, matching the instructor constraint of about 4 to 6:\n\n1. **View rooms and free slots** (S1): one day, every Room, its Occupied and Available intervals, building, Capacity, Equipment and the staff-only marking. Other Users' Bookings appear only as Occupied (ADR-0007, ADR-0012, ADR-0022).\n2. **Book a slot** (S2): a Room, date, start and end on the 30-minute grid, with the Duration limit, Booking horizon and Campus timezone rules (ADR-0004, ADR-0005, ADR-0006, ADR-0011, ADR-0017).\n3. **Refuse a Double booking** (S3): an overlap on the same Room is refused under the per-Room lock, touching intervals are allowed (ADR-0026).\n4. **Cancel my own Booking** (S4): the booker cancels before the end, the released slot becomes Available, Cancelled and Ended are shown differently (ADR-0008).\n5. **One restricted-room rule** (S5): a Student is refused with the restriction named, Staff may book, the Room stays visible and marked (ADR-0024).\n\nRules already decided hang inside those stories rather than forming further stories: the 30-minute grid, Duration limit, Booking horizon, Campus timezone, occupancy-only visibility, the own-Bookings screen split into upcoming and past, and the restricted-room rule. The spec may record that the ticket for S2 can be split by coverage if it outgrows one session, but the story stays single.\n\n**Personal overlap is dropped.** ADR-0013's rule that a User may not hold overlapping Bookings in different Rooms is removed: a User may now hold overlapping Bookings in different Rooms. There is one overlap rule (Double booking), one refusal message, and exactly one lock (ADR-0026). Nothing else replaces it, and no role or screen enforces it.\n\n## Out of Scope\n\nEverything below is deliberately not built in this version; adding one reopens this ADR or the ADR named:\n\n- Real accounts, sign-in, passwords, self-registration, Activation links, email, Campus email domains, role administration and the Administrator Role — replaced by the User switcher (ADR-0024). No credential recovery of any kind.\n- Personal overlap — a User may hold overlapping Bookings in different Rooms (this ADR).\n- Email notifications of any kind: booking confirmations, refusals, reminders. No mail is part of the stack (ADR-0024).\n- Recurring or series Bookings; a weekly Booking is made week by week within the Booking horizon (ADR-0004, ADR-0006).\n- Searching or filtering Rooms by Capacity, building or Equipment; the fields are shown, never queried (ADR-0009, ADR-0012).\n- Managing the Room catalogue in the app — no create, edit or delete screen for any Role (ADR-0009).\n- Editing the User roster or Roles in the app — Users are seed data (ADR-0024).\n- Per-user timezones (ADR-0011, ADR-0017).\n- Buffers between Bookings; touching Bookings are allowed (ADR-0026).\n- Cancelling, editing or reassigning another User's Booking, including no-shows, by any Role including Staff (ADR-0008).\n- Anonymous browsing — the day view always has a Current User, defaulting to the first Student in the seed order (ADR-0024).\n- Bookings that cross midnight — a Booking carries one date (ADR-0004).\n- Suggesting free gaps or adjusting a requested interval automatically (ADR-0012).\n- Analytics, exports and reporting on room usage.\n- Persistence across restarts — the in-memory database is empty at every start (ADR-0025).\n- Deployment and hosting, payments, mobile apps and polished design (instructor constraints).\n\n## Considered Options\n\n- **Keep Personal overlap as a second overlap rule.** Rejected: it is the one rule not in the instructor's five core stories, it would need a second refusal message and a second concurrency guard under H2, and it is not required to demonstrate \"a Room has one holder\".\n- **Treat Personal overlap as a story of its own.** Rejected: it would push the core count past the instructor's 4 to 6 without adding a distinct user goal.\n- **Keep the old identity surface as out-of-scope-only ADRs.** Rejected: the decisions that survive are restated in the new ADRs, and the superseded ADRs keep the history.\n\n## Consequences\n\n- Five stories and seven tickets (T1 to T7) cover the delivered product; the spec's user stories are rewritten around S1 to S5.\n- A single overlap rule makes the double-booking guarantee simple to explain and to test, and there is no second lock or second refusal message.\n- A User can be booked into two Rooms at the same time; the app does not detect or forbid it.\n- The explicit no-s above are as binding as the yes-s: removing one reopens this ADR or the named ADR, not a quiet addition.\n- Dependencies between omitted items noted earlier still hold where relevant: a recurring Booking still lives inside the horizon, and a notification still depends on mail being added (ADR-0024).\n\n## What it takes over from superseded ADRs\n\n- **ADR-0013**: a User may hold as many non-overlapping Bookings on a day as they like, in different Rooms; a Booking touching their own other Booking is ordinary use; no Role exception exists. Also carries the acknowledgment that a double-submitted form or a second open tab must not leave a User in two Rooms for the same Room — now covered solely by the Double booking rule's Room lock (ADR-0026).\n- **ADR-0015**: the out-of-scope items that still apply — recurring or series Bookings, searching or filtering Rooms, managing the Room catalogue, per-user timezones, buffers between Bookings, cancelling or editing another User's Booking, Bookings that cross midnight, suggesting free gaps or adjusting an interval automatically, analytics, exports and reporting. Email notifications remain out of scope, now because no mail exists at all (ADR-0024). Deleting Users, password viewing/reset and minting Administrators leave the list because none of those concepts exist; anonymous browsing is restated as the day view always having a Current User.\n- **ADR-0021**: no credential recovery of any kind exists; there are no credentials in the product to recover (ADR-0024). The operator-driven recovery paragraphs that assumed passwords are dropped with it.\n",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0027-core-scope-five-stories.md"
}
```

Created file successfully: docs/adr/0027-core-scope-five-stories.md

---

## Assistant

_Thinking:_

Now add Superseded-by headers to 12 ADRs and Clarified-by headers to 4 ADRs. Use edit tool with oldString = H1 and newString = H1 + "\n\n_Superseded by ..._". Do them in parallel calls? The edit tool calls are independent files, so can batch in one message (multiple tool calls). I'll do them.

Lines:
0001: `_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._`
0002: `_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._`
0003: `_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._`
0010: `_Superseded by [ADR-0026](0026-double-booking-per-room-lock.md)._`
0013: `_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._`
0014: `_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._`
0015: `_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._`
0016: `_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._`
0019: `_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._`
0020: `_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._`
0021: `_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._`
0023: `_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._`

Clarified by:
0004: `_Clarified by [ADR-0026](0026-double-booking-per-room-lock.md): the overlap rule is enforced by the Room row lock in a serialized transaction, not by a PostgreSQL constraint._`
0007: `_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): the signed-in User is the Current User chosen through the User switcher; Staff may not cancel or edit another User's Booking._`

Hmm the user said "one-line 'Clarified by ADR-00NN' header ... following the existing 'Clarifies' header format". Existing format: `_Clarifies [ADR-0001](0001-identity-and-role-based-access.md): the campus domain check on both account-creation paths._` So keep one line with short colon phrase.

0007: `_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): the signed-in User is the Current User; Staff and Students see others' Bookings the same way._` Hmm keep short: "the current User is the User switcher's choice, in one Role of Student or Staff."
Let me write: `_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): "signed in" now means the Current User; there are only Student and Staff Roles._`
0008: `_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): "Staff and administrators" are now Staff only._` Hmm quotes fine. Maybe simpler: `_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): Staff alone has no power over another User's Booking._`
0009: has two clarifications (0024 for ADMIN, 0025 for seed persistence). One line listing both: `_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md) and [ADR-0025](0025-embedded-in-memory-h2.md): there is no Administrator Role, and an in-memory database rebuilt at each start needs no row-preserving re-seed._`
Good, one line.

Wait: existing ADR-0009's H1: `# The room catalogue is fixed data, not a feature`.

Do the edits now, 16 calls in parallel. Each oldString is the H1. Need exact H1 text. From grep:
0001 `# Identity and role-based access control`
0002 `# PostgreSQL in Docker, configured from the environment`
0003 `# Integration tests run against PostgreSQL via Testcontainers`
0004 `# Bookings are free intervals on a 30-minute grid`
0007 `# Bookings are visible as occupancy, not as their booker`
0008 `# Only the booker may cancel, any time before the end`
0009 `# The room catalogue is fixed data, not a feature`
0010 `# Overlapping bookings are refused; touching ones are allowed`
0013 `# A user cannot be in two rooms at once`
0014 `# User administration is a list, a search, and a role change`
0015 `# What this version deliberately does not do`
0016 `# Campus email domains are matched exactly`
0019 `# Registering again replaces the Activation link of an inactive account`
0020 `# Bootstrap administrator: environment or refuse startup`
0021 `# Forgotten passwords are out of scope for this version`
0023 `# Pinned PostgreSQL version is 17, read from Compose`

Check 0004 name: `0004-bookings-are-free-intervals.md`.
0007: `0007-bookings-visible-as-occupancy.md`
0008: `0008-booker-only-cancellation.md`
0009: `0009-room-catalogue-is-fixed-data.md`

Let me batch all edits.

**Tool: edit**

**Input:**
```json
{
  "newString": "# Identity and role-based access control\n\n_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._",
  "oldString": "# Identity and role-based access control",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0001-identity-and-role-based-access.md"
}
```

Edited docs/adr/0001-identity-and-role-based-access.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# PostgreSQL in Docker, configured from the environment\n\n_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._",
  "oldString": "# PostgreSQL in Docker, configured from the environment",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0002-postgresql-via-docker-compose.md"
}
```

Edited docs/adr/0002-postgresql-via-docker-compose.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Integration tests run against PostgreSQL via Testcontainers\n\n_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._",
  "oldString": "# Integration tests run against PostgreSQL via Testcontainers",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0003-tests-run-on-postgresql-testcontainers.md"
}
```

Edited docs/adr/0003-tests-run-on-postgresql-testcontainers.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Bookings are free intervals on a 30-minute grid\n\n_Clarified by [ADR-0026](0026-double-booking-per-room-lock.md): the overlap rule is enforced by the Room row lock, not by a PostgreSQL constraint._",
  "oldString": "# Bookings are free intervals on a 30-minute grid",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0004-bookings-are-free-intervals.md"
}
```

Edited docs/adr/0004-bookings-are-free-intervals.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Bookings are visible as occupancy, not as their booker\n\n_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): \"signed in\" means the Current User, and only Student and Staff Roles exist._",
  "oldString": "# Bookings are visible as occupancy, not as their booker",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0007-bookings-visible-as-occupancy.md"
}
```

Edited docs/adr/0007-bookings-visible-as-occupancy.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Only the booker may cancel, any time before the end\n\n_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): Staff alone has no power over another User's Booking, and there is no Administrator._",
  "oldString": "# Only the booker may cancel, any time before the end",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0008-booker-only-cancellation.md"
}
```

Edited docs/adr/0008-booker-only-cancellation.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# The room catalogue is fixed data, not a feature\n\n_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md) and [ADR-0025](0025-embedded-in-memory-h2.md): there is no Administrator Role, and the in-memory database is rebuilt empty at each start, so no row-preserving re-seed rule is needed._",
  "oldString": "# The room catalogue is fixed data, not a feature",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0009-room-catalogue-is-fixed-data.md"
}
```

Edited docs/adr/0009-room-catalogue-is-fixed-data.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Overlapping bookings are refused; touching ones are allowed\n\n_Superseded by [ADR-0026](0026-double-booking-per-room-lock.md)._",
  "oldString": "# Overlapping bookings are refused; touching ones are allowed",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0010-overlapping-bookings-refused.md"
}
```

Edited docs/adr/0010-overlapping-bookings-refused.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# A user cannot be in two rooms at once\n\n_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._",
  "oldString": "# A user cannot be in two rooms at once",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0013-user-cannot-overlap-bookings.md"
}
```

Edited docs/adr/0013-user-cannot-overlap-bookings.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# User administration is a list, a search, and a role change\n\n_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._",
  "oldString": "# User administration is a list, a search, and a role change",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0014-user-administration.md"
}
```

Edited docs/adr/0014-user-administration.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# What this version deliberately does not do\n\n_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._",
  "oldString": "# What this version deliberately does not do",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0015-out-of-scope.md"
}
```

Edited docs/adr/0015-out-of-scope.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Campus email domains are matched exactly\n\n_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._",
  "oldString": "# Campus email domains are matched exactly",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0016-campus-email-domains.md"
}
```

Edited docs/adr/0016-campus-email-domains.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Registering again replaces the Activation link of an inactive account\n\n_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._",
  "oldString": "# Registering again replaces the Activation link of an inactive account",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0019-self-registration-replaces-expired-activation-link.md"
}
```

Edited docs/adr/0019-self-registration-replaces-expired-activation-link.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Bootstrap administrator: environment or refuse startup\n\n_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._",
  "oldString": "# Bootstrap administrator: environment or refuse startup",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0020-bootstrap-administrator-from-environment.md"
}
```

Edited docs/adr/0020-bootstrap-administrator-from-environment.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Forgotten passwords are out of scope for this version\n\n_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._",
  "oldString": "# Forgotten passwords are out of scope for this version",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0021-forgotten-password-out-of-scope.md"
}
```

Edited docs/adr/0021-forgotten-password-out-of-scope.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "# Pinned PostgreSQL version is 17, read from Compose\n\n_Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._",
  "oldString": "# Pinned PostgreSQL version is 17, read from Compose",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0023-pinned-postgresql-version.md"
}
```

Edited docs/adr/0023-pinned-postgresql-version.md (1 replacement)

---

## Assistant

_Thinking:_

Wait: I need to check the edits didn't break the existing "Clarifies" lines placement in 0016, 0019, 0020, 0021: I inserted Superseded line right after H1, then existing blank + `_Clarifies ..._`. Let me verify the top lines of a couple of files, and run a grep for "Superseded by" and "Clarified by" to confirm 12 + 4. Also confirm original phrase text was NOT changed (only header added) — I matched H1 only.

Verify.

**Tool: shell**

**Input:**
```json
{
  "command": "Write-Output \"===== superseded =====\"; Select-String -Path docs/adr/*.md -Pattern '^_Superseded by' | ForEach-Object { \"$($_.Filename): $($_.Line)\" }; Write-Output \"===== clarified =====\"; Select-String -Path docs/adr/*.md -Pattern '^_Clarified by' | ForEach-Object { \"$($_.Filename): $($_.Line)\" }; Write-Output \"===== header context 0016 =====\"; Get-Content docs/adr/0016-campus-email-domains.md -TotalCount 7 -Encoding UTF8; Write-Output \"===== header context 0009 =====\"; Get-Content docs/adr/0009-room-catalogue-is-fixed-data.md -TotalCount 5 -Encoding UTF8"
}
```

===== superseded =====
0001-identity-and-role-based-access.md: _Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._
0002-postgresql-via-docker-compose.md: _Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._
0003-tests-run-on-postgresql-testcontainers.md: _Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._
0010-overlapping-bookings-refused.md: _Superseded by [ADR-0026](0026-double-booking-per-room-lock.md)._
0013-user-cannot-overlap-bookings.md: _Superseded by [ADR-0027](0027-core-scope-five-stories.md)._
0014-user-administration.md: _Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._
0015-out-of-scope.md: _Superseded by [ADR-0027](0027-core-scope-five-stories.md)._
0016-campus-email-domains.md: _Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._
0019-self-registration-replaces-expired-activation-link.md: _Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._
0020-bootstrap-administrator-from-environment.md: _Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._
0021-forgotten-password-out-of-scope.md: _Superseded by [ADR-0027](0027-core-scope-five-stories.md)._
0023-pinned-postgresql-version.md: _Superseded by [ADR-0025](0025-embedded-in-memory-h2.md)._
===== clarified =====
0004-bookings-are-free-intervals.md: _Clarified by [ADR-0026](0026-double-booking-per-room-lock.md): the overlap rule is enforced by the Room row lock, not by a PostgreSQL constraint._
0007-bookings-visible-as-occupancy.md: _Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): "signed in" means the Current User, and only Student and Staff Roles exist._
0008-booker-only-cancellation.md: _Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md): Staff alone has no power over another User's Booking, and there is no Administrator._
0009-room-catalogue-is-fixed-data.md: _Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md) and [ADR-0025](0025-embedded-in-memory-h2.md): there is no Administrator Role, and the in-memory database is rebuilt empty at each start, so no row-preserving re-seed rule is needed._
===== header context 0016 =====
# Campus email domains are matched exactly

_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._

_Clarifies [ADR-0001](0001-identity-and-role-based-access.md): the campus domain check on both account-creation paths._

The campus issues two email address domains, and the two account-creation paths do not accept
===== header context 0009 =====
# The room catalogue is fixed data, not a feature

_Clarified by [ADR-0024](0024-user-switcher-replaces-accounts.md) and [ADR-0025](0025-embedded-in-memory-h2.md): there is no Administrator Role, and the in-memory database is rebuilt empty at each start, so no row-preserving re-seed rule is needed._

Rooms arrive in the database through seed data or a migration: their name, building, capacity, equipment and whether they are restricted. The app offers no screen to create, edit, remove or reclassify a room, and no role - `ADMIN` included - can do so from inside it. Adding a room or changing its restricted status is a data change shipped with a release, and the seed data is the single place where "which rooms are special" is answered.


---

## Assistant

_Thinking:_

ADRs written and headers in place. Note 0009's body text has the encoding-damaged dash but unchanged (good, per no edit inside).

Now produce the reply: carry-forward list (what each new ADR takes over) as required, then the full text of T1–T7 for approval. This will be a long message. Also mention the ADR-0022 oddity ("started before today" sentence conflicts with ADR-0004's no cross-midnight) — T3 handles in-progress today. Flag briefly.

I need to also mention T-number-to-issue mapping (#16–#22) as planned on creation. And say nothing runs against gh until approval.

Let me write the carry-forward summary table compactly: (already written inside ADRs, but the user asked "list what each new ADR takes over") — provide a tight list.

Carry-forward:

**ADR-0024 takes over:**
- 0001: one Role per User; Student may book non-restricted; Staff may book all including Restricted; restricted refusal names the restriction, distinguishable; room visible marked staff only; Role-check authorisation, never per-User; booking code receives identified User; ownership fixed at creation.
- 0014: roster fixed seed data; no admin screen; User rows never deleted; Role change never rewrites Bookings.
- 0016: nothing.
- 0019: nothing.
- 0020: nothing (timezone startup check from 0011/0017 unaffected).

**ADR-0025 takes over:**
- 0002: Spring Data JPA persistence approach; schema/seed in source tree; no DB credential in source tree.
- 0003: tests on same engine; isolated test data; `./mvnw verify` gates commits; no daemon.
- 0023: one version pinned in one place (Spring Boot BOM), shared by app and tests.
- Database already in 0009 consequences: dead → Clarified by.

**ADR-0026 takes over:**
- 0010: overlap definition (each starts before the other ends); later refused; no role exception; cancelled frees; refusal names occupying interval; distinct from field/restricted refusal; form keeps inputs + bands beside; never adjusts/suggests; touching allowed no buffer.

**ADR-0027 takes over:**
- 0013: many non-overlapping Bookings per day in different Rooms; touching own bookings ordinary; no role exception; double-submitted form concern now carried by Double booking lock.
- 0015: applicable out-of-scope items (recurring, filtering, catalogue managing, per-user timezones, buffers, cancel/edit another's, cross-midnight, gap suggestions, analytics/exports/reporting, email notifications restated as no mail), anonymous browsing → always Current User.
- 0021: no credential recovery; no credentials exist.

Now ticket texts. Let me finalize and format them clearly for approval. The user wants "full text of T1 to T7". I'll present each ticket: proposed number/title, labels, blocked-by, parent, then the body in a code block? Using fenced blocks makes copy straightforward and clearly "full text". Use `markdown` fenced block for each body. But fenced blocks with backticks inside—fine. Also `- [ ]` checkboxes should be in the body.

Let me write the final texts, checking consistency with ADR numbers and decisions:

T1 (#16): title "Migrate to embedded in-memory H2 and keep the Room catalogue page green".
Body: as drafted. Let me refine AC list to be complete and testable:

```
## Parent

Product specification: campus room booking (#1)

**Blocked by:** none
**Label:** ready-for-agent

## What to build

Replace PostgreSQL 17, Docker Compose and Testcontainers with an embedded in-memory H2
database: `jdbc:h2:mem:booking` from `application.properties`, the H2 version that
Spring Boot 4.2.0 manages (2.5.252 today, never typed into the project), and tests
running on the same engine. The Room catalogue page keeps working unchanged: the eight
seeded Rooms with the same building, Capacity, Equipment and three staff-only markings.
This ticket closes the "Known gap" recorded in `docs/instructor-constraints.md`.
ADR-0025.

## Acceptance criteria

- [ ] ...
```

Write AC (tight):
1. H2 is the only database: `spring-boot-starter-data-jpa` persists to `jdbc:h2:mem:booking` configured in `application.properties`; PostgreSQL driver, both Testcontainers dependencies, `compose.yaml` and `PostgresImage.java` are removed; no Docker daemon is needed to start the app or run the tests (ADR-0025).
2. No H2 version is declared in `pom.xml`; the version comes from Spring Boot 4.2.0 (2.5.252 today), so app and tests share it (ADR-0025).
3. `schema.sql` and `data.sql` are valid H2 2.5.252 SQL: `schema.sql` creates the tables, `data.sql` inserts the eight Rooms of ADR-0018 with plain `INSERT` statements, no PostgreSQL-only type or syntax remains, and `spring.jpa.hibernate.ddl-auto=validate` passes (ADR-0025).
4. Starting the app needs no `.env` file and no database credential; the `DB_*` entries are gone from `.env.example` (delete it if nothing remains) (ADR-0025).
5. `./mvnw verify` passes with no Docker daemon; the `docker info` step is removed from `.github/workflows/ci.yml` (ADR-0025).
6. The existing `RoomCatalogueHttpTest` assertions stay byte-for-byte identical — status 200, the same eight Rooms with the same name/building/Capacity/Equipment checks, the same count of three staff-only markings — and the test becomes a MockMvc end-to-end test: `@SpringBootTest` + `@AutoConfigureMockMvc`, `MockMvc` instead of `webEnvironment = RANDOM_PORT` and `java.net.http.HttpClient` (handout: every ticket has at least one MockMvc test).
7. `BookingApplicationTests.contextLoads` stays green without Testcontainers.
8. Each test context opens its own fresh in-memory database (unique `jdbc:h2:mem:` name per context), so plain seed `INSERT`s never collide and no test sees another's rows (ADR-0025).
9. The server port remains 8083 (instructor accepted it); `spring.jpa.open-in-view=false` stays.
10. The "Known gap" section is removed from `docs/instructor-constraints.md`, as that file requires once the migration is merged.

T2 (#17):
```
## What to build

The app knows who is using it through a simple User switcher, with no accounts and no credentials. A User has a name and exactly one Role — STUDENT or STAFF. The seed holds three Students and one Staff in a fixed seed order. Every page carries the switcher in its header: it shows the Current User's name and Role and lists every seeded User; choosing one stores the choice in the HTTP session. Until a choice is made, the Current User is the first Student in the seed order. There is no email, password, sign-in, activation, Administrator or Spring Security (ADR-0024). The Current User is supplied to the rest of the app by the identity boundary.
```
AC:
- [ ] `User` has an id, a unique name and exactly one `Role` (`STUDENT` or `STAFF`); the table has no email, password or activation column (ADR-0024).
- [ ] The seed inserts three Students and one Staff in a fixed order, identical in every environment and every test (ADR-0024).
- [ ] Every rendered page shows the Current User's name and Role and a switcher listing all seeded Users (ADR-0024).
- [ ] Picking a User sets the Current User for later requests in the same session; the header shows the new choice; another session is unaffected (ADR-0024).
- [ ] A switch request naming an unknown User is refused and leaves the Current User unchanged.
- [ ] With no choice in the session, every request is attributed to the first Student in seed order (ADR-0024).
- [ ] There is no Spring Security dependency, sign-in form, password field, registration or activation route anywhere (ADR-0024).
- [ ] No screen creates, edits, deletes or changes the Role of a User (ADR-0024).
- [ ] A MockMvc end-to-end test proves the default Current User is the first Student, switching to the Staff User switches the Current User, and switching back works (handout: MockMvc test).
- [ ] Authorisation decisions read the Role of the Current User, never a particular User (ADR-0024).

T3 (#18):
Title: "The day view: rooms and free slots"
What to build:
The home screen becomes the day view for the Current User: one date, every Room, and each Room's Occupied and Available intervals for that day. The date range runs from today on the Campus clock to the last date the Booking horizon reaches, derived from configuration. Every Room shows its name, building, Capacity, Equipment (printed exactly as stored) and a staff-only marking when it is a Restricted room — no Room is hidden. Bookings appear only as Occupied bands; nothing identifies the User who holds one. This ticket delivers the read model and the page; creating a Booking arrives in the next ticket.

AC:
- [ ] The day view takes one date, default today on the Campus clock in `Africa/Casablanca`; the Campus timezone and the Booking horizon (30 days) are configuration values (ADR-0011, ADR-0017, ADR-0006).
- [ ] The selectable range runs from today on the Campus clock to the last date the horizon reaches and is derived from the horizon configuration; a date outside the range is refused by the server — 400 naming the allowed range, never clamped — and absent from the picker (ADR-0022).
- [ ] Every seeded Room appears, Restricted rooms included and never hidden, with its name, building, Capacity and Equipment; each Restricted room is marked "staff only"; Equipment is printed exactly as stored; Capacity and Equipment decide nothing (ADR-0012, ADR-0018, ADR-0009).
- [ ] Each Room shows its Occupied bands for the chosen date in Campus time, derived from un-cancelled Bookings; the rest of the day is Available; no stored instant is printed raw (ADR-0007, ADR-0011).
- [ ] The `Booking` row/entity exists for the read model: id, User, Room, start, end and the `cancelled` marker column (nothing writes the marker yet) (ADR-0026).
- [ ] A Booking in progress on today's view (started earlier today, not ended) stays Occupied until its end, checked with the fixed clock (ADR-0006).
- [ ] No name, Role, user id or other identity of the User holding a Booking appears anywhere in the response; the read model carries only occupancy intervals, not the booker (ADR-0007).
- [ ] MockMvc end-to-end tests cover: all eight Rooms with three staff-only markings, a date outside the range refused, and an inserted Booking shown as Occupied with no holder identity in the page (handout: MockMvc test).

Wait: T3 AC "Booking row/entity exists ... cancelled marker column" — but T3 is blocked by T2 and may be built before T4. Fine.
Hmm: "A Booking in progress on today's view (started earlier today, not ended) stays Occupied until its end" — is that meaningful? Day view shows whole-day bands anyway. But ADR-0006's "in-progress not treated as free" is shown by keeping band Occupied. Add fixed clock test: save booking 09:00–11:00 today, clock 10:00, page shows 09:00–11:00 Occupied, not Available. Good.

Also dropped the ADR-0022 "started before today" impossibility. I'll note in the reply below the tickets:
"One inconsistency found in a surviving ADR: ADR-0022 contains 'A Booking that started before today and is still running stays Occupied on today's view until its end', but ADR-0004 makes a Booking crossing midnight unexpressible. T3 covers the possible case (in progress today). ADR-0022 is not touched; tell me if you want a clarification ADR for that sentence." Good—flag as a fact/question for later maybe. The user can ignore or answer.

T4 (#19):
Title: "Book a slot from the day view"
Body:
```
The Current User picks a Room on the day view and enters a date, a start and an end; the
app validates the request, records the Booking and confirms what the User now holds. Other
Users see the slot as Occupied. Both ends must sit on the 30-minute grid; a Booking carries
one date and cannot cross midnight; duration is computed from start and end, never an input,
and must lie within the configured Duration limit (30 minutes to 4 hours, the same for
every Room); the start must be strictly in the future on the Campus clock and within the
configured Booking horizon (30 days). All limits are configuration. This ticket does not
yet refuse a Double booking (next ticket) or apply the restricted-room rule (later ticket).
```
AC:
- [ ] The booking form is on the day view — Room, date, start, end; no search form in between (ADR-0012).
- [ ] Plain JUnit tests of the rules with the clock fixed and `Africa/Casablanca` pinned cover: off-grid start or end refused; 30-minute and 4-hour Bookings accepted and lengths just outside refused; start at "now" or in the past refused; start on the last horizon date accepted and one day beyond refused; an interval ending after midnight refused (ADR-0004, ADR-0005, ADR-0006, ADR-0011, ADR-0017).
- [ ] The Duration limit (minimum 30 minutes, equal to the grid step; maximum 4 hours) and the Booking horizon (30 days) are configuration values shared by every Room; the Campus timezone is configured as `Africa/Casablanca`; tests read configured values rather than hardcoding them (ADR-0005, ADR-0006, ADR-0011, ADR-0017).
- [ ] Duration is calculated from start and end and is never accepted as input (ADR-0004).
- [ ] A valid request stores the Booking for the Current User and Room and confirms what the User now holds (Room, date, start and end in Campus time); the slot then shows as Occupied on the day view (ADR-0007, ADR-0012).
- [ ] A refused request re-renders the day view with the date and times intact and a distinct field-validation message, and stores nothing.
- [ ] Bookings store absolute instants (`TIMESTAMP WITH TIME ZONE` in H2) and the Booking's date is derived in the Campus timezone (ADR-0011, ADR-0017).
- [ ] Field-validation refusals are distinct from the restricted-room refusal and from the Double booking refusal.
- [ ] MockMvc end-to-end tests cover: a successful booking with confirmation and the slot appearing Occupied, an off-grid request refused, a past start refused, and a date beyond the horizon refused (handout: MockMvc test).
- [ ] The app never adjusts the requested interval on the User's behalf and never books a nearest free interval (ADR-0012).
- [ ] If this outgrows one agent session, split it by coverage — same-day booking on the grid first, then the policy limits — each slice with the page and its MockMvc test; never "rules only" and "page only".

T5 (#20):
Title: "Double booking refused, under the Room row lock"
Body:
```
A Double booking — two Bookings on the same Room whose intervals overlap (each starts
before the other ends) — is refused. The refusal names the interval that occupies the
Room, re-renders the form with the requested date and times intact and that Room's
Occupied bands beside it. A Booking that starts exactly as another ends is accepted, with
no buffer, and the rule has no exception for any Role. Cancelled bookings do not block a
new Booking. H2 has no exclusion constraint, so the rule is enforced once, inside a
per-Room serialized transaction: the creation transaction locks the Room row
(`SELECT ... FOR UPDATE`), checks for an overlapping un-cancelled Booking, then inserts
(ADR-0026). Tests are written in the order below.
```
AC:
- [ ] First: plain JUnit tests of the overlap predicate — intervals overlap when each starts before the other ends; a Booking starting exactly as another ends does not overlap; a Cancelled booking is ignored (ADR-0026).
- [ ] Second: a MockMvc end-to-end test — an overlapping request on the same Room is refused with a message naming the occupying interval, the form comes back with the requested date and times intact and that Room's Occupied bands beside it, and the message is distinct from field validation and from the restricted-room refusal (ADR-0012, ADR-0026).
- [ ] Third: a deterministic concurrency test — two requests race for overlapping intervals on the same Room; exactly one Booking is stored and the other is refused. The test is red against a check-only implementation and green with the Room row lock, and it demonstrates the lock actually working on H2 2.5.252 rather than assuming it. If it cannot be made deterministic and reliable, stop and report instead of keeping a flaky test (ADR-0026).
- [ ] Creation runs in one transaction that takes the Room row write lock (Spring Data JPA `@Lock(PESSIMISTIC_WRITE)` → `SELECT ... FOR UPDATE`), then queries the Room's un-cancelled overlapping Bookings, then inserts (ADR-0026).
- [ ] A Booking starting exactly as another ends on the same Room is accepted; no buffer is required (ADR-0026).
- [ ] A Booking whose `cancelled` marker is set does not block a new overlapping Booking — proven by persisting a cancelled row directly, since there is no cancellation screen yet (ADR-0026).
- [ ] The rule applies on every creation path; a User's Bookings in other Rooms are not checked — Personal overlap is out of scope (ADR-0027).
- [ ] The app never adjusts the requested interval, never books the nearest free interval and never suggests free gaps; every retry is a new, explicit request (ADR-0012).
- [ ] After a refusal, a new request for a free interval stores exactly the interval requested.

T6 (#21):
Title: "Restricted rooms follow the Role"
Body:
```
The restricted-room rule: a Student attempting to book a Restricted room is refused with a
message naming the restriction, distinguishable from field validation and from the Double
booking refusal, and the requested date and times stay in the form. A Staff member books
the same Room without ceremony. A Restricted room stays visible in the day view, marked
staff only, to every Current User. Capacity and Equipment never decide who may book; only
the restricted flag and the Current User's Role are consulted (ADR-0024, ADR-0012,
ADR-0009).
```
AC:
- [ ] A Student's booking request for a Restricted room is refused with a message naming the restriction; the requested date and times stay in the form (ADR-0024, ADR-0012).
- [ ] The restricted-room refusal is distinct from field validation and from the Double booking refusal (ADR-0024, ADR-0026).
- [ ] A Staff member can book a Restricted room through the same form (ADR-0024).
- [ ] The rule is a Role check on the Current User with no exception: no request lets a Student book a Restricted room (ADR-0024).
- [ ] Capacity and Equipment are never consulted; only the `restricted` flag is read (ADR-0009, ADR-0018).
- [ ] A Restricted room remains visible in the day view, marked staff only, to every Current User (ADR-0012).
- [ ] Plain JUnit tests cover the decision for Student versus Staff on a Restricted and on a non-Restricted Room (handout: business rules as plain JUnit tests).
- [ ] MockMvc end-to-end tests cover: Student refused on a Restricted room with the restriction named, Staff allowed on the same Room, Student allowed on a non-Restricted Room (handout: MockMvc test).

T7 (#22):
Title: "My Bookings, and cancelling my own"
Body:
```
One screen lists the Current User's own Bookings, split into upcoming and past. The
booker can cancel their own Booking at any moment before its scheduled end — including
after it has started — and the released interval becomes Available to everyone else.
Cancellation writes the cancelled marker on the existing row and never deletes it; the
row keeps its original interval. Past Bookings stay visible, and a Cancelled booking is
marked differently from one that ended normally. No Staff member can cancel, edit or
reassign another User's Booking (ADR-0008).
```
AC:
- [ ] One screen lists the Current User's Bookings split into an upcoming group and a past group (ADR-0008).
- [ ] The cancel action appears only on the upcoming group (ADR-0008).
- [ ] The booker can cancel their own Booking at any moment before its scheduled end, including after the start, checked with the fixed clock (ADR-0008).
- [ ] Cancellation sets the `cancelled` marker on the existing row; the row is not deleted and keeps its original interval (ADR-0008).
- [ ] A Cancelled booking stops occupying its Room: the released interval shows as Available on the day view and a new Booking for that interval is accepted (ADR-0008, ADR-0026).
- [ ] A Cancelled booking cannot be cancelled again.
- [ ] An Ended booking is an un-cancelled Booking whose end has passed; no stored transition decides it; it is final and cannot be cancelled (ADR-0008).
- [ ] The past group shows a Cancelled booking differently from one that ended normally (ADR-0008).
- [ ] Past Bookings are never hidden; the User sees the full details of their own Bookings, and only their own (ADR-0007, ADR-0008).
- [ ] No Staff member — no other User — can cancel, edit or reassign another User's Booking; such a cancel request is refused and no action is offered (ADR-0008).
- [ ] Plain JUnit tests cover the time logic (cancel before end, after start, ended final); MockMvc end-to-end tests cover the list, cancelling, the released interval showing Available and being booked by someone else, and another User's cancel request refused (handout: MockMvc test).

Hmm—"another User's cancel request refused": anonymous? There's no anonymous; another Current User (a Student picking someone else's booking). Fine.

Also T7 wording "My Bookings" title matches old #12 title "My Bookings, and cancelling my own" good.

I should also mention: after approval, creation commands: `gh issue create` for T1–T7 → #16–#22 (in order so blocked-by numbers resolve), `--add-sub-issue 1`, labels, blocked-by edges; then close #3–#13, #14 with pointer comments (old list: #3,4,5,6,11,13 closed as superseded/dropped; #7,8,9,10,12,14 closed as replaced by #16–#22); update #1 body with new spec; write product-spec.md. State next steps, but not run anything.

Mapping old→new for pointer comments:
- #3 (Bootstrap admin...) superseded by ADR-0024, no replacement.
- #4 Self-registration... superseded by 0024.
- #5 dead Activation link... superseded by 0024.
- #6 Administrator user list... superseded by 0024.
- #13 Administrator role change... superseded by 0024.
- #11 Personal overlap... dropped by 0027.
- #7 Day view → T3 #18.
- #8 Book a Room → T4 #19.
- #9 Restricted rooms → T6 #21.
- #10 Double booking → T5 #20.
- #12 My Bookings → T7 #22.
- #14 visual/accessibility pass → dropped (no replacement), 0027/out-of-scope.
- #2 closed stays.
- #1 body updated.

Also mention #15 is a PR, not issue.

Also "Ticket texts" need to mention which is T-number. I'll label "T1 → proposed issue #16".

Length: long. Let's write.

Double check requirement: "Show me the full ticket texts before any gh command." and "nothing touches gh until I approve each". So final line: "Review T1–T7; say approve or give edits. No gh call has been made."

I should use code blocks for bodies. Let me not include triple backticks inside bodies. Avoid backticks conflicts by using fenced ```` (four backticks) since bodies contain single backticks. Use four-backtick fences.

Let me compose the final answer, with the carry-forward list first (short), the ADR files done, the ADR-0022 note, then ticket texts.

ADRs 0024–0027 are written, the 12 superseded ADRs carry their `Superseded by` line directly under the title, and the 4 clarified ADRs carry their one-line `Clarified by` header — no other word in any existing ADR was touched.

**What each new ADR takes over** (also recorded in a "What it takes over from superseded ADRs" section inside each):

- **ADR-0024** ← 0001: one Role per User; Student may book non-restricted Rooms, Staff may book any Room including Restricted; restricted refusal names the restriction and is distinguishable from field validation and Double booking; the Room stays visible marked staff only; authorisation is a Role check, never a check against a particular User; booking code receives an identified User; ownership fixed at creation. ← 0014: roster is fixed seed data, no admin screen, User rows never deleted, a Role change never rewrites Bookings. ← 0016, 0019, 0020: **nothing** (no email, no activation, no bootstrap credential). The timezone startup check (0011, 0017) is unaffected.
- **ADR-0025** ← 0002: Spring Data JPA remains the persistence approach; schema and seed live in the source tree; no credential in the source tree. ← 0003: tests run on the same engine as the app; isolated data per run; `./mvnw verify` gates every commit. ← 0023: one version pinned in one place (Spring Boot BOM), shared by app and tests.
- **ADR-0026** ← 0010: overlap definition, later request refused, no Role exception, touching allowed with no buffer, Cancelled frees the Room, refusal names the occupying interval, distinct message, form keeps inputs with Occupied bands beside it, never adjusts or suggests.
- **ADR-0027** ← 0013: many non-overlapping Bookings per day in different Rooms, touching allowed, no Role exception; the double-submit/two-tabs worry now lives solely in the Double booking lock. ← 0015: the out-of-scope items that still apply; anonymous browsing restated as always-having-a-Current-User. ← 0021: no credential recovery, and no credential exists to recover.

**One inconsistency found and left alone:** ADR-0022 says "a Booking that started before today and is still running stays Occupied on today's view until its end", but ADR-0004 makes a cross-midnight Booking unexpressible. T3 tests the possible case (a Booking in progress today). Say if you want a clarification ADR for that sentence later.

---

## Ticket texts for approval

Proposed numbers on creation: T1=#16 … T7=#22, each a sub-issue of #1, each body opening with `## Parent` and a `Blocked by` line beside the native edge. No `gh` command has been run.

### T1 → #16 — Migrate to embedded in-memory H2 and keep the Room catalogue page green
Label `ready-for-agent`; no blockers.

````markdown
## Parent

Product specification: campus room booking (#1)

**Blocked by:** none

## What to build

Replace PostgreSQL 17, Docker Compose and Testcontainers with an embedded in-memory H2
database: `jdbc:h2:mem:booking` from `application.properties`, the H2 version that
Spring Boot 4.2.0 manages (2.5.252 today, never typed into the project), and the tests on
the same engine. The Room catalogue page keeps working unchanged: the eight seeded Rooms
with the same building, Capacity, Equipment and three staff-only markings. This ticket
closes the "Known gap" recorded in `docs/instructor-constraints.md` (ADR-0025).

## Acceptance criteria

- [ ] H2 is the only database: `spring-boot-starter-data-jpa` persists to `jdbc:h2:mem:booking` configured in `application.properties`; the PostgreSQL driver, both Testcontainers dependencies, `compose.yaml` and `src/test/java/edu/campus/booking/PostgresImage.java` are removed; no Docker daemon is needed to start the app or run the tests (ADR-0025).
- [ ] No H2 version is declared in `pom.xml`; the version comes from Spring Boot 4.2.0 (2.5.252 today), so the app and the tests share it (ADR-0025).
- [ ] `schema.sql` and `data.sql` are valid H2 2.5.252 SQL: `schema.sql` creates the tables, `data.sql` inserts the eight Rooms of ADR-0018 with plain `INSERT` statements, no PostgreSQL-only type or syntax remains, and `spring.jpa.hibernate.ddl-auto=validate` passes on H2 (ADR-0025).
- [ ] Starting the app needs no `.env` file and no database credential; the `DB_*` entries are removed from `.env.example` (delete the file if nothing remains) (ADR-0025).
- [ ] `./mvnw verify` passes with no Docker daemon; the `docker info` step is removed from `.github/workflows/ci.yml` (ADR-0025).
- [ ] The existing `RoomCatalogueHttpTest` assertions stay exactly as they are — status 200, the same eight Rooms with the same name/building/Capacity/Equipment checks, the same count of three staff-only markings — and the test becomes a MockMvc end-to-end test: `@SpringBootTest` + `@AutoConfigureMockMvc` with `MockMvc`, replacing `webEnvironment = RANDOM_PORT` and the `java.net.http.HttpClient` (handout: every ticket has at least one MockMvc end-to-end test).
- [ ] `BookingApplicationTests.contextLoads` stays green without Testcontainers.
- [ ] Every test context opens its own fresh in-memory database (a unique `jdbc:h2:mem:` name per context), so plain seed `INSERT`s never collide between contexts and no test sees another test's rows (ADR-0025).
- [ ] The server port remains 8083 (accepted by the instructor); `spring.jpa.open-in-view=false` is unchanged.
- [ ] The "Known gap" section is removed from `docs/instructor-constraints.md`, as that file requires once the migration is merged.
````

### T2 → #17 — User switcher and seeded Users
Label `ready-for-agent`; blocked by #16.

````markdown
## Parent

Product specification: campus room booking (#1)

**Blocked by:** #16

## What to build

The app knows who is using it through a simple User switcher, with no accounts and no
credentials. A User has a name and exactly one Role: `STUDENT` or `STAFF`. The seed holds
three Students and one Staff in a fixed seed order. Every page carries the switcher in
its header: it shows the Current User's name and Role and lists every seeded User;
choosing one stores the choice in the HTTP session. Until a choice is made, the Current
User is the first Student in the seed order. There is no email, password, sign-in,
activation, Administrator or Spring Security (ADR-0024). The identity boundary supplies
the Current User to the rest of the app.

## Acceptance criteria

- [ ] `User` has an id, a unique name and exactly one `Role` (`STUDENT` or `STAFF`); the table has no email, password or activation column (ADR-0024).
- [ ] The seed inserts three Students and one Staff in a fixed seed order, identical in every environment and every test (ADR-0024).
- [ ] Every rendered page shows the Current User's name and Role and a switcher listing all seeded Users (ADR-0024).
- [ ] Picking a User sets the Current User for later requests in the same session and the header shows the new choice; another session is unaffected (ADR-0024).
- [ ] A switch request naming an unknown User is refused and leaves the Current User unchanged.
- [ ] With no choice in the session, every request is attributed to the first Student in seed order (ADR-0024).
- [ ] No Spring Security dependency, sign-in form, password field, registration or activation route exists anywhere (ADR-0024).
- [ ] No screen creates, edits, deletes or changes the Role of a User (ADR-0024).
- [ ] A MockMvc end-to-end test proves the default Current User is the first Student, switching to the Staff User changes the Current User, and switching back works (handout: MockMvc end-to-end test).
- [ ] Authorisation decisions read the Role of the Current User, never a check against a particular User (ADR-0024).
````

### T3 → #18 — The day view: rooms and free slots
Label `ready-for-agent`; blocked by #17.

````markdown
## Parent

Product specification: campus room booking (#1)

**Blocked by:** #17

## What to build

The home screen becomes the day view for the Current User: one date, every Room, and
each Room's Occupied and Available intervals for that day. The date range runs from today
on the Campus clock to the last date the Booking horizon reaches, derived from
configuration. Every Room shows its name, building, Capacity, Equipment (printed exactly
as stored) and a staff-only marking when it is a Restricted room; no Room is hidden.
Bookings appear only as Occupied bands; nothing identifies the User holding one. This
ticket delivers the read model and the page; creating a Booking arrives in the next
ticket.

## Acceptance criteria

- [ ] The day view takes one date, default today on the Campus clock in `Africa/Casablanca`; the Campus timezone and the Booking horizon (30 days) are configuration values (ADR-0011, ADR-0017, ADR-0006).
- [ ] The selectable range runs from today on the Campus clock to the last date the horizon reaches and is derived from the horizon configuration; a date outside the range is refused by the server — 400 naming the allowed range, never clamped — and absent from the picker (ADR-0022).
- [ ] Every seeded Room appears, Restricted rooms included and never hidden, with its name, building, Capacity and Equipment; each Restricted room is marked "staff only"; Equipment is printed exactly as stored; Capacity and Equipment decide nothing (ADR-0012, ADR-0018, ADR-0009).
- [ ] Each Room shows its Occupied bands for the chosen date in Campus time, derived from un-cancelled Bookings; the rest of the day is Available; no stored instant is printed raw (ADR-0007, ADR-0011).
- [ ] The `Booking` row/entity exists for the read model: id, User, Room, start, end and the `cancelled` marker column (nothing writes the marker yet) (ADR-0026).
- [ ] A Booking in progress on today's view stays Occupied until its end, checked with the clock fixed in the test (ADR-0006).
- [ ] No name, Role, user id or other identity of the User holding a Booking appears anywhere in the response; the read model carries only occupancy intervals, not the booker (ADR-0007).
- [ ] MockMvc end-to-end tests cover: all eight Rooms with three staff-only markings, a date outside the range refused, and an inserted Booking shown as Occupied with no holder identity in the page (handout: MockMvc end-to-end test).
````

### T4 → #19 — Book a slot from the day view
Label `ready-for-agent`; blocked by #18.

````markdown
## Parent

Product specification: campus room booking (#1)

**Blocked by:** #18

## What to build

The Current User picks a Room on the day view and enters a date, a start and an end; the
app validates the request, records the Booking and confirms what the User now holds.
Other Users see the slot as Occupied. Both ends must sit on the 30-minute grid; a Booking
carries one date and cannot cross midnight; duration is computed from start and end,
never an input, and must lie within the configured Duration limit (30 minutes to 4 hours,
the same for every Room); the start must be strictly in the future on the Campus clock
and within the configured Booking horizon (30 days). All limits are configuration. This
ticket does not yet refuse a Double booking (next ticket) or apply the restricted-room
rule (later ticket).

## Acceptance criteria

- [ ] The booking form is on the day view — Room, date, start and end; no search form in between (ADR-0012).
- [ ] Plain JUnit tests of the rules, with the clock fixed and `Africa/Casablanca` pinned, cover: an off-grid start or end refused; 30-minute and 4-hour Bookings accepted with lengths just outside refused; a start at "now" or in the past refused; a start on the last horizon date accepted and one day beyond refused; an interval ending after midnight refused (ADR-0004, ADR-0005, ADR-0006, ADR-0011, ADR-0017).
- [ ] The Duration limit (minimum 30 minutes, equal to the grid step; maximum 4 hours) and the Booking horizon (30 days) are configuration values shared by every Room; the Campus timezone is configured as `Africa/Casablanca`; tests read the configured values rather than hardcoding them (ADR-0005, ADR-0006, ADR-0011, ADR-0017).
- [ ] Duration is calculated from start and end and is never accepted as input (ADR-0004).
- [ ] A valid request stores the Booking for the Current User and Room and confirms what the User now holds (Room, date, start and end in Campus time); the slot then shows as Occupied on the day view (ADR-0007, ADR-0012).
- [ ] A refused request re-renders the day view with the date and times intact and a distinct field-validation message, and stores nothing.
- [ ] Bookings store absolute instants (`TIMESTAMP WITH TIME ZONE` in H2) and the Booking's date is derived in the Campus timezone (ADR-0011, ADR-0017).
- [ ] Field-validation refusals are distinct from the restricted-room refusal and from the Double booking refusal.
- [ ] MockMvc end-to-end tests cover: a successful booking with confirmation and the slot appearing Occupied, an off-grid request refused, a past start refused, and a date beyond the horizon refused (handout: MockMvc end-to-end test).
- [ ] The app never adjusts the requested interval on the User's behalf and never books the nearest free interval (ADR-0012).
- [ ] If this outgrows one agent session, split it by coverage — same-day booking on the grid first, then the policy limits — each slice with the page and its MockMvc test; never `rules only` and `page only`.
````

### T5 → #20 — Double booking refused, under the Room row lock
Label `ready-for-agent`; blocked by #19.

````markdown
## Parent

Product specification: campus room booking (#1)

**Blocked by:** #19

## What to build

A Double booking — two Bookings on the same Room whose intervals overlap, each starting
before the other ends — is refused. The refusal names the interval that occupies the
Room and re-renders the form with the requested date and times intact and that Room's
Occupied bands beside it. A Booking that starts exactly as another ends is accepted, with
no buffer, and the rule has no exception for any Role. Cancelled bookings do not block a
new Booking. H2 has no exclusion constraint, so the rule is enforced once, inside a
per-Room serialized transaction: the creation transaction locks the Room row
(`SELECT ... FOR UPDATE`), checks for an overlapping un-cancelled Booking, then inserts
(ADR-0026). The tests are written in the order below.

## Acceptance criteria

- [ ] First: plain JUnit tests of the overlap predicate — two intervals overlap when each starts before the other ends; a Booking starting exactly as another ends does not overlap; a Cancelled booking is ignored by the predicate (ADR-0026).
- [ ] Second: a MockMvc end-to-end test — an overlapping request on the same Room is refused with a message naming the interval that occupies the Room, the form comes back with the requested date and times intact and that Room's Occupied bands beside it, and the message is distinct from field validation and from the restricted-room refusal (ADR-0012, ADR-0026).
- [ ] Third: a deterministic concurrency test — two requests race for overlapping intervals on the same Room; exactly one Booking is stored and the other is refused. The test is red against a check-only implementation and green with the Room row lock, and it shows the lock actually working on H2 2.5.252 rather than assuming it. If it cannot be made deterministic and reliable, stop and report instead of keeping a flaky test (ADR-0026).
- [ ] Creation runs in one transaction that takes the Room row write lock (Spring Data JPA `@Lock(PESSIMISTIC_WRITE)` → `SELECT ... FOR UPDATE`), then queries the Room's un-cancelled overlapping Bookings, then inserts (ADR-0026).
- [ ] A Booking starting exactly as another ends on the same Room is accepted; no buffer is required (ADR-0026).
- [ ] A Booking whose `cancelled` marker is set does not block a new overlapping Booking — proven by persisting a cancelled row directly, since no cancellation screen exists yet (ADR-0026).
- [ ] The rule applies on every creation path; a User's Bookings in other Rooms are not checked — Personal overlap is out of scope (ADR-0027).
- [ ] The app never adjusts the requested interval, never books the nearest free interval and never suggests free gaps; every retry is a new, explicit request (ADR-0012).
- [ ] After a refusal, a new request for a free interval stores exactly the interval requested.
````

### T6 → #21 — Restricted rooms follow the Role
Label `ready-for-agent`; blocked by #17 and #19.

````markdown
## Parent

Product specification: campus room booking (#1)

**Blocked by:** #17, #19

## What to build

The restricted-room rule: a Student attempting to book a Restricted room is refused with a
message naming the restriction, distinguishable from field validation and from the Double
booking refusal, and the requested date and times stay in the form. A Staff member books
the same Room without ceremony. A Restricted room stays visible in the day view, marked
staff only, to every Current User. Capacity and Equipment never decide who may book; only
the `restricted` flag and the Current User's Role are consulted (ADR-0024, ADR-0012,
ADR-0009).

## Acceptance criteria

- [ ] A Student's booking request for a Restricted room is refused with a message naming the restriction; the requested date and times stay in the form (ADR-0024, ADR-0012).
- [ ] The restricted-room refusal is distinct from field validation and from the Double booking refusal (ADR-0024, ADR-0026).
- [ ] A Staff member can book a Restricted room through the same form (ADR-0024).
- [ ] The rule is a Role check on the Current User with no exception: no request lets a Student book a Restricted room (ADR-0024).
- [ ] Capacity and Equipment are never consulted; only the `restricted` flag is read (ADR-0009, ADR-0018).
- [ ] A Restricted room remains visible in the day view, marked staff only, to every Current User (ADR-0012).
- [ ] Plain JUnit tests cover the decision for Student versus Staff on a Restricted and on a non-Restricted Room (handout: business rules as plain JUnit tests).
- [ ] MockMvc end-to-end tests cover: Student refused on a Restricted room with the restriction named, Staff allowed on the same Room, Student allowed on a non-Restricted Room (handout: MockMvc end-to-end test).
````

### T7 → #22 — My Bookings, and cancelling my own
Label `ready-for-agent`; blocked by #20.

````markdown
## Parent

Product specification: campus room booking (#1)

**Blocked by:** #20

## What to build

One screen lists the Current User's own Bookings, split into upcoming and past. The
booker can cancel their own Booking at any moment before its scheduled end, including
after it has started, and the released interval becomes Available to everyone else.
Cancellation writes the `cancelled` marker on the existing row and never deletes it; the
row keeps its original interval. Past Bookings stay visible, and a Cancelled booking is
marked differently from one that ended normally. No Staff member can cancel, edit or
reassign another User's Booking (ADR-0008).

## Acceptance criteria

- [ ] One screen lists the Current User's Bookings, split into an upcoming group and a past group (ADR-0008).
- [ ] The cancel action appears only on the upcoming group (ADR-0008).
- [ ] The booker can cancel their own Booking at any moment before its scheduled end, including after the start, checked with the clock fixed in the test (ADR-0008).
- [ ] Cancellation sets the `cancelled` marker on the existing row; the row is not deleted and keeps its original interval (ADR-0008).
- [ ] A Cancelled booking stops occupying its Room: the released interval shows as Available on the day view and a new Booking for that interval is accepted (ADR-0008, ADR-0026).
- [ ] A Cancelled booking cannot be cancelled again.
- [ ] An Ended booking is an un-cancelled Booking whose end has passed; no stored transition decides it; it is final and cannot be cancelled (ADR-0008).
- [ ] The past group shows a Cancelled booking differently from one that ended normally (ADR-0008).
- [ ] Past Bookings are never hidden; the Current User sees the full details of their own Bookings, and only their own (ADR-0007, ADR-0008).
- [ ] No Staff member — no other User — can cancel, edit or reassign another User's Booking; such a cancel request is refused and no such action is offered (ADR-0008).
- [ ] Plain JUnit tests cover the time logic (cancel before end, after start, ended final); MockMvc end-to-end tests cover the list, cancelling, the released interval showing Available and being booked by another User, and another User's cancel request refused (handout: MockMvc end-to-end test).
````

**On approval, in this order:** create #16–#22 (so the `Blocked by` numbers resolve), make each a sub-issue of #1, add `ready-for-agent`, set the native `--blocked-by` edges (#18←#17→…), then close #3–#6, #11, #13, #14 with the pointer comments and #7–#10, #12 with their replacement numbers; rewrite `docs/product-spec.md` and #1's body from the settled decisions; and update `docs/instructor-constraints.md` only inside T1's build, not now. Approve T1–T7 (all at once or one by one) and tell me which to create.

---

## User

Approve T1 to T7 with these corrections, applied before anything is created:
1. Move the criterion "Bookings store absolute instants (TIMESTAMP WITH TIME ZONE
   in H2)..." from T4 to T3, since T3 creates the Booking table.
2. Remove from T4 the criterion saying field-validation refusals are distinct
   from the restricted-room and Double booking refusals (those do not exist yet).
3. T6 is also blocked by #20. Add to T6: a Student booking a Restricted room that
   is also occupied gets the restricted-room refusal, and the response does not
   name the occupying interval. State the refusal order in T6: field validation,
   then restricted room, then Double booking. Check ADR-0024 and ADR-0026 first
   and tell me if they already fix an order.
4. Add to T1: README.md run instructions are updated (no Docker, no .env file).
5. Issue and PR numbers share one counter. Create the issues before any PR is
   opened, read back the real numbers after creation, and fix every
   "Blocked by" line and native edge if they differ from #16 to #22.
If the installed gh is older than 2.94, use the fallbacks in
docs/agents/issue-tracker.md. Do not rewrite docs/product-spec.md or #1's body
yet: I want to review that text first.
Create the issues and close the old ones in the order you described, then show me
the resulting `gh issue list --state all`. 

---

## Assistant

_Thinking:_

Lots to do. First, check ADR-0024 and ADR-0026 for whether they fix a refusal order (correction 3: "State the refusal order in T6: field validation, then restricted room, then Double booking. Check ADR-0024 and ADR-0026 first and tell me if they already fix an order.").

Let me check what ADR-0024 and 0026 say. In my written 0024: "A Student attempting to book a Restricted room is refused with a message naming the restriction, distinguishable from field validation and from the Double booking refusal". No order fixed. ADR-0026: "A refusal names the interval... distinct message from field validation and restricted-room refusal. ... checking overlap ... " Does 0026 imply order? It describes creation transaction taking lock on Room row then queries overlapping then inserts. Hmm — does the lock happen before or after restriction check? Not stated. Existing ADR-0012/0010? Let me check other ADRs: ADR-0010 considered options no order. ADR-0012 says "a booking attempt by a student is refused with a message that names the reason." No ordering.

So neither 0024 nor 0026 fixes an order. Do I need to update ADR-0024/0026 to state the order? The user says "State the refusal order in T6: field validation, then restricted room, then Double booking. Check ADR-0024 and ADR-0026 first and tell me if they already fix an order." Since the user is deciding the order now (via T6), this is a decision that should be recorded in an ADR ideally. They said state it in T6; check ADRs and tell if they already fix an order. If they don't, maybe I should add it to an ADR? The user's correction says "State the refusal order in T6". They also said "Check ADR-0024 and ADR-0026 first and tell me if they already fix an order." So I tell them: neither fixes an order. Do they expect me to edit ADRs? Hmm — "Write an ADR for each decision." The refusal order is a decision. It touches 0024 (restriction) and 0026 (double booking). We could add a sentence to 0024 and 0026? The user's earlier rule: superseded ADRs never edited; new ones we just wrote can be amended? We wrote 0024–0027 ourselves. Adding the order to them would be clean since they're not "existing/superseded". But the user said "State the refusal order in T6". They explicitly instructed to check ADRs first and tell them if they already fix an order. Likely they want: if not fixed, add a sentence in the ADRs too? Ambiguous. Let me be careful: maybe just tell them in reply and add to T6 only, and note that if they want the order recorded in an ADR I can add one sentence to 0024/0026. Or proactively add to 0024/0026 since those are ours and the decision belongs there? Editing 0024/0026 (not superseded ADRs) is fine and traceable. But careful: they may consider that "changing decisions" without approval. The order is their decision, so recording it is implementing it. I think adding a sentence to ADR-0024 and ADR-0026 (as our own new ADRs) is reasonable. Hmm, but they said "Check ADR-0024 and ADR-0026 first and tell me if they already fix an order." That phrasing implies: if they already fix it, T6 just references; if they don't, decide/write it in T6 (and maybe record). Let me do: check, report neither fixes an order, add the order to T6, and also add the ordering sentence to ADR-0024 and ADR-0026? Minimal footprint: I'd add a brief sentence to both ADRs noting sequence. Actually the ordering also involves field validation; 0024/0026 don't cover field validation. The cleanest place: state the order in both ADRs? Hmm. Let me think what user would want: They asked me to "State the refusal order in T6". They didn't explicitly ask to change ADRs. I'll state it in T6 and in my reply report that neither ADR fixes an order, and ask whether they want a sentence added (or just do it?). Since they gave the decision (field validation → restricted → double booking), writing it into the relevant ADRs is probably appropriate since the record of decisions is ADRs; but the user explicitly said "State the refusal order in T6", the ticket. I'll do T6, and mention in my final reply the order isn't in 0024/0026 and offer to add it. Hmm, but they may view that as not following "write an ADR for each decision". Risk small either way. I think adding a single sentence to 0024 and 0026 is faithful: the restriction check comes after field validation and before the double-booking check; the double-booking check comes after field validation and the restricted-room check. Let me add that to both ADRs, as they're new ADRs we authored in this session (not superseded, not frozen). I'll tell the user I did. Actually wait — user said "Check ADR-0024 and ADR-0026 first and tell me if they already fix an order." Then "State the refusal order in T6". If they wanted the ADR changed they'd say. But recording a decision in the ADR is the general instruction. The instruction "State the refusal order in T6" is explicit about where. Adding to ADR too is harmless and traceable. Hmm, but a reviewer (instructor) would like the order in the ADR or at least in the ticket. I'll add to both ADRs one sentence each. Wait, though: the order is a cross-rule matter; maybe better in 0026? "The request is validated first (field validation), then the restricted-room rule is checked, then this overlap check." and in 0024: "A Student's request for a Restricted room is refused after field validation and before the Double booking check (ADR-0026)." That's clear. I'll do that, and mention it.

Hmm, but risk: user may say "I told you to state it in T6, not touch ADRs". They didn't say "don't touch ADRs". They asked me to check whether ADRs fix an order. Since they don't, adding is reasonable. I'll mention it clearly in reply so they can veto. OK.

Now check gh version, repo nameWithOwner, whether sub-issues supported (gh >= 2.94). Need to check `gh --version`, `gh repo view --json nameWithOwner`, and check `gh issue create --help` for `--parent` or `--blocked-by`.

Then create issues #16..#22 with bodies including corrections:

T1 corrections:
- add AC: README.md run instructions updated (no Docker, no .env file).
- Keep other text.

T2: unchanged.

T3 corrections:
- add AC from T4: "Bookings store absolute instants (`TIMESTAMP WITH TIME ZONE` in H2) and the Booking's date is derived in the Campus timezone (ADR-0011, ADR-0017)." — move to T3.
- Remove from T4.

T4 corrections:
- remove "Field-validation refusals are distinct from the restricted-room refusal and from the Double booking refusal." criterion.
- remove the instants criterion.
- Adjust the "What to build" last sentence? T4 says "This ticket does not yet refuse a Double booking (next ticket) or apply the restricted-room rule (later ticket)." That remains fine and true (T6 now blocked by T5 as well, "later ticket" still true). Good.

T5: unchanged. (Should the instants AC removed? T5 had none.)

T6 corrections:
- Blocked by: #17, #19, #20 (i.e., T2, T4, T5 → #17, #19, #20). In text use T numbers? Use real issue numbers after creation. When drafting, use numbers mapping: T1 #16, T2 #17, T3 #18, T4 #19, T5 #20, T6 #21, T7 #22 — read back real numbers after creation and fix if differ (correction 5).
- Add AC: "A Student booking a Restricted room that is also occupied gets the restricted-room refusal, and the response does not name the occupying interval."
- Add refusal order: "The refusal order is: field validation, then restricted room, then Double booking." State in T6 "What to build" and AC.

T7: unchanged (blocked by #20).

Also update ADR-0024 and 0026 for order (decide yes).

Creating issues: Need `gh issue create --title ... --body ...`. Multi-line body from PowerShell: careful. Best: write body to temp files (in approved temp dir C:\Users\zineb\AppData\Local\Temp\opencode) and use `--body-file`. Also labels via `--label ready-for-agent`. Sub-issue: `gh issue edit 1 --add-sub-issue <number>`? Let me check gh version and help.

Also blocked-by: `gh issue edit <n> --add-blocked-by <blocker>` in gh >= 2.94; or API fallback.

Let me check tool versions/capabilities first.

Also need to close old issues in order described: "Create the issues and close the old ones in the order you described, then show me the resulting gh issue list --state all."

Order described: "create #16–#22 (so the Blocked by numbers resolve), make each a sub-issue of #1, add ready-for-agent, set the native --blocked-by edges (#18←#17→…), then close #3–#6, #11, #13, #14 with the pointer comments and #7–#10, #12 with their replacement numbers; rewrite docs/product-spec.md and #1's body from settled decisions; and update docs/instructor-constraints.md only inside T1's build, not now." But now: "Do not rewrite docs/product-spec.md or #1's body yet". So skip those today. Do creation, sub-issue, labels, blocked-by edges, closing old ones with pointer comments, then list.

Closing old ones details:
- #3, #4, #5, #6, #13: superseded by new ADR-0024; no replacement.
- #11: Personal overlap dropped (ADR-0027).
- #14: dropped (no replacement) — T8 deleted; instructor out of scope polished design.
- #7→#18, #8→#19, #9→#21, #10→#20, #12→#22.

Pointer comment text: brief, e.g.:
"Superseded by the change request realigning the project with docs/instructor-constraints.md: accounts, sign-in, activation and the Administrator role are replaced by the seeded-User switcher. See ADR-0024, ADR-0025–0027 and the rewritten product specification. No replacement ticket."
For #7 etc.: "Replaced by #18 (T3) ..." etc. For #11: "Dropped by ADR-0027; Personal overlap is out of scope." For #14: "Dropped: the realignment removes the visual and accessibility pass (out of scope per instructor constraints: polished design); ADR-0027."

Also the issue-tracker doc says: close with `gh issue comment` then `gh issue close` because "On an already-closed issue, gh issue close --comment drops the comment and still exits 0." So do separate comment then close.

Old issues being closed are open: #3–#14 except #11 etc. All open? #2 closed; #1 open. Yes.

Also, "Do not rewrite docs/product-spec.md or #1's body yet: I want to review that text first." — OK, not touching.

Let me now:
1. Check `gh --version`, repo name, help for create options `--parent`/`--blocked-by`, `--add-sub-issue`, `--add-blocked-by`.
2. Check ADRs text for order (know already; quote briefly).

Let me run gh checks.

**Tool: shell**

**Input:**
```json
{
  "command": "Write-Output \"===== gh version =====\"; gh --version; Write-Output \"===== repo =====\"; gh repo view --json nameWithOwner; Write-Output \"===== create help =====\"; gh issue create --help 2>&1 | Select-String -Pattern 'parent|blocked|label|body-file|repo' -Context 0,1; Write-Output \"===== edit help =====\"; gh issue edit --help 2>&1 | Select-String -Pattern 'sub-issue|blocked|add-label|parent' -Context 0,1"
}
```

===== gh version =====
gh version 2.96.0 (2026-07-02)
https://github.com/cli/cli/releases/tag/v2.96.0
===== repo =====
{"nameWithOwner":"zinebs-dev/campus-room-booking-software-factory"}
===== create help =====

>       --blocked-by numbers   Mark the new issue as blocked by these issue numbers or URLs
        --blocking numbers     Mark the new issue as blocking these issue numbers or URLs
>   -F, --body-file file       Read body text from file (use "-" to read from standard input)
    -e, --editor               Skip prompts and open the text editor to write the title and body in. The first line is 
the title and the remaining text is the body.
>   -l, --label name           Add labels by name
    -m, --milestone name       Add the issue to a milestone by name
>       --parent number        Add the new issue as a sub-issue of the specified parent number or URL
    -p, --project title        Add the issue to projects by title
>   -R, --repo [HOST/]OWNER/REPO   Select another repository using the [HOST/]OWNER/REPO format
  
>   $ gh issue create --label "bug,help wanted"
>   $ gh issue create --label bug --label "help wanted"
    $ gh issue create --assignee monalisa,hubot
>   $ gh issue create --template "Bug Report"
    $ gh issue create --type Bug
>   $ gh issue create --parent 100
>   $ gh issue create --parent https://github.com/cli/go-gh/issues/42
>   $ gh issue create --blocked-by 200,201 --blocking 300
  
===== edit help =====
>       --add-blocked-by number      Add 'blocked by' relationships by issue number or URL
        --add-blocking number        Add 'blocking' relationships by issue number or URL
>       --add-label name             Add labels by name
        --add-project title          Add the issue to projects by title
>       --add-sub-issue number       Add sub-issues by number or URL
    -b, --body string                Set the new body.
>       --parent number              Set the parent issue by number or URL
        --remove-assignee login      Remove assigned users by their login. Use "@me" to unassign yourself, or 
"@copilot" to unassign Copilot.
>       --remove-blocked-by number   Remove 'blocked by' relationships by issue number or URL
        --remove-blocking number     Remove 'blocking' relationships by issue number or URL
>       --remove-parent              Remove the parent issue
        --remove-project title       Remove the issue from projects by title
>       --remove-sub-issue number    Remove sub-issues by number or URL
        --remove-type                Remove the issue type from the issue
>   $ gh issue edit 23 --add-label "bug,help wanted" --remove-label "core"
    $ gh issue edit 23 --add-assignee "@me" --remove-assignee monalisa,hubot
>   $ gh issue edit 23 34 --add-label "help wanted"
    $ gh issue edit 23 --type Bug
>   $ gh issue edit 23 --parent 100
>   $ gh issue edit 23 --remove-parent
>   $ gh issue edit 100 --add-sub-issue 123,124
>   $ gh issue edit 123 --add-blocked-by 200 --add-blocking 300,301
  




---

## Assistant

_Thinking:_

gh 2.96.0, supports `--parent`, `--blocked-by`, `--add-sub-issue`, `--add-blocked-by`. Good.

Now first handle ADR ordering check. Let me re-read ADR-0024 and ADR-0026 text around refusals to confirm no order fixed. I know what I wrote; confirm via grep "validation".

- 0024: "A Student attempting to book a Restricted room is refused with a message that names the restriction, distinguishable from field validation and from the Double booking refusal, and the requested date and times stay in the form."
- 0026: "A refusal names the interval... distinct message from field validation and from the restricted-room refusal." plus "Creating a Booking runs in one transaction that first takes a write lock..." no ordering among validations.

So neither fixes an order. I'll add a sentence to each. Hmm — should I? Let me decide: yes, add to 0024 and 0026 to record the decision (since these are new ADRs authored now). Wait, careful: the order was stated by the user in correction 3: "State the refusal order in T6: field validation, then restricted room, then Double booking. Check ADR-0024 and ADR-0026 first and tell me if they already fix an order." The command is "State ... in T6". I'll do T6 as commanded, and also tell them the ADRs do not fix an order. Should I additionally change ADRs without being asked? The user said earlier "Write an ADR for each decision." This is a decision; I'd add. But they also said "Do not write any application code" not relevant. I'll add one sentence to both ADRs and report it, letting them revert if unwanted. Hmm, there's a risk they say "don't edit ADRs without asking" (they were strict about ADRs). But these aren't superseded/historical; they're the new ones we're authoring. Yet they did say "Check ADR-0024 and ADR-0026 first and tell me if they already fix an order" — implies if they don't, the order needs to be recorded... in T6 (explicit). I could leave ADRs untouched and just tell them. Safer to follow explicit instruction (state in T6) and flag "ADRs don't fix order; want me to add it there?" But then the ADR and T6 could diverge... The user is reviewing everything closely. I think the balance: add the order to T6 as told; report the check result; ask in the same final message whether they want it recorded in 0024/0026. That respects "don't touch without ask". But is it a "question" interrupting? It's fine as a short follow-up note. Hmm, but we've been told "Yes to Q7 ... with conditions" where the ADRs' text is the plan; tweaking them without approval might be . I'll not edit the ADRs; report that neither fixes an order and offer to add it. Good.

Now write ticket body files to temp dir and create issues. Let me prepare bodies with corrections and with "Blocked by" lines referring to planned numbers #16–#22. After creation, read back numbers via `gh issue list`/`gh issue view`; if numbers differ, fix.

Since issue numbers expected #16–#22 assuming no other issue/PR created in between (repo's last PR #15). The user acknowledges numbers shared counter; we verify after creation.

Let me write files into temp dir e.g. `C:\Users\zineb\AppData\Local\Temp\opencode\tickets\`. On Windows, gh --body-file path works.

Compose bodies precisely.

T1 body (with README AC added):

```
## Parent

Product specification: campus room booking (#1)

**Blocked by:** none

## What to build

Replace PostgreSQL 17, Docker Compose and Testcontainers with an embedded in-memory H2
database: `jdbc:h2:mem:booking` from `application.properties`, the H2 version that
Spring Boot 4.2.0 manages (2.5.252 today, never typed into the project), and the tests on
the same engine. The Room catalogue page keeps working unchanged: the eight seeded Rooms
with the same building, Capacity, Equipment and three staff-only markings. This ticket
closes the "Known gap" recorded in `docs/instructor-constraints.md` (ADR-0025).

## Acceptance criteria

- [ ] H2 is the only database: `spring-boot-starter-data-jpa` persists to `jdbc:h2:mem:booking` configured in `application.properties`; the PostgreSQL driver, both Testcontainers dependencies, `compose.yaml` and `src/test/java/edu/campus/booking/PostgresImage.java` are removed; no Docker daemon is needed to start the app or run the tests (ADR-0025).
- [ ] No H2 version is declared in `pom.xml`; the version comes from Spring Boot 4.2.0 (2.5.252 today), so the app and the tests share it (ADR-0025).
- [ ] `schema.sql` and `data.sql` are valid H2 2.5.252 SQL: `schema.sql` creates the tables, `data.sql` inserts the eight Rooms of ADR-0018 with plain `INSERT` statements, no PostgreSQL-only type or syntax remains, and `spring.jpa.hibernate.ddl-auto=validate` passes on H2 (ADR-0025).
- [ ] Starting the app needs no `.env` file and no database credential; the `DB_*` entries are removed from `.env.example` (delete the file if nothing remains) (ADR-0025).
- [ ] `README.md` run instructions are updated: no Docker, no `docker compose`, no `.env` file; the app starts with `./mvnw spring-boot:run` and tests run with `./mvnw verify`.
- [ ] `./mvnw verify` passes with no Docker daemon; the `docker info` step is removed from `.github/workflows/ci.yml` (ADR-0025).
- [ ] The existing `RoomCatalogueHttpTest` assertions stay exactly as they are — status 200, the same eight Rooms with the same name/building/Capacity/Equipment checks, the same count of three staff-only markings — and the test becomes a MockMvc end-to-end test: `@SpringBootTest` + `@AutoConfigureMockMvc` with `MockMvc`, replacing `webEnvironment = RANDOM_PORT` and the `java.net.http.HttpClient` (handout: every ticket has at least one MockMvc end-to-end test).
- [ ] `BookingApplicationTests.contextLoads` stays green without Testcontainers.
- [ ] Every test context opens its own fresh in-memory database (a unique `jdbc:h2:mem:` name per context), so plain seed `INSERT`s never collide between contexts and no test sees another test's rows (ADR-0025).
- [ ] The server port remains 8083 (accepted by the instructor); `spring.jpa.open-in-view=false` is unchanged.
- [ ] The "Known gap" section is removed from `docs/instructor-constraints.md`, as that file requires once the migration is merged.
```

T2 same as before.

T3 (add instants AC; keep others; maybe adjust wording "from T4"). Put AC order: add after store? Add near end before MockMvc. Body:

```
...
- [ ] Bookings store absolute instants (`TIMESTAMP WITH TIME ZONE` in H2) and the Booking's date is derived in the Campus timezone (ADR-0011, ADR-0017).
...
```

Wait T3 has both "Each Room shows its Occupied bands ... no stored instant is printed raw (ADR-0007, ADR-0011)" and new instants AC. Fine.

T4: remove the two ACs. The AC list then:
- form on day view
- plain JUnit rules
- config values
- duration derived
- valid request stores + confirms + Occupied
- refused request re-renders with date/times intact + distinct field-validation message and stores nothing
- (instants removed)
- (distinctness removed)
- MockMvc tests
- never adjusts / nearest free
- split note.

Check remaining references in T4 body: "field-validation message" remains ok. The "What to build" sentence about not yet refusing double booking/restricted stays.

T5 same.

T6 (blocked by #17, #19, #20; add order + occupied-student AC):
What to build:
```
The restricted-room rule: a Student attempting to book a Restricted room is refused with a
message naming the restriction, distinguishable from field validation and from the Double
booking refusal, and the requested date and times stay in the form. A Staff member books
the same Room without ceremony. A Restricted room stays visible in the day view, marked
staff only, to every Current User. Capacity and Equipment never decide who may book; only
the `restricted` flag and the Current User's Role are consulted (ADR-0024, ADR-0012,
ADR-0009).

Refusal order on a booking request: field validation first, then the restricted-room rule,
then the Double booking check. A Student booking a Restricted room that is also occupied
gets the restricted-room refusal, and the response never names the occupying interval.
```
AC:
- [ ] A Student's booking request for a Restricted room is refused with a message naming the restriction; the requested date and times stay in the form (ADR-0024, ADR-0012).
- [ ] The restricted-room refusal is distinct from field validation and from the Double booking refusal (ADR-0024, ADR-0026).
- [ ] The refusal order on a booking request is field validation, then restricted room, then Double booking; a request failing more than one check reports the first in that order (ADR-0024, ADR-0026).
- [ ] A Student booking a Restricted room that is also occupied gets the restricted-room refusal, and the response does not name the occupying interval (ADR-0024, ADR-0026).
- [ ] A Staff member can book a Restricted room through the same form (ADR-0024).
- [ ] The rule is a Role check on the Current User with no exception: no request lets a Student book a Restricted room (ADR-0024).
- [ ] Capacity and Equipment are never consulted; only the `restricted` flag is read (ADR-0009, ADR-0018).
- [ ] A Restricted room remains visible in the day view, marked staff only, to every Current User (ADR-0012).
- [ ] Plain JUnit tests cover the decision for Student versus Staff on a Restricted and on a non-Restricted Room (handout: business rules as plain JUnit tests).
- [ ] MockMvc end-to-end tests cover: Student refused on a Restricted room with the restriction named, Staff allowed on the same Room, Student allowed on a non-Restricted Room, and a Student refused on an occupied Restricted room with the restricted-room message and no occupying interval in the response (handout: MockMvc end-to-end test).

T7 same.

Now, "Blocked by" body line numbers: T2 #16; T3 #17; T4 #18; T5 #19; T6 #17, #19, #20; T7 #20.

Wait mapping: T1=#16, T2=#17, T3=#18, T4=#19, T5=#20, T6=#21, T7=#22. So T6 blocked by T2 (#17), T4 (#19), T5 (#20). T7 blocked by T5 (#20). T5 blocked by T4 (#19). T4 blocked by T3 (#18). T3 blocked by T2 (#17). T2 blocked by T1 (#16). Yes.

Creation command: create sequentially; use `gh issue create --title "..." --body-file file --parent 1 --label ready-for-agent` and `--blocked-by` where applicable. For T1 no blockers. This creates native sub-issue relationship + blocked-by + label at once. Then verify actual numbers. If creation gives #16... as expected fine; if not (e.g. numbering starts elsewhere), we need to fix body lines and edges. Since bodies contain numbers: T2 body "Blocked by: #16", etc. If actual numbers differ, we'd edit bodies (`gh issue edit n --body-file`) and re-set blockers.

Let's be careful: creating with `--parent 1` should add sub-issue. Does `gh issue create --parent 1` work if the repo has sub-issues enabled? The issue-tracker doc says gh 2.94+ supports `gh issue create --parent <parent>` or `gh issue edit <parent> --add-sub-issue <child>`. We'll try; if it fails, fallback.

Plan of commands:
1. Write 7 body files.
2. Create T1: `gh issue create --title "..." --body-file t1.md --parent 1 --label ready-for-agent` → capture output URL. Get number.
3. Create T2 with `--blocked-by <T1 number>` (actual number) — but body file says "#16". Since we assume; after all created, read back numbers and fix any mismatches. Alternatively create all, get numbers, then edit body if mismatch and add blockers. Using `--blocked-by` in create only if number known (previous created). T2 blocked by T1: known after T1 created. We can pass actual number dynamically.
4. Read back `gh issue list --state all --json number,title`. Verify numbers #16–#22. If mismatch, edit affected bodies and blockers.

Let me first write the files via `write` tool. Paths in temp dir. Use forward or backslashes.

Then shell script to create. Must be careful with PowerShell quoting; titles contain colons and commas; use variables and pass as single-quoted strings? Simplest: PowerShell here reading arrays. I'll write a PowerShell script file? Could execute separate commands per issue using `shell` with single-quoted params carefully (titles contain apostrophes? e.g., "My Bookings, and cancelling my own" no apostrophe; "Restricted rooms follow the Role"; "Book a slot from the day view"; "The day view: rooms and free slots"; "Double booking refused, under the Room row lock"; "User switcher and seeded Users"; "Migrate to embedded in-memory H2 and keep the Room catalogue page green". No double quotes inside. Use double-quoted PS strings for title with colon fine.

Let me write files now.

Also: the temp path: `C:\Users\zineb\AppData\Local\Temp\opencode\` is approved. I'll create subfolder `tickets`.

Body text exact with CRLF/LF doesn't matter.

Let me write each file.

Checked ADR-0024 and ADR-0026: **neither fixes a refusal order** (0024 says the restricted refusal is "distinguishable from field validation and from the Double booking refusal"; 0026 says the double-booking refusal is "distinct from field validation and from the restricted-room refusal" — no precedence). So the order is new; I'm putting it in T6 as you asked, and leaving 0024/0026 untouched (say if you want a sentence added there later).

`gh` is 2.96.0, so native `--parent`, `--blocked-by` and `--add-sub-issue` are available. Target repo `zinebs-dev/campus-room-booking-software-factory`. Writing the corrected ticket bodies now.

**Tool: write**

**Input:**
```json
{
  "content": "## Parent\n\nProduct specification: campus room booking (#1)\n\n**Blocked by:** none\n\n## What to build\n\nReplace PostgreSQL 17, Docker Compose and Testcontainers with an embedded in-memory H2\ndatabase: `jdbc:h2:mem:booking` from `application.properties`, the H2 version that\nSpring Boot 4.2.0 manages (2.5.252 today, never typed into the project), and the tests on\nthe same engine. The Room catalogue page keeps working unchanged: the eight seeded Rooms\nwith the same building, Capacity, Equipment and three staff-only markings. This ticket\ncloses the \"Known gap\" recorded in `docs/instructor-constraints.md` (ADR-0025).\n\n## Acceptance criteria\n\n- [ ] H2 is the only database: `spring-boot-starter-data-jpa` persists to `jdbc:h2:mem:booking` configured in `application.properties`; the PostgreSQL driver, both Testcontainers dependencies, `compose.yaml` and `src/test/java/edu/campus/booking/PostgresImage.java` are removed; no Docker daemon is needed to start the app or run the tests (ADR-0025).\n- [ ] No H2 version is declared in `pom.xml`; the version comes from Spring Boot 4.2.0 (2.5.252 today), so the app and the tests share it (ADR-0025).\n- [ ] `schema.sql` and `data.sql` are valid H2 2.5.252 SQL: `schema.sql` creates the tables, `data.sql` inserts the eight Rooms of ADR-0018 with plain `INSERT` statements, no PostgreSQL-only type or syntax remains, and `spring.jpa.hibernate.ddl-auto=validate` passes on H2 (ADR-0025).\n- [ ] Starting the app needs no `.env` file and no database credential; the `DB_*` entries are removed from `.env.example` (delete the file if nothing remains) (ADR-0025).\n- [ ] `README.md` run instructions are updated: no Docker, no `docker compose`, no `.env` file; the app starts with `./mvnw spring-boot:run` and the suite runs with `./mvnw verify`.\n- [ ] `./mvnw verify` passes with no Docker daemon; the `docker info` step is removed from `.github/workflows/ci.yml` (ADR-0025).\n- [ ] The existing `RoomCatalogueHttpTest` assertions stay exactly as they are — status 200, the same eight Rooms with the same name/building/Capacity/Equipment checks, the same count of three staff-only markings — and the test becomes a MockMvc end-to-end test: `@SpringBootTest` + `@AutoConfigureMockMvc` with `MockMvc`, replacing `webEnvironment = RANDOM_PORT` and the `java.net.http.HttpClient` (handout: every ticket has at least one MockMvc end-to-end test).\n- [ ] `BookingApplicationTests.contextLoads` stays green without Testcontainers.\n- [ ] Every test context opens its own fresh in-memory database (a unique `jdbc:h2:mem:` name per context), so plain seed `INSERT`s never collide between contexts and no test sees another test's rows (ADR-0025).\n- [ ] The server port remains 8083 (accepted by the instructor); `spring.jpa.open-in-view=false` is unchanged.\n- [ ] The \"Known gap\" section is removed from `docs/instructor-constraints.md`, as that file requires once the migration is merged.\n",
  "path": "C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\\t1.md"
}
```

Created file successfully: C:/Users/zineb/AppData/Local/Temp/opencode/tickets/t1.md

**Tool: write**

**Input:**
```json
{
  "content": "## Parent\n\nProduct specification: campus room booking (#1)\n\n**Blocked by:** #16\n\n## What to build\n\nThe app knows who is using it through a simple User switcher, with no accounts and no\ncredentials. A User has a name and exactly one Role: `STUDENT` or `STAFF`. The seed holds\nthree Students and one Staff in a fixed seed order. Every page carries the switcher in\nits header: it shows the Current User's name and Role and lists every seeded User;\nchoosing one stores the choice in the HTTP session. Until a choice is made, the Current\nUser is the first Student in the seed order. There is no email, password, sign-in,\nactivation, Administrator or Spring Security (ADR-0024). The identity boundary supplies\nthe Current User to the rest of the app.\n\n## Acceptance criteria\n\n- [ ] `User` has an id, a unique name and exactly one `Role` (`STUDENT` or `STAFF`); the table has no email, password or activation column (ADR-0024).\n- [ ] The seed inserts three Students and one Staff in a fixed seed order, identical in every environment and every test (ADR-0024).\n- [ ] Every rendered page shows the Current User's name and Role and a switcher listing all seeded Users (ADR-0024).\n- [ ] Picking a User sets the Current User for later requests in the same session and the header shows the new choice; another session is unaffected (ADR-0024).\n- [ ] A switch request naming an unknown User is refused and leaves the Current User unchanged.\n- [ ] With no choice in the session, every request is attributed to the first Student in seed order (ADR-0024).\n- [ ] No Spring Security dependency, sign-in form, password field, registration or activation route exists anywhere (ADR-0024).\n- [ ] No screen creates, edits, deletes or changes the Role of a User (ADR-0024).\n- [ ] A MockMvc end-to-end test proves the default Current User is the first Student, switching to the Staff User changes the Current User, and switching back works (handout: MockMvc end-to-end test).\n- [ ] Authorisation decisions read the Role of the Current User, never a check against a particular User (ADR-0024).\n",
  "path": "C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\\t2.md"
}
```

Created file successfully: C:/Users/zineb/AppData/Local/Temp/opencode/tickets/t2.md

**Tool: write**

**Input:**
```json
{
  "content": "## Parent\n\nProduct specification: campus room booking (#1)\n\n**Blocked by:** #17\n\n## What to build\n\nThe home screen becomes the day view for the Current User: one date, every Room, and\neach Room's Occupied and Available intervals for that day. The date range runs from today\non the Campus clock to the last date the Booking horizon reaches, derived from\nconfiguration. Every Room shows its name, building, Capacity, Equipment (printed exactly\nas stored) and a staff-only marking when it is a Restricted room; no Room is hidden.\nBookings appear only as Occupied bands; nothing identifies the User holding one. This\nticket delivers the read model and the page; creating a Booking arrives in the next\nticket.\n\n## Acceptance criteria\n\n- [ ] The day view takes one date, default today on the Campus clock in `Africa/Casablanca`; the Campus timezone and the Booking horizon (30 days) are configuration values (ADR-0011, ADR-0017, ADR-0006).\n- [ ] The selectable range runs from today on the Campus clock to the last date the horizon reaches and is derived from the horizon configuration; a date outside the range is refused by the server — 400 naming the allowed range, never clamped — and absent from the picker (ADR-0022).\n- [ ] Every seeded Room appears, Restricted rooms included and never hidden, with its name, building, Capacity and Equipment; each Restricted room is marked \"staff only\"; Equipment is printed exactly as stored; Capacity and Equipment decide nothing (ADR-0012, ADR-0018, ADR-0009).\n- [ ] Each Room shows its Occupied bands for the chosen date in Campus time, derived from un-cancelled Bookings; the rest of the day is Available; no stored instant is printed raw (ADR-0007, ADR-0011).\n- [ ] The `Booking` row/entity exists for the read model: id, User, Room, start, end and the `cancelled` marker column (nothing writes the marker yet) (ADR-0026).\n- [ ] Bookings store absolute instants (`TIMESTAMP WITH TIME ZONE` in H2) and the Booking's date is derived in the Campus timezone (ADR-0011, ADR-0017).\n- [ ] A Booking in progress on today's view stays Occupied until its end, checked with the clock fixed in the test (ADR-0006).\n- [ ] No name, Role, user id or other identity of the User holding a Booking appears anywhere in the response; the read model carries only occupancy intervals, not the booker (ADR-0007).\n- [ ] MockMvc end-to-end tests cover: all eight Rooms with three staff-only markings, a date outside the range refused, and an inserted Booking shown as Occupied with no holder identity in the page (handout: MockMvc end-to-end test).\n",
  "path": "C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\\t3.md"
}
```

Created file successfully: C:/Users/zineb/AppData/Local/Temp/opencode/tickets/t3.md

**Tool: write**

**Input:**
```json
{
  "content": "## Parent\n\nProduct specification: campus room booking (#1)\n\n**Blocked by:** #18\n\n## What to build\n\nThe Current User picks a Room on the day view and enters a date, a start and an end; the\napp validates the request, records the Booking and confirms what the User now holds.\nOther Users see the slot as Occupied. Both ends must sit on the 30-minute grid; a Booking\ncarries one date and cannot cross midnight; duration is computed from start and end,\nnever an input, and must lie within the configured Duration limit (30 minutes to 4 hours,\nthe same for every Room); the start must be strictly in the future on the Campus clock\nand within the configured Booking horizon (30 days). All limits are configuration. This\nticket does not yet refuse a Double booking (next ticket) or apply the restricted-room\nrule (later ticket).\n\n## Acceptance criteria\n\n- [ ] The booking form is on the day view — Room, date, start and end; no search form in between (ADR-0012).\n- [ ] Plain JUnit tests of the rules, with the clock fixed and `Africa/Casablanca` pinned, cover: an off-grid start or end refused; 30-minute and 4-hour Bookings accepted with lengths just outside refused; a start at \"now\" or in the past refused; a start on the last horizon date accepted and one day beyond refused; an interval ending after midnight refused (ADR-0004, ADR-0005, ADR-0006, ADR-0011, ADR-0017).\n- [ ] The Duration limit (minimum 30 minutes, equal to the grid step; maximum 4 hours) and the Booking horizon (30 days) are configuration values shared by every Room; the Campus timezone is configured as `Africa/Casablanca`; tests read the configured values rather than hardcoding them (ADR-0005, ADR-0006, ADR-0011, ADR-0017).\n- [ ] Duration is calculated from start and end and is never accepted as input (ADR-0004).\n- [ ] A valid request stores the Booking for the Current User and Room and confirms what the User now holds (Room, date, start and end in Campus time); the slot then shows as Occupied on the day view (ADR-0007, ADR-0012).\n- [ ] A refused request re-renders the day view with the date and times intact and a distinct field-validation message, and stores nothing.\n- [ ] MockMvc end-to-end tests cover: a successful booking with confirmation and the slot appearing Occupied, an off-grid request refused, a past start refused, and a date beyond the horizon refused (handout: MockMvc end-to-end test).\n- [ ] The app never adjusts the requested interval on the User's behalf and never books the nearest free interval (ADR-0012).\n- [ ] If this outgrows one agent session, split it by coverage — same-day booking on the grid first, then the policy limits — each slice with the page and its MockMvc test; never `rules only` and `page only`.\n",
  "path": "C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\\t4.md"
}
```

Created file successfully: C:/Users/zineb/AppData/Local/Temp/opencode/tickets/t4.md

**Tool: write**

**Input:**
```json
{
  "content": "## Parent\n\nProduct specification: campus room booking (#1)\n\n**Blocked by:** #19\n\n## What to build\n\nA Double booking — two Bookings on the same Room whose intervals overlap, each starting\nbefore the other ends — is refused. The refusal names the interval that occupies the\nRoom and re-renders the form with the requested date and times intact and that Room's\nOccupied bands beside it. A Booking that starts exactly as another ends is accepted, with\nno buffer, and the rule has no exception for any Role. Cancelled bookings do not block a\nnew Booking. H2 has no exclusion constraint, so the rule is enforced once, inside a\nper-Room serialized transaction: the creation transaction locks the Room row\n(`SELECT ... FOR UPDATE`), checks for an overlapping un-cancelled Booking, then inserts\n(ADR-0026). The tests are written in the order below.\n\n## Acceptance criteria\n\n- [ ] First: plain JUnit tests of the overlap predicate — two intervals overlap when each starts before the other ends; a Booking starting exactly as another ends does not overlap; a Cancelled booking is ignored by the predicate (ADR-0026).\n- [ ] Second: a MockMvc end-to-end test — an overlapping request on the same Room is refused with a message naming the interval that occupies the Room, the form comes back with the requested date and times intact and that Room's Occupied bands beside it, and the message is distinct from field validation and from the restricted-room refusal (ADR-0012, ADR-0026).\n- [ ] Third: a deterministic concurrency test — two requests race for overlapping intervals on the same Room; exactly one Booking is stored and the other is refused. The test is red against a check-only implementation and green with the Room row lock, and it shows the lock actually working on H2 2.5.252 rather than assuming it. If it cannot be made deterministic and reliable, stop and report instead of keeping a flaky test (ADR-0026).\n- [ ] Creation runs in one transaction that takes the Room row write lock (Spring Data JPA `@Lock(PESSIMISTIC_WRITE)` → `SELECT ... FOR UPDATE`), then queries the Room's un-cancelled overlapping Bookings, then inserts (ADR-0026).\n- [ ] A Booking starting exactly as another ends on the same Room is accepted; no buffer is required (ADR-0026).\n- [ ] A Booking whose `cancelled` marker is set does not block a new overlapping Booking — proven by persisting a cancelled row directly, since no cancellation screen exists yet (ADR-0026).\n- [ ] The rule applies on every creation path; a User's Bookings in other Rooms are not checked — Personal overlap is out of scope (ADR-0027).\n- [ ] The app never adjusts the requested interval, never books the nearest free interval and never suggests free gaps; every retry is a new, explicit request (ADR-0012).\n- [ ] After a refusal, a new request for a free interval stores exactly the interval requested.\n",
  "path": "C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\\t5.md"
}
```

Created file successfully: C:/Users/zineb/AppData/Local/Temp/opencode/tickets/t5.md

**Tool: write**

**Input:**
```json
{
  "content": "## Parent\n\nProduct specification: campus room booking (#1)\n\n**Blocked by:** #17, #19, #20\n\n## What to build\n\nThe restricted-room rule: a Student attempting to book a Restricted room is refused with a\nmessage naming the restriction, distinguishable from field validation and from the Double\nbooking refusal, and the requested date and times stay in the form. A Staff member books\nthe same Room without ceremony. A Restricted room stays visible in the day view, marked\nstaff only, to every Current User. Capacity and Equipment never decide who may book; only\nthe `restricted` flag and the Current User's Role are consulted (ADR-0024, ADR-0012,\nADR-0009).\n\nRefusal order on a booking request: field validation first, then the restricted-room\nrule, then the Double booking check. A Student booking a Restricted room that is also\noccupied gets the restricted-room refusal, and the response never names the occupying\ninterval.\n\n## Acceptance criteria\n\n- [ ] A Student's booking request for a Restricted room is refused with a message naming the restriction; the requested date and times stay in the form (ADR-0024, ADR-0012).\n- [ ] The restricted-room refusal is distinct from field validation and from the Double booking refusal (ADR-0024, ADR-0026).\n- [ ] The refusal order on a booking request is field validation, then restricted room, then Double booking; a request failing more than one check reports the first in that order (ADR-0024, ADR-0026).\n- [ ] A Student booking a Restricted room that is also occupied gets the restricted-room refusal, and the response does not name the occupying interval (ADR-0024, ADR-0026).\n- [ ] A Staff member can book a Restricted room through the same form (ADR-0024).\n- [ ] The rule is a Role check on the Current User with no exception: no request lets a Student book a Restricted room (ADR-0024).\n- [ ] Capacity and Equipment are never consulted; only the `restricted` flag is read (ADR-0009, ADR-0018).\n- [ ] A Restricted room remains visible in the day view, marked staff only, to every Current User (ADR-0012).\n- [ ] Plain JUnit tests cover the decision for Student versus Staff on a Restricted and on a non-Restricted Room (handout: business rules as plain JUnit tests).\n- [ ] MockMvc end-to-end tests cover: Student refused on a Restricted room with the restriction named, Staff allowed on the same Room, Student allowed on a non-Restricted Room, and a Student refused on an occupied Restricted room with the restricted-room message and no occupying interval in the response (handout: MockMvc end-to-end test).\n",
  "path": "C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\\t6.md"
}
```

Created file successfully: C:/Users/zineb/AppData/Local/Temp/opencode/tickets/t6.md

**Tool: write**

**Input:**
```json
{
  "content": "## Parent\n\nProduct specification: campus room booking (#1)\n\n**Blocked by:** #20\n\n## What to build\n\nOne screen lists the Current User's own Bookings, split into upcoming and past. The\nbooker can cancel their own Booking at any moment before its scheduled end, including\nafter it has started, and the released interval becomes Available to everyone else.\nCancellation writes the `cancelled` marker on the existing row and never deletes it; the\nrow keeps its original interval. Past Bookings stay visible, and a Cancelled booking is\nmarked differently from one that ended normally. No Staff member can cancel, edit or\nreassign another User's Booking (ADR-0008).\n\n## Acceptance criteria\n\n- [ ] One screen lists the Current User's Bookings, split into an upcoming group and a past group (ADR-0008).\n- [ ] The cancel action appears only on the upcoming group (ADR-0008).\n- [ ] The booker can cancel their own Booking at any moment before its scheduled end, including after the start, checked with the clock fixed in the test (ADR-0008).\n- [ ] Cancellation sets the `cancelled` marker on the existing row; the row is not deleted and keeps its original interval (ADR-0008).\n- [ ] A Cancelled booking stops occupying its Room: the released interval shows as Available on the day view and a new Booking for that interval is accepted (ADR-0008, ADR-0026).\n- [ ] A Cancelled booking cannot be cancelled again.\n- [ ] An Ended booking is an un-cancelled Booking whose end has passed; no stored transition decides it; it is final and cannot be cancelled (ADR-0008).\n- [ ] The past group shows a Cancelled booking differently from one that ended normally (ADR-0008).\n- [ ] Past Bookings are never hidden; the Current User sees the full details of their own Bookings, and only their own (ADR-0007, ADR-0008).\n- [ ] No Staff member — no other User — can cancel, edit or reassign another User's Booking; such a cancel request is refused and no such action is offered (ADR-0008).\n- [ ] Plain JUnit tests cover the time logic (cancel before end, after start, ended final); MockMvc end-to-end tests cover the list, cancelling, the released interval showing Available and being booked by another User, and another User's cancel request refused (handout: MockMvc end-to-end test).\n",
  "path": "C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\\t7.md"
}
```

Created file successfully: C:/Users/zineb/AppData/Local/Temp/opencode/tickets/t7.md

---

## Assistant

_Thinking:_

Now create issues sequentially, capturing numbers. I'll run one shell command that creates T1 and prints its URL. Then T2 with --blocked-by <num>. Better: do each in separate shell call to capture number; or a PowerShell script that creates sequentially and collects numbers. But condition: read back the real numbers after creation and fix if differ. Let me create T1 alone, get number.

Use `gh issue create --title "..." --body-file "...t1.md" --parent 1 --label ready-for-agent`. Output is URL. Parse trailing number.

Note: `--parent 1` will add sub-issue relation. Good.

Run T1.

**Tool: shell**

**Input:**
```json
{
  "command": "$u = gh issue create --title \"Migrate to embedded in-memory H2 and keep the Room catalogue page green\" --body-file \"C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\\t1.md\" --parent 1 --label ready-for-agent; Write-Output \"T1_URL=$u\"; ($u -split '/')[-1]"
}
```

T1_URL=https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/16
16


---

## Assistant

_Thinking:_

T1 = #16 as expected. Create T2 blocked by 16, parent 1, label. Then T3 blocked by 17, etc. Run sequentially in one command capturing each number.

**Tool: shell**

**Input:**
```json
{
  "command": "$t = \"C:\\Users\\zineb\\AppData\\Local\\Temp\\opencode\\tickets\"\n$n1 = 16\n$u2 = gh issue create --title \"User switcher and seeded Users\" --body-file \"$t\\t2.md\" --parent 1 --label ready-for-agent --blocked-by $n1\n$n2 = [int](($u2 -split '/')[-1]); Write-Output \"T2=$n2\"\n$u3 = gh issue create --title \"The day view: rooms and free slots\" --body-file \"$t\\t3.md\" --parent 1 --label ready-for-agent --blocked-by $n2\n$n3 = [int](($u3 -split '/')[-1]); Write-Output \"T3=$n3\"\n$u4 = gh issue create --title \"Book a slot from the day view\" --body-file \"$t\\t4.md\" --parent 1 --label ready-for-agent --blocked-by $n3\n$n4 = [int](($u4 -split '/')[-1]); Write-Output \"T4=$n4\"\n$u5 = gh issue create --title \"Double booking refused, under the Room row lock\" --body-file \"$t\\t5.md\" --parent 1 --label ready-for-agent --blocked-by $n4\n$n5 = [int](($u5 -split '/')[-1]); Write-Output \"T5=$n5\"\n$u6 = gh issue create --title \"Restricted rooms follow the Role\" --body-file \"$t\\t6.md\" --parent 1 --label ready-for-agent --blocked-by \"$n2,$n4,$n5\"\n$n6 = [int](($u6 -split '/')[-1]); Write-Output \"T6=$n6\"\n$u7 = gh issue create --title \"My Bookings, and cancelling my own\" --body-file \"$t\\t7.md\" --parent 1 --label ready-for-agent --blocked-by $n5\n$n7 = [int](($u7 -split '/')[-1]); Write-Output \"T7=$n7\"\nWrite-Output \"MAP: T1=16 T2=$n2 T3=$n3 T4=$n4 T5=$n5 T6=$n6 T7=$n7\""
}
```

T2=17
T3=18
T4=19
T5=20
T6=21
T7=22
MAP: T1=16 T2=17 T3=18 T4=19 T5=20 T6=21 T7=22


---

## Assistant

_Thinking:_

Wait, T6 command: `--blocked-by "$n2,$n4,$n5"` → "17,19,20". Good.

Numbers match #16–#22 exactly, so no body/edge fixes needed. But I must verify:
- bodies' "Blocked by" lines match: T2 body #16 ✓; T3 #17 ✓; T4 #18 ✓; T5 #19 ✓; T6 #17,#19,#20 ✓; T7 #20 ✓.
- native edges: check each issue's blockedBy via `gh issue view`.
- sub-issue of #1: check.
- labels.

Now close old ones in order: #3, #4, #5, #6, #11, #13, #14 superseded/dropped; #7, #8, #9, #10, #12 replaced. Comment then close each.

Comments:
#3: "Superseded by the change request realigning the project with `docs/instructor-constraints.md`: real accounts, sign-in, activation links and the Administrator role are replaced by the seeded-User switcher (ADR-0024). No replacement ticket."
#4: same-ish: "Superseded ... self-registration, Activation and mail are removed; identity is the seeded-User switcher (ADR-0024). No replacement ticket."
#5: "Superseded ... dead Activation links no longer exist (ADR-0024). No replacement ticket."
#6: "Superseded ... the Administrator user list is removed; the roster is seed data (ADR-0024). No replacement ticket."
#13: "Superseded ... role changes and activation resends are removed (ADR-0024). No replacement ticket."
#11: "Dropped ... Personal overlap leaves the product (ADR-0027). No replacement ticket."
#14: "Dropped ... the visual and accessibility pass is removed from scope; instructor constraints put polished design out of scope, and the target set is T1-T7 (ADR-0027). No replacement ticket."
#7: "Replaced by #18 (the day view: rooms and free slots), under the realigned spec and ADR-0022/0024/0025/0026."
#8: "Replaced by #19 (book a slot from the day view) ..."
#9: "Replaced by #21 (restricted rooms follow the Role)."
#10: "Replaced by #20 (Double booking refused, under the Room row lock); enforcement is now the Room row lock, not a PostgreSQL constraint (ADR-0026)."
#12: "Replaced by #22 (My Bookings, and cancelling my own)."

Order described: create, sub-issue, label, edges, then close #3–#6, #11, #13, #14, #7–#10, #12. Fine.

Then show `gh issue list --state all`.

Also verify #1 has sub-issues (7). And verify blockedBy edges. Let me do verification + comments/closes in a script. Use `gh issue comment` then `gh issue close`. Careful with `--` in comments? no.

Also: does closing #14 require removing ready-for-human label? Not necessary.

Let me run verification first (blockedBy, sub-issues) then closing. Combine but print outputs.

PowerShell: `gh issue view n --json blockedBy,parent,labels` — parent field? `gh issue view --json` fields: `parent` maybe supported (gh 2.96). Let me check via `gh issue view 17 --json blockedBy,parent,labels`. And sub-issues of #1: `gh api repos/.../issues/1/sub_issues`.

Let me run.

**Tool: shell**

**Input:**
```json
{
  "command": "Write-Output \"===== EDGES =====\"\nforeach ($n in 16..22) { $j = gh issue view $n --json number,title,blockedBy,labels | ConvertFrom-Json; $b = ($j.blockedBy.nodes | ForEach-Object { \"#\" + $_.number }) -join \",\"; $l = ($j.labels.name) -join \",\"; Write-Output (\"#{0} | blockedBy: {1} | labels: {2} | {3}\" -f $j.number, $b, $l, $j.title) }\nWrite-Output \"===== SUB-ISSUES OF #1 =====\"\ngh api \"repos/zinebs-dev/campus-room-booking-software-factory/issues/1/sub_issues\" --jq '.[] | \"#\\(.number) \\(.title)\"'"
}
```

===== EDGES =====
#16 | blockedBy:  | labels: ready-for-agent | Migrate to embedded in-memory H2 and keep the Room catalogue page green
#17 | blockedBy: #16 | labels: ready-for-agent | User switcher and seeded Users
#18 | blockedBy: #17 | labels: ready-for-agent | The day view: rooms and free slots
#19 | blockedBy: #18 | labels: ready-for-agent | Book a slot from the day view
#20 | blockedBy: #19 | labels: ready-for-agent | Double booking refused, under the Room row lock
#21 | blockedBy: #20,#19,#17 | labels: ready-for-agent | Restricted rooms follow the Role
#22 | blockedBy: #20 | labels: ready-for-agent | My Bookings, and cancelling my own
===== SUB-ISSUES OF #1 =====
accepts 1 arg(s), received 2

Exit code: 1

---

## Assistant

_Thinking:_

Edges and labels correct. The sub-issue API path needs repo substitution or quoting issue: `gh api "repos/zinebs-dev/.../issues/1/sub_issues"` — error "accepts 1 arg(s), received 2"? Perhaps gh api treats the URL weird? Actually the error may come from `gh api` with `--jq`... no. "accepts 1 arg(s), received 2" is a cobra error: maybe the path with `issues/1/sub_issues` is fine. Hmm, perhaps `gh api` isn't the issue; `gh issue view`? Let me just run `gh api repos/{owner}/{repo}/issues/1/sub_issues --jq ...` without quotes; or check with `gh issue view 1 --json subIssues`. gh 2.96 may have `subIssues` JSON field. Try.

Also verify parent of #17 = #1. `gh issue view 17 --json parent` maybe. Let's test.

**Tool: shell**

**Input:**
```json
{
  "command": "Write-Output \"===== parent of #17 =====\"; gh issue view 17 --json parent 2>&1; Write-Output \"===== subIssues of #1 =====\"; gh issue view 1 --json subIssues 2>&1 | Select-Object -First 5"
}
```

===== parent of #17 =====
{"parent":{"id":"I_kwDOWJeiTc8AAAABo6Ltiw","number":1,"state":"OPEN","title":"Product specification: campus room booking","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/1"}}
===== subIssues of #1 =====
{"subIssues":{"nodes":[{"id":"I_kwDOWJeiTc8AAAABpqpiKg","number":2,"state":"CLOSED","title":"Walking skeleton: the Room catalogue on the home screen, from PostgreSQL","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/2"},{"id":"I_kwDOWJeiTc8AAAABpqplGA","number":3,"state":"OPEN","title":"Bootstrap administrator, sign-in, and the startup checks","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/3"},{"id":"I_kwDOWJeiTc8AAAABpqpoXw","number":4,"state":"OPEN","title":"Self-registration and Activation for a Student","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/4"},{"id":"I_kwDOWJeiTc8AAAABpqpsdQ","number":5,"state":"OPEN","title":"A dead Activation link is not a dead end","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/5"},{"id":"I_kwDOWJeiTc8AAAABpqpzXg","number":6,"state":"OPEN","title":"Administrator: the user list, search, and creating a User with a Role","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/6"},{"id":"I_kwDOWJeiTc8AAAABpqp8Xw","number":7,"state":"OPEN","title":"The day view: one day, every Room, Occupied and Available","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/7"},{"id":"I_kwDOWJeiTc8AAAABpqqDMQ","number":8,"state":"OPEN","title":"Book a Room from the day view","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/8"},{"id":"I_kwDOWJeiTc8AAAABpqqG8A","number":9,"state":"OPEN","title":"Restricted rooms follow the Role","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/9"},{"id":"I_kwDOWJeiTc8AAAABpqqLzQ","number":10,"state":"OPEN","title":"Double booking refused, in the app and in PostgreSQL","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/10"},{"id":"I_kwDOWJeiTc8AAAABpqqPdQ","number":11,"state":"OPEN","title":"Personal overlap refused, in the app and in PostgreSQL","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/11"},{"id":"I_kwDOWJeiTc8AAAABpqqTHg","number":12,"state":"OPEN","title":"My Bookings, and cancelling my own","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/12"},{"id":"I_kwDOWJeiTc8AAAABpqqW8g","number":13,"state":"OPEN","title":"Administrator: role change and resending an Activation link","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/13"},{"id":"I_kwDOWJeiTc8AAAABpqqbBg","number":14,"state":"OPEN","title":"Day view visual and accessibility pass","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/14"},{"id":"I_kwDOWJeiTc8AAAABqO9ZXQ","number":16,"state":"OPEN","title":"Migrate to embedded in-memory H2 and keep the Room catalogue page green","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/16"},{"id":"I_kwDOWJeiTc8AAAABqO9gVQ","number":17,"state":"OPEN","title":"User switcher and seeded Users","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/17"},{"id":"I_kwDOWJeiTc8AAAABqO9irA","number":18,"state":"OPEN","title":"The day view: rooms and free slots","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/18"},{"id":"I_kwDOWJeiTc8AAAABqO9lKQ","number":19,"state":"OPEN","title":"Book a slot from the day view","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/19"},{"id":"I_kwDOWJeiTc8AAAABqO9n5A","number":20,"state":"OPEN","title":"Double booking refused, under the Room row lock","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/20"},{"id":"I_kwDOWJeiTc8AAAABqO9p1Q","number":21,"state":"OPEN","title":"Restricted rooms follow the Role","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/21"},{"id":"I_kwDOWJeiTc8AAAABqO9sPw","number":22,"state":"OPEN","title":"My Bookings, and cancelling my own","url":"https://github.com/zinebs-dev/campus-room-booking-software-factory/issues/22"}],"totalCount":20}}


---

## Assistant

_Thinking:_

Sub-issues: all 7 new ones (#16–#22) are sub-issues of #1; also old ones remain sub-issues (they were). Fine.

Now close old ones with comments in the described order. Use `gh issue comment` then `gh issue close`. Comments per issue as planned.

Then show `gh issue list --state all`.

Let me write the script. Watch quoting: comments contain backticks and `#`—inside double-quoted PowerShell strings, `#` is fine; backticks are escape chars in PowerShell double-quoted strings! Backtick is PS escape. Avoid backticks in comments (or use single-quoted strings). Use single-quoted strings; apostrophes then problematic ("User's"). Let me avoid apostrophes or use double quotes and escape backticks (`` ` ``). Simpler: no backticks, no apostrophes in comments. Write plain.

Comments:
#3: 'Superseded by the change request realigning the project with docs/instructor-constraints.md. Real accounts, sign-in, Activation links and the Administrator role are replaced by the seeded-User switcher (ADR-0024). No replacement ticket.'
#4: 'Superseded by the change request. Self-registration, Activation and mail are removed; identity is the seeded-User switcher (ADR-0024). No replacement ticket.'
#5: 'Superseded by the change request. Activation links no longer exist (ADR-0024). No replacement ticket.'
#6: 'Superseded by the change request. The Administrator user list is removed; the User roster is seed data (ADR-0024). No replacement ticket.'
#13: 'Superseded by the change request. Role changes and Activation resends are removed (ADR-0024). No replacement ticket.'
#11: 'Dropped by the change request. Personal overlap leaves the product (ADR-0027). No replacement ticket.'
#14: 'Dropped by the change request. The visual and accessibility pass is removed from scope; instructor constraints put polished design out of scope, and the target set is #16 to #22 (ADR-0027). No replacement ticket.'
#7: 'Replaced by #18 (the day view: rooms and free slots) under the realigned spec and ADR-0024 to ADR-0027.'
#8: 'Replaced by #19 (book a slot from the day view) under the realigned spec and ADR-0024 to ADR-0027.'
#9: 'Replaced by #21 (restricted rooms follow the Role) under the realigned spec and ADR-0024 to ADR-0027.'
#10: 'Replaced by #20 (Double booking refused, under the Room row lock). Enforcement is now the Room row lock, not a PostgreSQL constraint (ADR-0026).'
#12: 'Replaced by #22 (My Bookings, and cancelling my own) under the realigned spec and ADR-0024 to ADR-0027.'

Order: #3,#4,#5,#6,#11,#13,#14 then #7,#8,#9,#10,#12. The user said "close the old ones in the order you described": my described order was "#3–#6, #11, #13, #14 with the pointer comments and #7–#10, #12 with their replacement numbers". Do that.

Run each: `gh issue comment n --body '...'` then `gh issue close n`. Output check exit codes. Then list.

Potential issue: `gh issue close` may prompt? No.

Let me run.

**Tool: shell**

**Input:**
```json
{
  "command": "$map = @{\n  3  = 'Superseded by the change request realigning the project with docs/instructor-constraints.md. Real accounts, sign-in, Activation links and the Administrator role are replaced by the seeded-User switcher (ADR-0024). No replacement ticket.'\n  4  = 'Superseded by the change request. Self-registration, Activation and mail are removed; identity is the seeded-User switcher (ADR-0024). No replacement ticket.'\n  5  = 'Superseded by the change request. Activation links no longer exist (ADR-0024). No replacement ticket.'\n  6  = 'Superseded by the change request. The Administrator user list is removed; the User roster is seed data (ADR-0024). No replacement ticket.'\n  11 = 'Dropped by the change request. Personal overlap leaves the product (ADR-0027). No replacement ticket.'\n  13 = 'Superseded by the change request. Role changes and Activation resends are removed (ADR-0024). No replacement ticket.'\n  14 = 'Dropped by the change request. The visual and accessibility pass is removed from scope; instructor constraints put polished design out of scope, and the target set is #16 to #22 (ADR-0027). No replacement ticket.'\n  7  = 'Replaced by #18 (the day view: rooms and free slots) under the realigned spec and ADR-0024 to ADR-0027.'\n  8  = 'Replaced by #19 (book a slot from the day view) under the realigned spec and ADR-0024 to ADR-0027.'\n  9  = 'Replaced by #21 (restricted rooms follow the Role) under the realigned spec and ADR-0024 to ADR-0027.'\n  10 = 'Replaced by #20 (Double booking refused, under the Room row lock). Enforcement is now the Room row lock, not a PostgreSQL constraint (ADR-0026).'\n  12 = 'Replaced by #22 (My Bookings, and cancelling my own) under the realigned spec and ADR-0024 to ADR-0027.'\n}\nforeach ($n in 3,4,5,6,11,13,14,7,8,9,10,12) {\n  gh issue comment $n --body $map[$n] | Out-Null\n  if ($LASTEXITCODE -ne 0) { Write-Output \"COMMENT FAILED #$n\"; continue }\n  gh issue close $n | Out-Null\n  if ($LASTEXITCODE -ne 0) { Write-Output \"CLOSE FAILED #$n\" } else { Write-Output \"closed #$n\" }\n}"
}
```

✓ Closed issue zinebs-dev/campus-room-booking-software-factory#3 (Bootstrap administrator, sign-in, and the startup checks)
closed #3
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#4 (Self-registration and Activation for a Student)
closed #4
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#5 (A dead Activation link is not a dead end)
closed #5
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#6 (Administrator: the user list, search, and creating a User with a Role)
closed #6
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#11 (Personal overlap refused, in the app and in PostgreSQL)
closed #11
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#13 (Administrator: role change and resending an Activation link)
closed #13
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#14 (Day view visual and accessibility pass)
closed #14
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#7 (The day view: one day, every Room, Occupied and Available)
closed #7
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#8 (Book a Room from the day view)
closed #8
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#9 (Restricted rooms follow the Role)
closed #9
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#10 (Double booking refused, in the app and in PostgreSQL)
closed #10
✓ Closed issue zinebs-dev/campus-room-booking-software-factory#12 (My Bookings, and cancelling my own)
closed #12


---

## Assistant

_Thinking:_

Now show `gh issue list --state all`. Also verify body "Blocked by" lines match (numbers matched, so fine). Show list with numbers, state, title. Maybe include labels. The user asked "show me the resulting gh issue list --state all". Run exact command (maybe with --limit 100 to include all).

Also double-check T1 body includes README AC and T3/T4 corrections were applied (we wrote files correctly; creation used them). Could spot check by viewing #16 and #19 quickly? The user will review. Let me just run list and maybe a quick grep of bodies for the moved criterion. Actually verify T3 has instants AC and T4 does not: `gh issue view 18` / `19` bodies grep. Do it as part of final verification, then list.

Also confirm #1's sub-issues now count 20 (7 new + 13 old). Fine.

Run: `gh issue list --state all --limit 100` and print. Also `gh issue view 18 --json body | ...` grep for "TIMESTAMP WITH TIME ZONE"; `gh issue view 19 --json body | grep "distinct from the restricted"` should be absent. Use Select-String.

**Tool: shell**

**Input:**
```json
{
  "command": "Write-Output \"===== T3/T4 correction check =====\"\n$b18 = gh issue view 18 --json body | ConvertFrom-Json; if ($b18.body -match 'TIMESTAMP WITH TIME ZONE') { Write-Output \"#18 has the instants criterion\" }\n$b19 = gh issue view 19 --json body | ConvertFrom-Json; if ($b19.body -match 'TIMESTAMP WITH TIME ZONE') { Write-Output \"#19 STILL HAS instants (bad)\" } else { Write-Output \"#19 has no instants criterion\" }\nif ($b19.body -match 'distinct from the restricted-room refusal and from the Double booking refusal') { Write-Output \"#19 STILL HAS distinctness criterion (bad)\" } else { Write-Output \"#19 has no restricted/double distinctness criterion\" }\n$b16 = gh issue view 16 --json body | ConvertFrom-Json; if ($b16.body -match 'README.md') { Write-Output \"#16 has the README criterion\" }\n$b21 = gh issue view 21 --json body | ConvertFrom-Json; if ($b21.body -match 'does not name the occupying interval') { Write-Output \"#21 has the occupied-restricted criterion\" }\nWrite-Output \"===== gh issue list --state all =====\"\ngh issue list --state all --limit 100"
}
```

===== T3/T4 correction check =====
#18 has the instants criterion
#19 has no instants criterion
#19 has no restricted/double distinctness criterion
#16 has the README criterion
#21 has the occupied-restricted criterion
===== gh issue list --state all =====
22	OPEN	My Bookings, and cancelling my own	ready-for-agent	2026-12-19T23:35:41Z
21	OPEN	Restricted rooms follow the Role	ready-for-agent	2026-12-19T23:35:37Z
20	OPEN	Double booking refused, under the Room row lock	ready-for-agent	2026-12-19T23:35:34Z
19	OPEN	Book a slot from the day view	ready-for-agent	2026-12-19T23:35:30Z
18	OPEN	The day view: rooms and free slots	ready-for-agent	2026-12-19T23:35:26Z
17	OPEN	User switcher and seeded Users	ready-for-agent	2026-12-19T23:35:23Z
16	OPEN	Migrate to embedded in-memory H2 and keep the Room catalogue page green	ready-for-agent	2026-12-19T23:35:12Z
14	CLOSED	Day view visual and accessibility pass	ready-for-human	2026-12-19T23:37:01Z
13	CLOSED	Administrator: role change and resending an Activation link	ready-for-agent	2026-12-19T23:36:56Z
12	CLOSED	My Bookings, and cancelling my own	ready-for-agent	2026-12-19T23:37:17Z
11	CLOSED	Personal overlap refused, in the app and in PostgreSQL	ready-for-agent	2026-12-19T23:36:53Z
10	CLOSED	Double booking refused, in the app and in PostgreSQL	ready-for-agent	2026-12-19T23:37:14Z
9	CLOSED	Restricted rooms follow the Role	ready-for-agent	2026-12-19T23:37:11Z
8	CLOSED	Book a Room from the day view	ready-for-agent	2026-12-19T23:37:08Z
7	CLOSED	The day view: one day, every Room, Occupied and Available	ready-for-agent	2026-12-19T23:37:04Z
6	CLOSED	Administrator: the user list, search, and creating a User with a Role	ready-for-agent	2026-12-19T23:36:48Z
5	CLOSED	A dead Activation link is not a dead end	ready-for-agent	2026-12-19T23:36:43Z
4	CLOSED	Self-registration and Activation for a Student	ready-for-agent	2026-12-19T23:36:40Z
3	CLOSED	Bootstrap administrator, sign-in, and the startup checks	ready-for-agent	2026-12-19T23:36:36Z
2	CLOSED	Walking skeleton: the Room catalogue on the home screen, from PostgreSQL	ready-for-agent	2026-12-18T00:43:15Z
1	OPEN	Product specification: campus room booking	ready-for-agent	2026-12-16T00:21:51Z


---

## Assistant

_Thinking:_

Done: created #16–#22 with native edges, sub-issue relation, labels; closed old ones with comments; verified corrections in bodies; numbers matched (#16–#22) so no body/edge fixes needed.

Now final reply: show the resulting list (already output), note checks, state what remains: product-spec.md and #1 body not touched (per instruction), and next steps (spec text for review). Also note ADR order question result (neither 0024 nor 0026 fixes an order; T6 states it; offer to add to ADRs).

Should I mention docs/log.md update? The project keeps a journal; not asked. Skip or mention? The instructor workflow requires traceability; maybe update docs/log.md later. Not asked; skip, but could note remaining work. Keep concise.

Provide:
- Created #16–#22 as sub-issues of #1, labels, edges (list edges).
- Numbers matched the planned #16–#22, so no corrections needed.
- Closed #3–#6, #11, #13, #14 (superseded/dropped) and #7–#10, #12 (replaced), each with pointer comment.
- Verification checks.
- Not touched: product-spec.md, #1 body (await review), instructor-constraints.md (inside T1), code.
- The gh list.

Format: concise. Show the list in a table maybe. The raw output is above; include a compact table for readability.

Also mention: ADR-0022 inconsistency still open (raised earlier), and the refusal-order question: ADRs don't fix it; T6 does; ask if they want it added to 0024/0026.

Keep it tight.

Created and wired, then closed the old set. The issue numbers came back exactly as planned (#16–#22), so no `Blocked by` line or native edge needed fixing.

**Created** — all sub-issues of #1, label `ready-for-agent`:

| # | Title | Blocked by |
|---|---|---|
| 16 | Migrate to embedded in-memory H2 and keep the Room catalogue page green | — |
| 17 | User switcher and seeded Users | #16 |
| 18 | The day view: rooms and free slots | #17 |
| 19 | Book a slot from the day view | #18 |
| 20 | Double booking refused, under the Room row lock | #19 |
| 21 | Restricted rooms follow the Role | #17, #19, #20 |
| 22 | My Bookings, and cancelling my own | #20 |

Verified in the bodies: #18 carries the `TIMESTAMP WITH TIME ZONE` criterion, #19 carries neither it nor the premature distinctness criterion, #16 carries the README criterion, #21 carries the occupied-Restricted criterion and the refusal order (field validation → restricted room → Double booking).

**Closed with a pointer comment:** #3, #4, #5, #6, #13 (superseded by ADR-0024, no replacement), #11 (dropped by ADR-0027), #14 (dropped, no replacement), and #7→#18, #8→#19, #9→#21, #10→#20, #12→#22. #2 stays closed as history; #1 remains open.

```
$ gh issue list --state all
22  OPEN    My Bookings, and cancelling my own                                              ready-for-agent
21  OPEN    Restricted rooms follow the Role                                                ready-for-agent
20  OPEN    Double booking refused, under the Room row lock                                 ready-for-agent
19  OPEN    Book a slot from the day view                                                   ready-for-agent
18  OPEN    The day view: rooms and free slots                                              ready-for-agent
17  OPEN    User switcher and seeded Users                                                  ready-for-agent
16  OPEN    Migrate to embedded in-memory H2 and keep the Room catalogue page green          ready-for-agent
14  CLOSED  Day view visual and accessibility pass                                          ready-for-human
13  CLOSED  Administrator: role change and resending an Activation link                     ready-for-agent
12  CLOSED  My Bookings, and cancelling my own                                              ready-for-agent
11  CLOSED  Personal overlap refused, in the app and in PostgreSQL                          ready-for-agent
10  CLOSED  Double booking refused, in the app and in PostgreSQL                            ready-for-agent
9   CLOSED  Restricted rooms follow the Role                                                ready-for-agent
8   CLOSED  Book a Room from the day view                                                   ready-for-agent
7   CLOSED  The day view: one day, every Room, Occupied and Available                       ready-for-agent
6   CLOSED  Administrator: the user list, search, and creating a User with a Role            ready-for-agent
5   CLOSED  A dead Activation link is not a dead end                                        ready-for-agent
4   CLOSED  Self-registration and Activation for a Student                                  ready-for-agent
3   CLOSED  Bootstrap administrator, sign-in, and the startup checks                        ready-for-agent
2   CLOSED  Walking skeleton: the Room catalogue on the home screen, from PostgreSQL        ready-for-agent
1   OPEN    Product specification: campus room booking                                       ready-for-agent
```

Untouched, as instructed: `docs/product-spec.md`, #1's body, `docs/instructor-constraints.md` (its "Known gap" removal belongs to T1), and all application code.

Two open items for you: (1) the rewritten spec and #1 body text — tell me when you want it drafted for review; (2) ADR-0024 and ADR-0026 do not fix the refusal order — T6 records it — say if you want a sentence added to those two ADRs as well.

---

## User

Yes: add one sentence to ADR-0026 and a one-line cross-reference in ADR-0024
stating the refusal order: field validation, then restricted room, then Double
booking, so a Student's refused request for a Restricted room never reveals who
or what occupies it. Both ADRs are new and unmerged, so this is not an edit of
existing history. Then stop: do not draft the spec in this session. 

---

## Assistant

_Thinking:_

Add one sentence to ADR-0026 and a one-line cross-reference in ADR-0024 stating the order: field validation, then restricted room, then Double booking, so a Student's refused request for a Restricted room never reveals who or what occupies it.

Then stop: no spec drafting.

Let me edit.

ADR-0026: add a sentence in the body — after the paragraph about refusal? Place logically: after "A refusal names the interval..." or in the mechanism paragraph. Better: after the paragraph about "Creating a Booking runs in one transaction..." and before the refusal paragraph, or in the refusal paragraph. Let me add to the paragraph about refusal ordering. Actually a standalone sentence in the paragraph beginning "A refusal names the interval..." — but it concerns order before the overlap check. Better place: after the mechanism paragraph:

"Checks run in a fixed order: field validation first, then the restricted-room rule (ADR-0024), then this overlap check, so a Student's refused request for a Restricted room never reveals who or what occupies it."

Hmm "who or what" - the user's wording: "so a Student's refused request for a Restricted room never reveals who or what occupies it." Use that.

ADR-0024: one-line cross-reference: after the restricted-room paragraph, add: "Checks run in the order field validation, then restricted room, then Double booking (ADR-0026), so a Student's refused request for a Restricted room never reveals who or what occupies it." Wait, the user says "a one-line cross-reference in ADR-0024 stating the refusal order". Keep it one line/sentence with pointer to 0026.

Let me apply edits.

ADR-0024 text (from my file):
"The restricted-room rule is enforced as a Role check on the Current User. A Student attempting to book a Restricted room is refused with a message that names the restriction, distinguishable from field validation and from the Double booking refusal, and the requested date and times stay in the form. Staff members book any Room, including a Restricted room, without ceremony. A Restricted room stays visible in the day view to every User, marked staff only. Capacity and Equipment never decide who may book; only the `restricted` flag and the Current User's Role are consulted. The restriction governs who may create a Booking, not who may keep one, and ownership of a Booking is fixed at creation (ADR-0008)."

Append after that paragraph: "Checks run in a fixed order — field validation, then restricted room, then Double booking (ADR-0026) — so a Student's refused request for a Restricted room never reveals who or what occupies it."

That's one sentence. Good.

ADR-0026 text: paragraph "Creating a Booking runs in one transaction that first takes a write lock..." Add sentence at end of that paragraph? The order includes field validation and restriction before the lock. I'll add a standalone sentence after that paragraph:

"Checks run in a fixed order: field validation, then the restricted-room rule (ADR-0024), then this overlap check, so a Student's refused request for a Restricted room never reveals who or what occupies it."

Good.

Then confirm, stop. No spec.

Also should I mention "both ADRs are new and unmerged" — fine.

Use edit tool.

**Tool: edit**

**Input:**
```json
{
  "newString": "The restricted-room rule is enforced as a Role check on the Current User. A Student attempting to book a Restricted room is refused with a message that names the restriction, distinguishable from field validation and from the Double booking refusal, and the requested date and times stay in the form. Staff members book any Room, including a Restricted room, without ceremony. A Restricted room stays visible in the day view to every User, marked staff only. Capacity and Equipment never decide who may book; only the `restricted` flag and the Current User's Role are consulted. The restriction governs who may create a Booking, not who may keep one, and ownership of a Booking is fixed at creation (ADR-0008).\n\nChecks run in a fixed order — field validation, then restricted room, then Double booking (ADR-0026) — so a Student's refused request for a Restricted room never reveals who or what occupies it.",
  "oldString": "The restricted-room rule is enforced as a Role check on the Current User. A Student attempting to book a Restricted room is refused with a message that names the restriction, distinguishable from field validation and from the Double booking refusal, and the requested date and times stay in the form. Staff members book any Room, including a Restricted room, without ceremony. A Restricted room stays visible in the day view to every User, marked staff only. Capacity and Equipment never decide who may book; only the `restricted` flag and the Current User's Role are consulted. The restriction governs who may create a Booking, not who may keep one, and ownership of a Booking is fixed at creation (ADR-0008).",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0024-user-switcher-replaces-accounts.md"
}
```

Edited docs/adr/0024-user-switcher-replaces-accounts.md (1 replacement)

**Tool: edit**

**Input:**
```json
{
  "newString": "Creating a Booking runs in one transaction that first takes a write lock on the Room's row (`SELECT ... FOR UPDATE`, through Spring Data JPA `@Lock(PESSIMISTIC_WRITE)`), then queries the Room's un-cancelled Bookings for an overlapping interval, then inserts. Two requests racing for the same Room serialize on that row: the second waits for the first to commit, then sees its Booking and is refused. With only one overlap rule in the product (Personal overlap is dropped, ADR-0027), there is exactly one lock to take and no lock-ordering deadlock.\n\nChecks run in a fixed order: field validation, then the restricted-room rule (ADR-0024), then this overlap check, so a Student's refused request for a Restricted room never reveals who or what occupies it.",
  "oldString": "Creating a Booking runs in one transaction that first takes a write lock on the Room's row (`SELECT ... FOR UPDATE`, through Spring Data JPA `@Lock(PESSIMISTIC_WRITE)`), then queries the Room's un-cancelled Bookings for an overlapping interval, then inserts. Two requests racing for the same Room serialize on that row: the second waits for the first to commit, then sees its Booking and is refused. With only one overlap rule in the product (Personal overlap is dropped, ADR-0027), there is exactly one lock to take and no lock-ordering deadlock.",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr\\0026-double-booking-per-room-lock.md"
}
```

Edited docs/adr/0026-double-booking-per-room-lock.md (1 replacement)

---

## Assistant

_Thinking:_

Verify the sentences are present, then stop. Quick grep.

**Tool: grep**

**Input:**
```json
{
  "include": "00{24,26}-*.md",
  "path": "D:\\My Projects\\campus-room-booking-software-factory\\docs\\adr",
  "pattern": "never reveals who or what occupies it|fixed order"
}
```

Found 2 matches
D:\My Projects\campus-room-booking-software-factory\docs\adr\0026-double-booking-per-room-lock.md:
  Line 9: Checks run in a fixed order: field validation, then the restricted-room rule (ADR-0024), then this overlap check, so a Student's refused request for a Restricted room never reveals who or what occupies it.


D:\My Projects\campus-room-booking-software-factory\docs\adr\0024-user-switcher-replaces-accounts.md:
  Line 13: Checks run in a fixed order — field validation, then restricted room, then Double booking (ADR-0026) — so a Student's refused request for a Restricted room never reveals who or what occupies it.


---

## Assistant

Done. ADR-0026 (line 9) states the order — field validation, then the restricted-room rule (ADR-0024), then the overlap check — with the consequence that a Student's refused request for a Restricted room never reveals who or what occupies it. ADR-0024 (line 13) carries the one-line cross-reference to ADR-0026. Nothing else changed; the spec is left for a later turn.
