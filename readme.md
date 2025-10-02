# Quiz app 

[Open repository in Eclipse Che](https://che.stud.ntnu.no/#https://git.ntnu.no/IT1901-2025-groups/gr2503)

### Links

#### General
[Userstories](docs/userstories.md)

#### Release 1
[readme.md](docs/release1/readme.md)
[AI-tools documentation](docs/release1/ai-tools.md)

#### Release 2
[readme.md](docs/release2/readme.md)
[AI-tools documentation](docs/release1/ai-tools.md)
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


### How to run
#### Activate env with sdkman
Run this to install dependencies: `sdk env install`
Run this if already installed `sdk env`
#### Run mvn clean install
```sh
./> cd quiz-app
./quiz-app> mvn clean install  
```
#### Run the javafx
```sh
./quiz-app> cd ui  
./quiz-app/ui> mvn javafx:run
```
#### Load quiz
Click "load quiz" on starting page.
Then select [quiz.json](quiz.json) in root folder (gr2503).

### Repository Structure
This repository contains the source code and documentation for the **Quiz App** project.  
The main coding project is located inside the [`quiz-app`](quiz-app) folder.

The project is structured into two main modules:
- **core** – contains the domain logic of the application, including:
  - Data models for quizzes, questions and options.
  - Application model.
  - Tests for core functionality.

- **ui** – contains the user interface, including:
  - Controllers connecting the UI to the core logic.
  - FXML layouts for quiz screens.

### Project Tree
```
├── devfile.yaml
├── docs
│   └── release1
│       ├── quiz-model.png
│       ├── quiz-model.puml
│       └── userstories.md
├── quiz-app
│   ├── config
│   │   ├── checkstyle
│   │   │   └── eclipse-java-google-style.xml
│   │   └── spotbugs
│   │       └── exclude.xml
│   ├── core
│   │   ├── pom.xml
│   │   └── src
│   │       ├── main
│   │       │   └── java
│   │       │       ├── core
│   │       │       │   ├── model
│   │       │       │   │   ├── Option.java
│   │       │       │   │   ├── Question.java
│   │       │       │   │   └── Quiz.java
│   │       │       │   ├── QuizLoader.java
│   │       │       │   └── QuizSession.java
│   │       │       └── module-info.java
│   │       └── test
│   │           ├── java
│   │           │   └── core
│   │           │       ├── model
│   │           │       │   ├── QuestionTest.java
│   │           │       │   └── QuizTest.java
│   │           │       └── QuizLoaderTest.java
│   │           └── resources
│   │               └── questions.json
│   ├── pom.xml
│   ├── readme.md
│   └── ui
│       ├── pom.xml
│       └── src
│           ├── main
│           │   ├── java
│           │   │   ├── module-info.java
│           │   │   └── ui
│           │   │       ├── Controller.java
│           │   │       ├── GameViewRenderer.java
│           │   │       ├── HomeController.java
│           │   │       ├── Main.java
│           │   │       └── PrimaryController.java
│           │   └── resources
│           │       ├── AppStyle.css
│           │       ├── Home.fxml
│           │       └── Primary.fxml
│           └── test
│               └── java
│                   └── ui
│                       ├── QuizControllerTest.java
│                       └── README.md
├── quiz.json
└── readme.md
```


### Dependencies Versions  
- maven = 3.9.11
- java = 23.0.1-tem
- junit-jupiter = 5.13.4
- maven-compiler-plugin = 3.14.0
- maven-surefire-plugin = 3.5.3
- maven-checkstyle-plugin = 3.6.0
- spotbugs-maven-plugin = 4.9.3.0
- TestFX = 4.0.18
- Hamcrest = 3.0
- javafx-maven-plugin = 0.0.8
- Checkstyle tool = 11.0.1
