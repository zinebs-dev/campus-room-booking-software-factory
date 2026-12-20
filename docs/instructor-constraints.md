# Instructor constraints (source: M. El Marouani's handout)

These constraints override any decision in the spec, ADRs or tickets. Where they conflict, the instructor wins.

## What we build
A small campus room-booking web app: view rooms and free slots, book a slot, prevent double bookings, cancel, and one rule for restricted rooms. About 4 to 6 core user stories.

## Out of scope (do not spend time on these)
- Real user accounts and passwords: use a simple user switcher.
- Deployment and hosting, payments, mobile apps, polished design.

## Stack
Java 21+, Spring Boot, Spring MVC + Thymeleaf (server-rendered), Spring Data JPA + embedded H2, Spring Validation, Maven, JUnit 5 and MockMvc.

## Workflow rules
- 6 to 12 tickets (more than 15 is too thin, fewer than 5 too thick); every ticket is a vertical slice with acceptance criteria, blockers and AFK or human in the loop.
- Every ticket has at least one end-to-end MockMvc test; business rules are plain JUnit tests.
- A change request arrives in week 4 and must go through the workflow: clarify, update decisions/spec/tickets, then build with tests and review.
- Never silently change code: trace changes in ADRs, spec and tickets.

## Known gap (code vs constraints)
The code currently uses PostgreSQL 17, Docker Compose and Testcontainers (ticket #2, ADR-0023).
The target is embedded H2. The migration is a dedicated ticket (see the ticket list).
Do not change the database, its dependencies or the test infrastructure outside that ticket.
Remove this section when the migration is merged.