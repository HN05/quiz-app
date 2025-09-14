# Quiz app 

[Open repository in Eclipse Che](https://che.stud.ntnu.no/#https://git.ntnu.no/IT1901-2025-groups/gr2503)

### Dependencies Versions  
maven = 3.9.11
java = 23.0.1-tem
junit-jupiter = 5.13.4
maven-compiler-plugin = 3.14.0
maven-surefire-plugin = 3.5.3
maven-checkstyle-plugin = 3.6.0
spotbugs-maven-plugin = 4.9.3.0
TestFX = 4.0.18
Hamcrest = 3.0
javafx-maven-plugin = 0.0.8
Checkstyle tool = 11.0.1

### How to run:
./> sdk env install
./> sdk env
./> cd quiz-app
./quiz-app> mvn clean install  
./quiz-app> cd ui  
./quiz-app/ui> mvn javafx:run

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

### Links
[Userstories](docs\userstories.md)
[Quiz-app description](docs\quiz-app.md)
[AI-tools documentation](docs/release1/ai-tools.md)
