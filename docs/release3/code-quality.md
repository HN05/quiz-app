# Code Quality

## Purpose and Scope
This document explains how the team practises code quality for the Quiz App. The guidelines apply to every module (`core`, `persistence`, `rest`, `ui`, `ui-util`) and the supporting scripts in the project root.

## Architecture and Responsibilities
- `core` contains the domain model and business rules. Classes enforce their own invariants (for example, `Quiz` rejects null or empty state) so the rest of the system can rely on valid objects.
- `persistence` implements file based storage through `QuizStorage`. It depends on `core` interfaces only.
- `rest` exposes the domain through HTTP endpoints on `/quizzes`. The controller delegates to `QuizBackendService`, which in turn uses `QuizStorage`.
- `ui-util` and `ui` provide the JavaFX user interface and helper components.
Dependencies flow outward: `rest`, `persistence`, `ui`, and `ui-util` depend on `core`, while `core` stays free of framework and infrastructure concerns. The `report-aggregate` module is a build time helper that gathers reports across modules.

## Coding Style and Formatting
- We follow Google Java Style. Spotless is configured with `google-java-format`, and we launch `mvn spotless:apply` locally before committing.
- `.vscode/java-formatter.xml` keeps the IDE aligned with the Maven formatter. Maximum line length is 120 characters.
- We prefer small, focused methods, explicit naming, and immutable data transfer where possible (for example, using `record` or defensive copies).
- JavaDoc is the primary documentation mechanism. Public types and methods shall have up‑to‑date JavaDoc describing purpose, parameters, return values, exceptions, invariants, and usage notes. Inline comments are used sparingly to clarify non‑obvious intent or trade‑offs; do not restate what the code already expresses.

## Static Analysis
Running `mvn verify` triggers the automated checks:
- `maven-checkstyle-plugin` with `google_checks.xml` evaluates both main and test sources and fails the build on violations.
- `spotbugs-maven-plugin` runs with HTML output and a narrow suppression list in `config/spotbugs/exclude.xml`. Remaining warnings must be addressed or suppressed with a clear justification.
Spotless does not run automatically; developers are responsible for running `mvn spotless:apply` (or `mvn spotless:check`) before opening a pull request.

## Testing and Coverage
- Coverage policy: Minimum 80% line coverage per module at submission. This is a review gate; the Maven build does not enforce thresholds automatically. Attach the aggregated JaCoCo report in the PR and call out any intentional gaps with a follow‑up task.
- Scope: Unit tests (JUnit Jupiter) across all modules; TestFX for JavaFX flows; integration tests in `persistence`. Tests live under `src/test/java` in each module.
- Execution: Run `mvn verify` at `quiz-app/` to execute tests and generate reports. Aggregated coverage is written to `jacoco/index.html` at the repository root.
- See `docs/release3/tests.md` for execution details, report locations, and manual regression steps.

## Error Handling and API Behaviour
- Input is validated as close as possible to the point it enters the system. Domain constructors in `core` reject null or empty values.
- The REST API exposes `/quizzes` without versioning. `QuizBackendController` returns `ResponseStatusException` for missing resources (404) and propagates storage errors as 400 or 500 level responses. There is currently no global `@RestControllerAdvice`; improvements such as consistent error envelopes must be implemented explicitly when needed.
- Clients are expected to send and receive the `core.Quiz` representation. Mapping responsibilities stay in the controller/service layer.

## Workflow and CI
- Before pushing code, contributors run `mvn spotless:apply` and `mvn verify` (or `python3 verify.py`) to ensure formatting, static analysis, and tests all pass.
- Merge readiness: `mvn verify` green, JaCoCo line coverage ≥ 80% per module (review gate) and the aggregated coverage report (`jacoco/index.html`) is attached or referenced in the PR.
- CI status: There is no active GitHub Actions workflow. Planned steps are documented in `.github/workflows/cicd.txt`.

## Logging and Observability
- We rely on the default logging supplied by Spring Boot and JavaFX modules. Additional logging is added case by case to aid debugging, and sensitive information (passwords, tokens, personal data) must never be logged.
