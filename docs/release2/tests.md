### Approach to Testing

Our project uses several quality assurance tools, all configured through Maven (`pom.xml` in the root module).
- **Unit Testing (JUnit 5):**
  - Managed via `maven-surefire-plugin`.
  - All tests in `core`, `ui` and `persistence` run automatically, and the build fails if tests fail.
  - `ui` additionally uses **TestFX** and **Hamcrest** for testing JavaFX interactions.
- **Checkstyle:**
  - Plugin: `maven-checkstyle-plugin`.
  - Configuration: `google_checks.xml` with `failsOnError=true`.
  - Purpose: enforces Google Java Style consistently across modules.
- **SpotBugs:**
  - Plugin: `spotbugs-maven-plugin`.
  - Configuration: produces HTML reports, with rules refined by `config/spotbugs/exclude.xml`.
  - Purpose: detects common programming errors such as null pointer risks and resource leaks.
- **Spotless:**
  - Plugin: `spotless-maven-plugin`.
  - Configuration: automatically reformats code using `googleJavaFormat`.
  - Purpose: ensures consistent formatting and reduces manual style corrections.
- **JaCoCo:**
  - Plugin: `jacoco-maven-plugin`.
  - Configuration: generates both module-level and aggregated coverage reports in the `verify` phase.
  - Purpose: monitors test coverage across all modules.
**Summary:**
All tools are integrated in the Maven build lifecycle. This means:
- Style violations → fail the build (Checkstyle, Spotless)
- Logical bugs → reported and can block merges (SpotBugs)
- Missing/failed tests → fail the build (JUnit + Surefire)
- Insufficient coverage is visible in reports (JaCoCo)
This setup ensures that `core`, `ui`, and `persistence` remain consistent, reliable, and maintainable throughout development.

## Test coverage
### Core
* QuizSession.java 69%
* Question.java 88%
* Option.jav 88%
* Quiz.java 100%
### Ui

### Persistance
* QuizPersistence.java 72% test-coverage
