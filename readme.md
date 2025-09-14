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

### Quiz-App structure overview:  
.
├── devfile.yaml  
├── docs  
├── quiz-app  
│   ├── config  
│   │   ├── checkstyle  
│   │   │   └── eclipse-java-google-style.xml  
│   │   └── spotbugs  
│   │       └── exclude.xml  
│   ├── core  
│   │   ├── pom.xml  
│   │   └── src  
│   │       ├── main  
│   │       │   ├── java  
│   │       │   │   ├── core  
│   │       │   │   │   ├── Question.java  
│   │       │   │   │   └── Quiz.java  
│   │       │   │   └── module-info.java  
│   │       │   └── resources  
│   │       │       └── questions.json  
│   │       └── test  
│   │           └── java  
│   │               └── core  
│   │                   ├── QuizTest.java  
│   │                   └── QuestionTest.java  
│   ├── pom.xml  
│   └── ui  
│       ├── pom.xml  
│       └── src  
│           ├── main  
│           │   ├── java  
│           │   │   ├── module-info.java  
│           │   │   └── ui  
│           │   │       ├── Main.java  
│           │   │       └── QuizController.java  
│           │   └── resources  
│           │       └── ui  
│           │           └── Quiz.fxml  
│           └── test  
│               └── java  
│                   └── ui  
│                       └── QuizControllerTest.java    
└── readme.md  

### Links
[Userstories](docs\userstories.md)
[Quiz-app description](docs\quiz-app.md)
[AI-tools documentation](docs/release1/ai-tools.md)
