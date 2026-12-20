# Forgotten passwords are out of scope for this version

_Superseded by [ADR-0027](0027-core-scope-five-stories.md)._

_Extends [ADR-0015](0015-out-of-scope.md): one more thing this version deliberately does not do._

A **User** who forgets their password has no in-app way to regain access in this version.
There is no "forgot password" flow, no recovery email, no security questions and no
administrator reset — the last of these is already excluded by ADR-0001 and ADR-0014, where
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
