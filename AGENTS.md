# Campus room booking

A small Spring Boot web app to view, book and cancel campus rooms.

## Commands
- `./mvnw verify` (compile and run all tests; `mvnw.cmd verify` on Windows)
- `./mvnw spring-boot:run` (start the app on http://localhost:8083)

## Rules
- Read docs/instructor-constraints.md first: it overrides the spec and ADRs.
- Java 21, Spring Boot, Thymeleaf, Spring Data JPA, H2. Use jakarta.* imports, not javax.*.
- Out of scope: real accounts and passwords (use a user switcher), deployment, payments, mobile, polished design.
- Organise code by feature (room, booking), not by layer.
- Use the terms defined in GLOSSARY.md, exactly, in class and method names too.
- Write a failing test before any code.
- Run ./mvnw verify before every commit.
- Never delete or weaken an existing test or ADR without asking.

## Agent skills

### Issue tracker

Issues and specs live as GitHub issues, managed with the `gh` CLI. See `docs/agents/issue-tracker.md`.

### Domain docs

Single-context layout: one `GLOSSARY.md` and `docs/adr/` at the repo root. See `docs/agents/domain.md`.