# ITP  

[Open repository in Eclipse Che](https://che.stud.ntnu.no/#https://git.ntnu.no/IT1901-2025-groups/gr2503)

En README.md-fil (evt. en fil som README.md lenker til) inni kodingsprosjektet skal beskrive hva appen handler om og er ment å gjøre (når den er mer eller mindre ferdig). Ha med et illustrerende skjermbilde, så det er lettere å forstå. Det må også være minst to brukerhistorier for funksjonaliteten dere starter med.
Prosjektet skal være konfigurert for eclipse che og kan åpnes i  eclipse che med lenke i README.md-fila. 
Readme.md filen må inneholde en seksjon der du nevner den nødvendige java-versjonen, maven-versjonen og andre avhengigheter.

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