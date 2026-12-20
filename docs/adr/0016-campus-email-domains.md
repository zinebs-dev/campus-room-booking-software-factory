# Campus email domains are matched exactly

_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._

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
- An address on neither domain cannot hold an account at all — not by registering, and not
  by administrator creation — so the campus cannot use this version to host an outside
  collaborator.
- The check belongs with the other startup and creation-time checks rather than in a form
  validator, because the administrator path and the public path must agree on what "campus"
  means.
- Accepting `uae.ac.ma` for administrator-created accounts means a staff member can be given
  an account without ever proving the address themselves, which is why the `ADMIN` verifies
  the person outside the app (ADR-0001).
