# Quiz App

[Open repository in Eclipse Che](https://che.stud.ntnu.no/#https://git.ntnu.no/IT1901-2025-groups/gr2503)

> [!IMPORTANT]
> Java and Maven are pinned through SDKMAN. Run `sdk env install` once to download them, and `sdk env` in every new shell before building or running the app.

## Overview
Quiz App lets you build, play, and manage quizzes through a JavaFX desktop client and a Spring Boot REST API. The project is a multi-module Maven build:

- **`core`** – domain models (`Quiz`, `Question`, `Option`) and validation logic.
- **`ui-util`** – shared services such as `QuizFactory` and the `QuizSession` singleton.
- **`persistence`** – JSON storage (`FileQuizStorage`, `QuizStorage`) based on Jackson.
- **`ui`** – JavaFX client with controllers, FXML, and TestFX UI tests.
- **`rest`** – Spring Boot backend exposing CRUD endpoints for quizzes.
- **`report-aggregate`** – gathers JaCoCo coverage from all modules.
- **`make-package`** – produces self-contained runtime images through the JavaFX Maven plugin.

Generated artefacts (for example `quiz-app/jacoco/`) are not committed.

## Documentation

### General
- [User stories](docs/userstories.md)
- [AI-assisted work log](docs/ai-tools.md)

### Release 1
- [Release 1 readme](docs/release1/readme.md)

### Release 2
- [Release 2 readme](docs/release2/readme.md)
- [Teamwork](docs/release2/teamwork.md)
- [Code quality](docs/release2/code-quality.md)
- [Workflow](docs/release2/workflow.md)
- [Work practices](docs/release2/work-practices.md)
- [Testing](docs/release2/tests.md)
- [Persistence design](docs/release2/persistence.md)

### Release 3
- [Release 3 readme](docs/release3/readme.md)
- [Challenges](docs/release3/challenges.md)
- [Code quality](docs/release3/code-quality.md)
- [Contribution guidelines](docs/release3/contribution.md)
- [REST service](docs/release3/rest.md)
- [Sustainability](docs/release3/sustainability.md)
- [Teamwork](docs/release3/teamwork.md)
- [Testing](docs/release3/tests.md)

## Getting Started

### Prerequisites
- Java `23.0.1-tem` (managed by SDKMAN)
- Maven `3.9.11` (managed by SDKMAN)
- Python 3 (optional, powers helper scripts)

After installing SDKMAN, run `sdk env install` (first time) and `sdk env` whenever you open a new terminal.

### Quick start (scripted)
```bash
sdk env install    # once per machine
sdk env            # every new shell
python3 run.py
```
`run.py` builds the project (skipping tests), starts the Spring Boot backend, and launches the JavaFX client. The REST API becomes available at `http://localhost:8080/quizzes`. Stop the services with `Ctrl+C`.

### Manual run
1. `sdk env` (after the initial `sdk env install`).
2. `cd quiz-app`
3. `mvn clean install`
4. Terminal A:
   ```bash
   cd rest
   mvn spring-boot:run
   ```
5. Terminal B (from repo root):
   ```bash
   cd quiz-app/ui
   mvn javafx:run
   ```
6. The desktop client loads quizzes from `quiz-archive/`. The REST service stores quizzes under the user-specific directory described below.

## Using the Application

### Desktop client
1. Choose **Load quiz** to pick `quiz-archive/test.json` or another quiz file.
2. Press **Play quiz** to answer questions; the UI shows feedback and score updates between questions.
3. Select **Create quiz** to author new quizzes. Provide question text, four options, select the correct option, and press **Add question**. Save the final quiz to the archive directory so it appears in later sessions.

### REST API
Endpoints are served from `http://localhost:8080/quizzes` while the backend is running.

| Method & path | Description |
| --- | --- |
| `GET /quizzes` | Lists quiz names persisted by the backend. |
| `GET /quizzes/{quizName}` | Returns the quiz with the given name, or HTTP 404 if missing. |
| `PUT /quizzes/{quizName}` | Creates or replaces a quiz. Supply the full quiz JSON in the request body. Returns HTTP 204. |
| `DELETE /quizzes/{quizName}` | Deletes a quiz. Returns HTTP 204 on success or HTTP 404 if the quiz does not exist. |

## Data Storage
- The JavaFX client reads and writes JSON files in the repository’s `quiz-archive/` folder. A starter quiz (`test.json`) is included.
- The REST service persists quizzes to the OS-specific application data directory resolved by `AppDirs`, creating it if missing:
  - macOS: `~/Library/Application Support/QuizApp/quiz-archive`
  - Linux: `~/.local/share/QuizApp/quiz-archive`
  - Windows: `%APPDATA%\QuizApp\quiz-archive`
- Automated tests rely on temporary directories (`@TempDir`) and do not touch either location.

## Helper Scripts
- `run.py` – builds the project (skipping tests), launches the REST backend, then starts the JavaFX UI.
- `verify.py` – runs `mvn clean verify` and exits if Checkstyle still reports warnings.
- `jacoco.py` – executes the full Maven verify phase and opens `quiz-app/jacoco/index.html`.
- `format.py` – applies Spotless formatting and (optionally) Checkstyle checks.
- `package.py` – calls `mvn clean package -DskipPackage=false` to produce a runtime image in `quiz-app/make-package`.

Run all scripts from the repository root with the SDKMAN environment active.

## Packaging
- `python3 package.py` builds a platform specific runtime image under `quiz-app/make-package/target/`.
- Manual command:
  ```bash
  cd quiz-app
  mvn -pl make-package -am clean package -DskipPackage=false
  ```
  The JavaFX Maven plugin writes the final image to `quiz-app/make-package/target/quiz-ui`.

## Testing and Quality

### Running tests
- `cd quiz-app && mvn test` – unit and integration tests across modules.
- `cd quiz-app && mvn verify` – full quality gate (tests, Spotless, Checkstyle, SpotBugs, JaCoCo).
- `python3 verify.py` – convenience wrapper that fails fast on remaining Checkstyle warnings.

Headless TestFX UI tests rely on the Monocle driver configured via the module POMs.

### Code quality tools
- `mvn spotless:apply` – auto-format Java sources.
- `mvn checkstyle:check` – enforces Google Java Style (`config/checkstyle/google_checks.xml`).
- `mvn spotbugs:check` – static analysis using the exclusions in `config/spotbugs/exclude.xml`.

### Coverage
The `report-aggregate` module generates an aggregated JaCoCo report at `quiz-app/jacoco/index.html`. Run `mvn verify` (or `python3 jacoco.py`) to refresh the HTML after code changes.

## Repository Structure
```
├── docs
│   ├── ai-tools.md
│   ├── userstories.md
│   ├── release1/
│   ├── release2/
│   └── release3/
├── format.py
├── jacoco.py
├── package.py
├── quiz-app
│   ├── config/
│   ├── core/
│   ├── persistence/
│   ├── ui-util/
│   ├── ui/
│   ├── rest/
│   ├── report-aggregate/
│   ├── make-package/
│   └── pom.xml
├── quiz-archive
│   └── test.json
├── run.py
├── verify.py
└── readme.md
```

## Dependency Versions
| Component | Version | Notes |
| --- | --- | --- |
| Java (SDKMAN managed) | 23.0.1-tem | Declared in `.sdkmanrc`. |
| Maven (SDKMAN managed) | 3.9.11 | Declared in `.sdkmanrc`. |
| Spring Boot | 3.5.7 | Dependency in root `pom.xml`. |
| JUnit Jupiter | 6.0.1 | Shared test framework. |
| Jackson Databind | 3.0.1 | JSON serialisation. |
| JavaFX | 23.0.1 | Desktop UI toolkit. |
| TestFX | 4.0.18 | JavaFX UI testing. |
| Mockito | 5.20.0 | Mocking framework. |
| Spotless Maven Plugin | 3.0.0 | Auto-formatting. |
| Maven Checkstyle Plugin | 3.6.0 | Style enforcement. |
| SpotBugs Maven Plugin | 4.9.8.1 | Static analysis. |
| JaCoCo Maven Plugin | 0.8.14 | Coverage instrumentation. |
