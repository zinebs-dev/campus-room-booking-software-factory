# User switcher replaces accounts, sign-in and activation

_Supersedes [ADR-0001](0001-identity-and-role-based-access.md), [ADR-0014](0014-user-administration.md), [ADR-0016](0016-campus-email-domains.md), [ADR-0019](0019-self-registration-replaces-expired-activation-link.md) and [ADR-0020](0020-bootstrap-administrator-from-environment.md)._

The app knows who is booking through a **User switcher**: a control on every page that lists the seeded **Users** and stores the choice in the HTTP session as the **Current User**. A **User** has only a name and exactly one **Role**, either **Student** or **Staff**. There is no email address, no password, no account, no activation, no sign-in form, no self-registration, no Administrator and no Spring Security.

Picking a User is a client choice, not a credential. Nothing proves that the person at the keyboard is the User named, and the app treats the choice as the whole of identity. This limitation is accepted on purpose for this instructor-approved demo: the switcher is not a security mechanism, and no authorisation decision may pretend that it is one. Every authorisation decision is a Role check on the Current User, never a check against a particular User.

The roster is seed data, like the Room catalogue: three Students and one Staff member in a fixed seed order, identical in every environment and every test. Until somebody picks a User, the Current User is the first Student in the seed order. No screen creates, edits, deletes or changes the Role of a User, and no path mints a privileged identity.

The restricted-room rule is enforced as a Role check on the Current User. A Student attempting to book a Restricted room is refused with a message that names the restriction, distinguishable from field validation and from the Double booking refusal, and the requested date and times stay in the form. Staff members book any Room, including a Restricted room, without ceremony. A Restricted room stays visible in the day view to every User, marked staff only. Capacity and Equipment never decide who may book; only the `restricted` flag and the Current User's Role are consulted. The restriction governs who may create a Booking, not who may keep one, and ownership of a Booking is fixed at creation (ADR-0008).

Checks run in a fixed order — field validation, then restricted room, then Double booking (ADR-0026) — so a Student's refused request for a Restricted room never reveals who or what occupies it.

## Considered Options

- **Real accounts with passwords, removing only registration and activation.** Rejected by the instructor constraint: real user accounts and passwords are out of scope; use a simple user switcher.
- **A free-text booker name typed on each booking.** Rejected: there is no stable identity to hold booker-only cancellation, no Role to enforce the restricted-room rule, and "who has this room" becomes unreliable.
- **Keep Spring Security in front of a switcher.** Rejected: it layers an authentication framework over a deliberate client choice that authenticates nobody, and invites the code to treat the choice as proof.
- **Keep the Administrator Role without user administration.** Rejected: every power the Role carried was user administration, which is gone. Two Roles remain, Student and Staff.

## Consequences

- Every page carries the switcher; picking a User affects that session only, and another session is unaffected.
- Anyone can act as any User, including Staff. This is the accepted price of the demo and must not be described as secure in the app or the docs.
- A User holds exactly one Role: Student or Staff. There is no role ladder and no Administrator.
- There are no passwords, hashes, activation links, email addresses, mail domains, bootstrap credentials, startup credential checks or Spring Security dependency; no credential exists to recover, view or reset.
- The Booking code receives the Current User from the identity boundary; authorisation is a Role check on that User.
- Ownership never changes and nobody but the booker may cancel (ADR-0008).
- A stable User row is still needed by future work on booker-only cancellation and the restricted-room rule; seeding a fixed roster is cheaper and more predictable than any account path.

## What it takes over from superseded ADRs

- **ADR-0001**: every User has exactly one Role; booking permission follows the Role (a Student may book any Room that is not a Restricted room; Staff may book any Room, including a Restricted room); the restricted-room refusal names the restriction and is distinguishable from field validation and the Double booking refusal; the Restricted room stays visible and marked staff only; authorisation is expressed as a Role check, never a check against a particular User; booking code receives an already-identified User; ownership of a Booking is fixed at creation.
- **ADR-0014**: the User roster is fixed seed data; no screen lists, searches, creates, edits, deletes or re-roles a User; User rows are never deleted; a Role change never rewrites existing Bookings.
- **ADR-0016**: nothing carries over. There is no email address at all, so no campus email domain and no domain check exist.
- **ADR-0019**: nothing carries over. There is no Activation link and no self-registration.
- **ADR-0020**: nothing carries over. There is no Administrator and no bootstrap credential; the timezone startup check (ADR-0011, ADR-0017) is unaffected and remains.
