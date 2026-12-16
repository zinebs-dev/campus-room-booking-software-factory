# Room equipment is comma-separated text; the seed catalogue holds eight rooms

_Clarifies [ADR-0009](0009-room-catalogue-is-fixed-data.md): the `equipment` field's format and the size of the seeded catalogue._

A **Room**'s equipment is one plain comma-separated text value — `"projector, whiteboard"` —
displayed as it is stored. It is not a list of records, not a set of known items, and nothing
parses, counts, validates or queries it. Like `name`, `building` and `capacity` it exists so a
person can choose a room, and the only field any booking rule reads remains `restricted`
(ADR-0009).

The seed catalogue contains eight **Rooms**, three of them **Restricted rooms**. Adding,
renaming, reclassifying or removing a Room stays a seed or migration change shipped with a
release (ADR-0009); nothing in this decision gives the app a screen to do it.

## Seed catalogue

| name | building | capacity | equipment | restricted |
|---|---|---|---|---|
| Salle A1 | Bloc A | 30 | projecteur, tableau blanc, Wi-Fi | no |
| Salle A2 | Bloc A | 40 | projecteur, tableau blanc, climatisation | no |
| Salle B1 | Bloc B | 20 | tableau blanc, prises électriques, Wi-Fi | no |
| Salle de travail 1 | Bibliothèque | 8 | tableau blanc, prises électriques | no |
| Amphi 1 | Bloc principal | 150 | projecteur, système audio, climatisation | no |
| Labo informatique 1 | Bloc C | 25 | postes informatiques, projecteur, climatisation | yes |
| Salle de réunion | Administration | 12 | écran interactif, visioconférence, Wi-Fi | yes |
| Salle des professeurs | Administration | 15 | projecteur, Wi-Fi, climatisation | yes |

## Considered Options

- **A structured equipment list** (a room-to-item table, or an enum of known items).
  Rejected: it implies filtering and maintenance, which ADR-0015 excludes, and it makes a
  display-only field into data someone must curate.
- **Free text without a separator convention.** Rejected: the day view must print the value,
  and two rooms would end up displaying "Projector; Whiteboard" and "whiteboard, projector"
  with nothing to say which is intended.
- **Leaving the catalogue's size open until implementation.** Rejected: every environment
  seeds the same catalogue (ADR-0009), so its size and the number of Restricted rooms are
  facts the tests and the seed share.

## Consequences

- A Room's equipment can only change by editing the seed and shipping a release, like every
  other catalogue field.
- Because nothing validates the value, a malformed seed value is a data error visible on the
  day view rather than a startup failure; the seed is the place to keep it tidy.
- Three of the eight Rooms are Restricted, so the "Students cannot book a Restricted room"
  test has rows to depend on in every environment (ADR-0009).
- The field's format does not affect the booking rules at all: no rule may read `equipment`,
  which keeps ADR-0009's "bookable by role, never by contents" true by construction.
