# Campus Room Booking

Students and staff reserve campus rooms for a period of time, see what is free, and give rooms back when plans change.

## Language

### People

**User**:
A person who uses the app, identified by name only. Every **User** has exactly one **Role**. A **User** is chosen through the **User switcher** and is never authenticated.
_Avoid_: Account, member, person, signed-in user

**Role**:
The set of things a **User** is allowed to do. Either **Student** or **Staff**.
_Avoid_: Type, group, permission, level

**Student**:
A **User** who may book any **Room** that is not a **Restricted room**.

**Staff**:
A **User** who may book any **Room**, including a **Restricted room**.

**User switcher**:
The control that chooses the **Current User**. Picking a **User** is a client choice, not a credential: nothing proves that the person at the keyboard is the **User** named, and the app treats the choice as the whole of identity.
_Avoid_: Sign-in, login, authentication, impersonation

**Current User**:
The **User** the session currently names, and the **User** every action is attributed to. When nobody has been picked yet, it is the first **Student** in the seed order.
_Avoid_: Logged-in user, active user, session user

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
A **Room** that only **Staff** users may book.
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
