# Campus room booking

A small Spring Boot web app to view, book and cancel campus rooms.

## Commands

- `cd booking && ./mvnw verify` (compile and run all tests; `mvnw.cmd verify` on Windows)
- `cd booking && ./mvnw spring-boot:run` (start the app on http://localhost:8080)

## Rules

- Java 21, Spring Boot, Thymeleaf, Spring Data JPA, H2. Use `jakarta.*` imports, not `javax.*`.
- Organise code by feature (room, booking), not by layer.
- Use the terms defined in `GLOSSARY.md`, exactly, in class and method names too.
- Write a failing test before any code.
- Run `./mvnw verify` before every commit.
- Never delete or weaken an ADR or a test without asking.
- The Spring Boot project lives in `booking/` (pom.xml, src/, mvnw). Run all Maven commands from there.

## Agent skills

### Issue tracker

Issues and specs live as GitHub issues, managed with the `gh` CLI. See `docs/agents/issue-tracker.md`.

### Domain docs

Single-context layout: one `GLOSSARY.md` and `docs/adr/` at the repo root. See `docs/agents/domain.md`.