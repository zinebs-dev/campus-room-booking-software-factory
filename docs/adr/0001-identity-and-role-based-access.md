# Identity and role-based access control

_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._

The app must know who is booking and must refuse restricted rooms to people who are not allowed to take them. Users therefore authenticate with an email address and password through Spring Security, and each user holds exactly one role — `STUDENT`, `STAFF` or `ADMIN` — which decides both what they may book and whether they may manage other users. The three roles form a ladder — `ADMIN` over `STAFF` over `STUDENT` — so a user never needs more than one. A user may not act without a role: public registration creates `STUDENT` accounts, and `STAFF` accounts come into existence only through an `ADMIN`.

An `ADMIN` assigns roles directly, after verifying the person outside the app; there is no request queue for staff access. Two actions cover this: create a new account with a role, or change the role of an existing account — a promoted `STUDENT` keeps their email, password and booking history.

Two paths create accounts, and both end at the same activation step. Self-registration accepts only an address on the campus email domain — personal providers and unknown domains are refused — and creates an inactive `STUDENT` account; registration itself collects nothing but the email address, so no password exists for an address whose ownership is unproven. **Administrator-created** accounts take an email address and a role. In both cases the app mails a single-use, time-limited activation link through Spring Mail — Mailpit locally, a real SMTP host in deployment — and the person activates through it. The link lives 24 hours, configurable; once used or expired it is dead, and an `ADMIN` may issue a fresh one for an administrator-created account without disturbing it. Until activation the `User` cannot sign in or book. The administrator never sees the link, never learns the password, and cannot transmit either: the link is the only proof that the address belongs to the person, and it exists precisely so that account creation never hands one person another person's credential. Passwords are stored only as hashes.

The first administrator is a bootstrap account. Its email and password come from environment variables, never from the source tree; it is created only when the database holds no administrator at all, and later startups leave it untouched — no re-creation, no reset. No registration path may grant `ADMIN`: public registration always produces a `STUDENT`. Once signed in, a user may change their own password, which is how the bootstrap administrator replaces the seeded value after the first login.

## Considered Options

- **Passwordless roster** (sign in by picking a seeded email, no password). Rejected: it identifies a user but authenticates nobody, so "I am staff" would be a claim the client makes about itself and the special-room rule would be advice rather than enforcement.
- **Free-text name per booking, no accounts**. Rejected for the same reason, plus it cannot answer "who has this room" reliably and leaves no one to hold a cancellation right.
- **Administrator as a capability flag on selected `STAFF` users** rather than a third role. Rejected because "may appoint staff" and "may book a special room" are different authorities that should not be granted by the same switch; keeping them as separate roles means granting one can never silently grant the other.
- **Student-requested elevation** (a pending request an administrator approves). Rejected as inventing a feature: the brief asks for staff-only rooms, not a request workflow, and a queue brings its own states and notifications.
- **Administrator-chosen initial passwords** instead of an activation link. Rejected because it makes one person's secret known to another and forces a password change on first sign-in anyway; the activation link gets the same result without anyone else holding the credential.
- **Emailed temporary password**. Rejected: a password in an email outlives the message, whereas an activation link stops working once used or once it expires.
- **First registered user becomes `ADMIN`.** Rejected: it is a public land-grab — whoever registers first on a fresh deployment owns the app — and it makes registration's meaning depend on database state.
- **Hardcoded bootstrap credentials, or re-seeding on every startup.** Rejected: a committed password is a published password, and resetting the account on each boot would quietly undo the administrator's password change and any later removal of that account.

## Consequences

- Every authorisation decision in the app is expressed as a role check, so new privileged behaviour must be attached to a role rather than to a user.
- `ADMIN` sits above `STAFF` in the hierarchy: an administrator is a staff member for booking purposes, and no user needs two roles.
- Authentication, password storage and session handling are Spring Security's responsibility, not the booking feature's; booking code receives an already-authenticated user.
- Activation links expire and are single-use, so account creation is two steps (create, activate) and a person whose link expired needs a new one without losing the account.
- Self-registration now proves ownership of the address before the account can be used, so the campus domain check and the activation link together decide who may hold a `STUDENT` account.
- No one but a user knows that user's password, which means password recovery is the user's own path and cannot be an administrator resetting it.
- The bootstrap credential exists only in the environment: it must never be committed, it is not re-applied after the first start, and the administrator is expected to change it — with no password-change path the seeded value would live forever.
- Because the seed runs only when no administrator exists, deleting or demoting the last administrator is not recoverable from inside the app; startup must refuse a state where an administrator is expected but absent.
