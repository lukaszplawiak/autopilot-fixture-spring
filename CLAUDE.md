# CLAUDE.md

This file guides Claude Code (and the autopilot plugin's agents) in this repository: a minimal Maven multi-module
Spring Boot product, made to run the autopilot plugin outside the repository it is built in (incident-platform,
backlog #0-350).

## Commands

```bash
# Build and test everything, with JaCoCo's report and its 60% line check per module
./mvnw verify
# One module (-am: the shared module `core` from this tree, never from ~/.m2)
./mvnw test -pl api -am
./mvnw test -pl core -am -Dtest=QuoteCalculatorTest
./mvnw test -pl core -am -Dtest=QuoteCalculatorTest#sumsTheLines
# Run the API on :8080
./mvnw spring-boot:run -pl api -am
# The autopilot session's settings, generated from the plugin's core and .factory/: after changing an input or
# .claude/settings.json, write them; CI runs --check
plugins/autopilot/bin/autopilot-settings
# The plugin's pinned copy (.factory/plugin.pin); after moving the pin, write it again and commit; CI runs --check
plugins/autopilot/bin/autopilot-vendor
```

**A test run in an autopilot session:** `./mvnw -q test -pl <module> -am -Dtest=<Class>`, or
`./mvnw -q verify -pl <module> -am`, one command as it is. Under `-q` a passing run prints nothing; for more, Read
`<module>/target/surefire-reports/<Class>.txt`. Never pipe or redirect Maven's output. What a session may never do
(skip the tests, add a build repository, plugin or dependency) is in `plugins/autopilot/rules/implementation.md`.

## Architecture

Two modules: `core` (the quote rules, plain Java, the shared module) and `api` (the Spring Boot application,
`POST /quotes`). Java 21, Spring Boot 3. The principles are `.ai/context/architecture.md`.

## This product, for the factory's agents

- **The item:** its section in `BACKLOG.md`; the queue: `.ai/plan/queue.md`.
- **A task's record:** `.ai/work/<item>/`, each file from its template in `.ai/work/_template/`.
- **An ADR:** `.ai/decisions/`, from `_template.md`, by `plugins/autopilot/skills/write-adr/SKILL.md`.
- **The rules:** the plugin's core rules in `plugins/autopilot/rules/`; this product's review dimensions in
  `.ai/rules/review/`; what no agent writes: `.ai/rules/protected-paths.md`.

### The factory's general words, in this product

The plugin's rules speak in general words; here:
- **a customer**: none. This product has no user, account or tenant, and stores nothing; "data isolation between
  customers" and "a customer's status" do not apply;
- **the operator** and **the operator's API**: none;
- **the shared security chains**: none (no authentication);
- **a message**, its **contract** and its **consumer**: none; the API's contract is `POST /quotes`'s request and
  answer;
- **a shared module holding code** is `core`; there is no build-only parent module (the root `pom.xml` is the parent);
- **the build's skip flags** are the ones `plugins/autopilot/profiles/spring-boot/hooks/guard-maven.sh` refuses.

## Conventions

- **Commits:** Conventional Commits with the module as scope: `fix(core): ...`, `feat(api): ...`, `docs: ...`; the
  plugin's pin and settings are `ci(autopilot): ...`. The message's format is `plugins/autopilot/rules/commit-format.md`.
- **Branches of the owner:** `fix/`, `feat/`, `refactor/`, `docs/`, `ci/` or `perf/`, then the numbers of the backlog items
  the change works on, if any, then a short name (`fix/0-1-discount-range`).
- **The owner's ship step:** `/autopilot:ship`, after a review; work reaches `main` by a pull request.
- **Tests:** `<Class>Test` beside its package under `src/test/java`; JUnit 5 and AssertJ in `core`, `@WebMvcTest`
  in `api`. JaCoCo's `check` needs 60% of a module's lines in `verify`.
- **Backlog:** `TODO` comments cite an item (`backlog #0-N`); add it to `BACKLOG.md` first.
