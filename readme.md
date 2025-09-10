### ITP  

[Open repository in Eclipse Che](https://che.stud.ntnu.no/#https://git.ntnu.no/IT1901-2025-groups/gr2503)

En README.md-fil (evt. en fil som README.md lenker til) inni kodingsprosjektet skal beskrive hva appen handler om og er ment å gjøre (når den er mer eller mindre ferdig). Ha med et illustrerende skjermbilde, så det er lettere å forstå. Det må også være minst to brukerhistorier for funksjonaliteten dere starter med.
Prosjektet skal være konfigurert for eclipse che og kan åpnes i  eclipse che med lenke i README.md-fila. 
Readme.md filen må inneholde en seksjon der du nevner den nødvendige java-versjonen, maven-versjonen og andre avhengigheter.

# How to run:  
./> sdk env install
./> sdk env
./> cd quiz-app
./quiz-app> mvn clean install  
./quiz-app> cd ui  
./quiz-app/ui> mvn javafx:run  

# Quiz-App structure overview:  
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