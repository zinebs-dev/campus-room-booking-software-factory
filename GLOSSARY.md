# Campus Room Booking

Students and staff reserve campus rooms for a period of time, see what is free, and give rooms back when plans change.

## Language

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

### Rooms

**Room**:
A space on campus that a **User** can book.
_Avoid_: Space, location, facility

**Room catalogue**:
The complete set of **Rooms** the app can offer. It is fixed data, not something any **User** maintains.
_Avoid_: Room list, room inventory, room directory

**Capacity**:
The maximum number of people a **Room** can hold. Informational: it never decides who may book.
_Avoid_: Size, seats, headcount

**Equipment**:
The items a **Room** provides for the people using it, such as a projector or whiteboard. One plain comma-separated text value, printed as it is stored. Informational: it never decides who may book.
_Avoid_: Facilities, amenities, features

**Restricted room**:
A **Room** that only **Staff** and **Administrator** users may book.
_Avoid_: Special room, private room, premium room

### Bookings

**Booking**:
One **User**'s claim on one **Room** for an interval on a date. Its start and end fall on 30-minute boundaries, and its duration is calculated from them rather than chosen.
_Avoid_: Reservation, slot, timeslot, session, event

**Duration limit**:
The configured shortest and longest permitted **Booking** length. A **Booking** outside it is refused, and every **Room** shares the same limits.
_Avoid_: Slot length, time limit, quota

**Booking horizon**:
The furthest a **Booking** may start from now. A start in the past, or beyond the horizon, cannot be booked.
_Avoid_: Lead time, booking window, lookahead

**Campus timezone**:
The single local clock in which **Bookings** are entered, displayed and judged. It is the same for every **User**.
_Avoid_: User timezone, local time, server time

**Occupied**:
A **Room** is occupied during an interval when a **Booking** covers any part of it. This is all another **User** may learn about a **Booking** that is not theirs.
_Avoid_: Busy, taken, reserved

**Available**:
A **Room** is available during an interval when no **Booking** covers any part of it.
_Avoid_: Free, open, vacant

**Cancelled booking**:
A **Booking** its **User** released before its end. It no longer occupies its **Room** and cannot be cancelled again.
_Avoid_: Deleted booking, voided booking, removed booking

**Ended booking**:
A **Booking** whose end time has passed without being cancelled. It remains as the record that the **Room** was held.
_Avoid_: Closed booking, completed booking, expired booking, past booking

**Double booking**:
Two **Bookings** on the same **Room** whose intervals overlap, meaning each starts before the other ends. A booking that starts exactly as another ends is not a double booking, and a double booking is never accepted.
_Avoid_: Conflict, clash, collision

**Personal overlap**:
Two **Bookings** held by the same **User** whose intervals overlap, regardless of **Room**. It is never accepted.
_Avoid_: Personal clash, personal conflict, being in two places
