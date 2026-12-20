# Double booking is refused inside a per-Room serialized transaction

_Supersedes [ADR-0010](0010-overlapping-bookings-refused.md)._

A **Double booking** is two **Bookings** on the same **Room** whose intervals overlap, meaning each starts before the other ends. The later request is refused. A Booking that starts exactly as another ends is accepted, with no buffer, and the rule has no exception for any Role. A **Cancelled booking** no longer occupies its Room and does not block a new Booking.

Embedded H2 has no exclusion constraint and no range type, and a `CHECK` constraint cannot read other rows. The rule is therefore enforced once, in the application, and not twice. This ADR replaces ADR-0010's "enforced twice, the database is the last word" with: **enforced once, inside a per-Room serialized transaction**. Creating a Booking runs in one transaction that first takes a write lock on the Room's row (`SELECT ... FOR UPDATE`, through Spring Data JPA `@Lock(PESSIMISTIC_WRITE)`), then queries the Room's un-cancelled Bookings for an overlapping interval, then inserts. Two requests racing for the same Room serialize on that row: the second waits for the first to commit, then sees its Booking and is refused. With only one overlap rule in the product (Personal overlap is dropped, ADR-0027), there is exactly one lock to take and no lock-ordering deadlock.

Checks run in a fixed order: field validation, then the restricted-room rule (ADR-0024), then this overlap check, so a Student's refused request for a Restricted room never reveals who or what occupies it.

A refusal names the interval that occupies the Room, re-renders the form with the requested date and times intact and that Room's Occupied bands beside it, and is a distinct message from field validation and from the restricted-room refusal. The app never adjusts the requested interval, never books the nearest free interval and never suggests free gaps; every retry is a new, explicit request by the User.

The rule is proven by three kinds of test, in this order: plain JUnit tests of the overlap predicate (touching intervals allowed, cancelled Bookings ignored), one MockMvc test of the refusal naming the occupying interval, and a deterministic concurrency test that is red against a check-only implementation and green with the Room row lock, verified on the H2 version the project uses. If the concurrency test cannot be made deterministic and reliable, it is reported rather than kept flaky.

## Considered Options

- **Application check with no lock.** Rejected: two racing requests both pass the overlap query and both insert, which is exactly the double booking the rule exists to prevent.
- **Slot-expansion table with a unique key on (Room, 30-minute slot).** Considered as the portable database constraint: each Booking writes its grid slots and a duplicate slot is rejected. Rejected as heavier than this product needs: a second table and entity, slot rows written and removed on every Booking and cancellation, and the guarantee still only covers writes that go through slot rows.
- **H2 `BEFORE INSERT` Java trigger.** Rejected: an H2-specific Java class named in `schema.sql`, hard to read and to test, and its check is still a query.
- **`SERIALIZABLE` isolation with retry.** Rejected: H2's snapshot isolation is coarse and version-sensitive, and a serialization failure that looks like a bug would need a retry loop.
- **Database exclusion constraint.** Not available on H2; this is why the enforcement moved into the locked transaction.

## Consequences

- The guarantee is "enforced once, inside a per-Room serialized transaction": every creation path must go through the locked service. A raw insert into the `booking` table that bypasses the service can still store a Double booking.
- All creations for one Room serialize on the Room row; throughput is bounded by transaction duration, and Rooms do not contend with each other.
- The overlap query and the lock live in the same transaction, or the lock protects nothing.
- Cancellation writes a marker on the existing row instead of deleting it (ADR-0008); the overlap query must exclude cancelled rows, or a released interval would keep blocking new Bookings.
- The old database-constraint seam (persisting two overlapping rows directly and expecting the second to be rejected) no longer exists; the deterministic concurrency test replaces it.
- If the concurrency test cannot be made deterministic, the rule is reported to the user instead of being backed by a flaky test.
- The guarantee assumes the READ_COMMITTED isolation level; the concurrency test proves it on the H2 version used.

## What it takes over from ADR-0010

- Intervals overlap when each starts before the other ends; a Booking starting exactly as another ends is not a Double booking.
- The later request is refused; the rule has no exception for any Role.
- A Cancelled booking no longer occupies its Room and does not block a new Booking.
- A refusal names the interval that occupies the Room and reaches the User as a clear, specific message distinguishable from field validation and from the restricted-room refusal.
- The requested date and times stay intact in the form on refusal, with that Room's Occupied bands shown beside it.
- The app never adjusts the requested interval on the User's behalf; every retry is a new, explicit request.
