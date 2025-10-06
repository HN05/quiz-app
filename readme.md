# Quiz app 

[Open repository in Eclipse Che](https://che.stud.ntnu.no/#https://git.ntnu.no/IT1901-2025-groups/gr2503)

> [!IMPORTANT]
> This app requires sdkman to be installed

## Links

### General
- [Userstories](docs/userstories.md)

### Release 1
- [readme](docs/release1/readme.md)
- [AI-tools documentation](docs/release1/ai-tools.md)

#### Release 2
[readme.md](docs/release2/readme.md)
[AI-tools documentation](docs/ai-tools.md)
[Teamwork](/docs/release2/teamwork.md)
[Code-quality](docs/release2/code-quality.md)
[Workflow](docs/release2/workflow.md)
[Workpractices](docs/release2/work-practices.md)

##### Tests
For all tests do `cd quiz-app`
* Run all tests with `mvn test`
* Run quality checks with `mvn verify`
* Run `mvn clean verify` to also remove earlier builds

#### Specific tests
Run `mvn checkstyle:check` for codeQualityControll
Run `mvn spotbugs:check` for bug detection

##### Test links

###### Core
[QuestionTest.java](quiz-app/core/src/test/java/core/model/QuestionTest.java)
[QuizTest.java](quiz-app/core/src/test/java/core/model/QuizTest.java)
[QuizSessionTest.java](quiz-app/core/src/test/java/core/QuizSessionTest.java)

###### Persistence
[QuizPersistenceTest.java](quiz-app/persistence/src/test/java/persistence/QuizPersistenceTest.java)

###### Ui
[QuizControllerTest.java](quiz-app/ui/src/test/java/ui/QuizControllerTest.java)

###### Release test-coverage
[tests.md](docs/release2/tests.md)

## How to run
The app can be run with a shell script called `run.sh` on mac or linux or a bat file `run.bat` on windows.
So on mac/linux you can run `./run.sh` in the root folder, or `sh run.sh` if it does not have executable permission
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
│   ├── release1
│   │   ├── ai-tools.md
│   │   ├── images
│   │   ├── quiz-model.puml
│   │   └── readme.md
│   ├── release2
│   │   ├── ai-tools.md
│   │   ├── code-quality.md
│   │   ├── quiz-model.puml
│   │   ├── readme.md
│   │   ├── teamwork.md
│   │   ├── work-practices.md
│   │   └── workflow.md
│   └── userstories.md
├── format.sh
├── quiz-app
│   ├── config
│   │   ├── checkstyle
│   │   └── spotbugs
│   ├── core
│   │   ├── pom.xml
│   │   ├── src
│   │   └── target
│   ├── persistence
│   │   ├── pom.xml
│   │   ├── src
│   │   └── target
│   ├── pom.xml
│   ├── target
│   │   
│   └── ui
│       ├── pom.xml
│       ├── src
│       └── target
├── quiz-archive
│   └── test.json
├── readme.md
├── run.bat
└── run.sh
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