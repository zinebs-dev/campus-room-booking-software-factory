# Bookings start in the future and no more than 30 days ahead

A booking may be created only if its start is still in the future and no more than 30 days away; the 30-day horizon is configuration, like the duration limits. A booking that has already started is not invalidated or shortened — it keeps occupying its room until its end. Moving the horizon changes what can be created next, never what already exists.

## Considered Options

- **No horizon.** Rejected: a room can be claimed a year out by the first person to think of it, and "what is free" stops being a useful answer.
- **Bookings capped by the teaching term.** Rejected: it requires a term calendar in the domain, an admin screen to maintain it, and a rule that silently changes on a date nobody configured.
- **Allow starts up to and including "now",** i.e. only reject strictly past dates. Rejected as a distinction without a purpose: a start in the same minute is unusable, and the room should be offered to someone who can actually arrive.

## Consequences

- Validation needs the current time, which makes "now" part of the booking rule — so the clock's timezone is a decision, not an implementation detail.
- The horizon is checked at creation only; a booking never becomes invalid by ageing, and the app must not treat an in-progress booking as free.
- A test that books "31 days ahead" depends on the configured horizon; changing the configuration must not silently rewrite the meaning of existing tests.
