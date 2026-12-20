# Registering again replaces the Activation link of an inactive account

_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._

_Clarifies [ADR-0001](0001-identity-and-role-based-access.md): what a self-registered User does when their Activation link expires._

A person who self-registered and never activated may self-register again with the same email
address. The account is the one that already exists — not a second account — and the new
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
  the older email finds it dead — the newest link is the only way in.
- Only the mailbox holder can drive this, which keeps ADR-0001's rule that no one but the
  User ever knows the password.
- The account row keeps its creation identity, so once activated its Booking history and role
  are unaffected by however many registrations preceded it.
