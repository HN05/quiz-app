// Chat-gpt
## Approach to Testing
This guide describes how to run and verify tests. For binding quality policy (coverage thresholds and merge requirements), see `docs/release3/code-quality.md`.

### Test Strategy
Our automated coverage spans four layers of the architecture:
- **Domain logic (`core` + `ui-util`):** fast JUnit 6 unit tests cover validation rules, quiz question order, and timing-based scoring. A shared helper (`core/DummyQuizData.java`) builds reproducible sample quizzes.
- **Persistence (`persistence`):** integration tests exercise `QuizStorage` against temporary files via `@TempDir`, checking happy paths and error handling (empty paths, null arguments, missing files, invalid JSON).
- **Desktop UI (`ui`):** headless TestFX suites drive `CreateQuizController` and `QuizPlayerController` through real FXML scenes, asserting dialog flow and score feedback.
- **REST backend (`rest`):** 

### Coverage Snapshot
The latest successful `mvn verify` (see `jacoco/index.html` at the repository root) produced the aggregated JaCoCo report below. Percentages already include the shared `ui-util` classes, because they are executed both by the unit tests and the TestFX flow tests.

Coverage policy: Minimum 80% line coverage per module at submission. This is a review gate; Maven does not enforce thresholds automatically.
| Area | Line | Branch | Notes |
| --- | --- | --- | --- |
| Domain logic (core + ui-util) | 85% | 67% | `QuizFactory`/`QuizSession` stay above 80%, and constructor guards remain fully covered. |
| Persistence | 83% | 50% | `FileQuizStorage` integration tests cover save/load plus all guard clauses. |
| JavaFX UI | 77% | 65% | Create and play flows are exercised end-to-end; `HomeController` is intentionally low because it only wires FXML navigation. |
| REST backend | 27% | 22% | Currently driven by manual smoke tests - automated coverage is planned for the next milestone.  |
Note: Maven does not enforce coverage thresholds. JaCoCo is attached during tests and reports are aggregated, but `mvn verify` does not fail on coverage regressions.

## Automated Test Suites
- **`quiz-app/core/src/test/java/core`**  
  `OptionTest`, `QuestionTest`, and `QuizTest` verify constructor contracts, equality semantics, immutability, and iterator behaviour. The suite relies on `DummyQuizData` for reproducible quizzes.
- **`quiz-app/ui-util/src/test/java/ui/util`**  
  `QuizFactoryTest` drives the editor workflow (index management, add/update/remove, illegal argument handling). `QuizSessionTest` resets the singleton between scenarios and asserts score progression, including the new `calculateScoreIncrement` timing curve.
- **`quiz-app/persistence/src/test/java/persistence/QuizStorageTest.java`**  
  Covers round-tripping quizzes to disk, null/empty argument validation, and verifies that unknown or invalid files return `Optional.empty()` from `load`.
- **`quiz-app/ui/src/test/java/ui`**  
  `CreateQuizTest` (TestFX) walks through the create-screen journey: validation alerts, editing existing questions, saving to disk, and checking the resulting file inside `FilePickerUtil.getSaveDir()`.  
  `QuizPlayerTest` loads the bundled `quiz.json` fixture, plays through all questions, and asserts per-question feedback plus the final score banner.
TestFX runs headless by default (`headlessTest=true`), using Monocle to emulate a framebuffer. Mockito and Monocle settings are appended to the UI module's Surefire `argLine`, so the suite runs headless locally.

## Quality Gates & Tooling
- **JUnit 6 + Maven Surefire 3.5.4** execute all suites when running `mvn verify`.
- **Code style & static analysis:** run during `verify` (Spotless, Checkstyle, SpotBugs); see `docs/release3/code-quality.md` for rules and fail conditions.
- **JaCoCo** attaches an agent in every module and aggregates the HTML report under `jacoco/` at the repository root.
- Review gate: 80% line coverage per module at submission (not enforced by Maven);

// Chat-gpt end
