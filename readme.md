# Quiz app

[Open repository in Eclipse Che](https://che.stud.ntnu.no/#https://git.ntnu.no/IT1901-2025-groups/gr2503)

> [!IMPORTANT]
> This app requires sdkman to be installed and activated, run `sdk man install`

## Content description
This is a quiz application that lets the user make and answer quizzes. We have three main moduels: core, ui and persistence. Core contains the quiz logic, Ui provides the JavaFX interface and Persistence loads and stores quizzes as JSON files.

## Links

### General
- [Userstories](docs/userstories.md)
- [AI-tools documentation](docs/ai-tools.md)


### Release 1
- [readme](docs/release1/readme.md)

### Release 2
- [readme](docs/release2/readme.md)
- [Teamwork](/docs/release2/teamwork.md)
- [Code-quality](docs/release2/code-quality.md)
- [Workflow](docs/release2/workflow.md)
- [Workpractices](docs/release2/work-practices.md)
- [Test coverage](docs/release2/tests.md)
- [Persistence](docs/release2/persistence.md)

## How to run
The app can be run by running this cmd `python3 run.py`
Alternatively you could do the build and run steps manually below
### Manually run
#### Activate env with sdkman
Run this to install dependencies: `sdk env install`
Run this to activate environment `sdk env`
#### Run mvn clean install
```sh
root/> cd quiz-app
root/quiz-app> mvn clean install
```
#### Run the javafx
```sh
root/quiz-app> cd ui
root/quiz-app/ui> mvn javafx:run
```
## How to play
Click 'load quiz' button on starting page to play a quiz.
Then select the quiz you want to play from the list.
It should already be populated with `test.json`
To create a quiz create the 'creat quiz' button, which will take you to a screen to create a quiz.

## Scripts
There are a variety of python scripts at the root to help automate some cmds, to run them simply type `python3 script.py`
> [!NOTE]
> sdkman needs to be activated

### Script list
- `run.py`: Compiles and runs the app as fast as possible, no checks like spotbugs or checkstyle
- `verify.py`: Runs all checks like spotbugs, checkstyle and tests
- `jacoco.py`: Runs all tests and opens the jacoco html file in the browser
- `format.py`: Runs autoformatting and spits out remaining formatting errors
- `autoformat.py`: Only runs autoformatting (used by pre-commit)
- `build.py`: Builds the project package and puts it in `quiz-app/package`

## Tests
For all tests do `cd quiz-app`
* Run all tests with `mvn test`
* Run quality checks, including tests, with `mvn verify`
* Run `mvn clean verify` to also remove earlier builds

### Code quality tools
Run `mvn checkstyle:check` for formatting and styling checks
Run `mvn spotbugs:check` for bug detection
Run `mvn spotless:apply` to try to autoformat

### Jacoco
The `report-aggregate` module is responsible for aggregating all the jacoco reports from the other modules. It will put the output in the jacoco folder at `quiz-app/jacoco` (will be created if not exists). Inside that folder there will be a html file [index.html](quiz-app/jacoco/index.html), which will show the coverage for the different modules. You need to run `mvn clean verify` first to genereate this report. To speed up this proccess we have create a script called `test.sh` which will generate jacoco report and open it, same procedure as `run.sh` see doc above


## Repository Structure
This repository contains the source code and documentation for the **Quiz App** project.
The main coding project is located inside the [`quiz-app`](quiz-app) folder.

The project is structured into three main modules:
- **core** – contains the domain logic of the application, including:
  - Data models for quizzes, questions and options.
  - Application model.
- **persistence** - contains the logic for how to store and load quiz files
- **ui** – contains the user interface, including:
  - Controllers connecting the UI to the core logic.
  - Other view helpers for controllers
  - FXML layouts for quiz screens.

### Project Tree
```sh
├── devfile.yaml
├── docs
│   ├── ai-tools.md
│   ├── release1
│   │   ├── images
│   │   ├── quiz-model.puml
│   │   └── readme.md
│   ├── release2
│   │   ├── images
│   │   ├── code-quality.md
│   │   ├── persistence.md
│   │   ├── quiz-model.puml
│   │   ├── readme.md
│   │   ├── teamwork.md
│   │   ├── tests.md
│   │   ├── work-practices.md
│   │   └── workflow.md
│   └── userstories.md
├── format.sh
├── quiz-app
│   ├── config
│   │   ├── checkstyle
│   │   └── spotbugs
│   ├── core
│   │   ├── pom.xml
│   │   ├── src
│   │   └── target
│   ├── jacoco (generated)
│   ├── persistence
│   │   ├── pom.xml
│   │   ├── src
│   │   └── target
│   ├── pom.xml
│   ├── report-aggregate
│   │   ├── pom.xml
│   │   └── target
│   └── ui
│       ├── pom.xml
│       ├── src
│       └── target
├── quiz-archive
│   └── test.json
├── readme.md
├── run.bat
├── run.sh
└── test.sh
```


## Dependencies Versions
In same order as they are specified in [pom](quiz-app/pom.xml)
| Dependency              | Version    |
| ----------------------- | ---------- |
| maven                   | 3.9.11     |
| java                    | 23.0.1-tem |
| spotbugs                | 4.9.3      |
| junit-jupiter           | 5.13.4     |
| jackson                 | 2.17.1     |
| javfx                   | 23.0.1     |
| testfx                  | 4.0.18     |
| hamcrest                | 3.0        |
| javafx-maven-plugin     | 0.0.8      |
| maven-compiler-plugin   | 3.14.0     |
| maven-surefire-plugin   | 3.5.3      |
| spotless-maven-plugin   | 2.43.0     |
| maven-checkstyle-plugin | 3.6.0      |
| spotbugs-maven-plugin   | 4.9.3.0    |
| jacoco-maven-plugin     | 0.8.13     |
