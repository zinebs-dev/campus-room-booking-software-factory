# Bootstrap administrator: environment or refuse startup

_Superseded by [ADR-0024](0024-user-switcher-replaces-accounts.md)._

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

- A fresh deployment without the two environment values fails fast, at boot, with the reason —
  not at the first administrator action.
- Both values must be supplied together; half a credential is a missing credential.
- Once an `ADMIN` exists, the environment file may lose the values without affecting the app,
  which is consistent with "the credentials are never reset by the app".
- The refusal is a startup check beside the timezone check (ADR-0011, ADR-0017), so an
  operator reads one place when a deployment will not start.
