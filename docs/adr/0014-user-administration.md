# User administration is a list, a search, and a role change

_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._

An administrator screen lists every user with their email, role and activation status, allows searching by email, changes a role between `STUDENT` and `STAFF`, creates an account from an email address plus a role, and resends the activation email to an account that was created by an administrator and never activated. Nothing else is offered: no user can be deleted, and no administrator can view or reset anyone's password. A promotion keeps the existing account, password and booking history, and sends no new mail.

## Considered Options

- **A form where the administrator types an exact email address**, with no list. Rejected: the administrator cannot see who exists, so a typo creates a duplicate and "does this person already have an account?" is answered by guessing.
- **Deleting users.** Rejected: bookings refer to their user, and deleting one either orphans or erases history. Demotion to `STUDENT` is revocation, and it keeps the record.
- **Administrator password reset.** Rejected: it contradicts ADR-0001, where no one but the user knows their password; a reset is a transfer of the credential.
- **Sending a fresh activation email on promotion.** Rejected: the person already has a working password, so a new link would only create a second way in.
- **Letting an administrator mint another administrator.** Considered and declined: the project fixed a single administrator at the outset, and the cost — an unrepairable lockout if that account's password is lost — is accepted deliberately rather than by omission.

## Consequences

- Activation status is now a fact the administrator depends on, so it has to be visible and the resend has to be repeatable without issuing two live links.
- Because user rows are never deleted and never change identity on promotion, the user list only grows and every booking keeps pointing at a real person.
- A role change does not touch existing bookings: a `STAFF` member demoted to `STUDENT` keeps the future bookings they already hold, including in restricted rooms. Ownership of a booking is fixed at creation, and cancelling is the booker's alone (ADR-0008).
- Role changes stop at `STUDENT` and `STAFF`. The bootstrap account is the only administrator the app will ever have: losing access to it cannot be repaired from inside the app, and recovery needs an operator with database or environment access. This is a decided limitation, not an oversight — minting administrators is not an obvious fix to add without reopening this ADR.
