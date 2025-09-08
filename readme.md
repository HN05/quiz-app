### ITP  

Quiz-App structure overview:  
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
│   │   ├── src  
│   │   │   ├── main  
│   │   │   │   ├── java  
│   │   │   │   │   ├── core  
│   │   │   │   │   │   ├── Question.java  
│   │   │   │   │   │   └── Quiz.java  
│   │   │   │   │   └── module-info.java  
│   │   │   │   └── resources  
│   │   │   │       └── questions.json  
│   │   │   └── test  
│   │   │       └── java  
│   │   │           └── core  
│   │   │               ├── QuizTest.java  
│   │   │               └── QuestionTest.java  
│   │   └── target  
│   │       ├── classes  
│   │       │   ├── core  
│   │       │   │   └── Calc.class  
│   │       │   └── module-info.class  
│   │       └── test-classes  
│   │           └── core  
│   │               └── CalcTest.class  
│   ├── pom.xml  
│   └── ui  
│       ├── pom.xml  
│       ├── src  
│       │   ├── main  
│       │   │   ├── java  
│       │   │   │   ├── module-info.java  
│       │   │   │   └── ui  
│       │   │   │       └── QuizController.java  
│       │   │   └── resources  
│       │   │       └── ui  
│       │   │           └── Quiz.fxml  
│       │   └── test  
│       │       └── java  
│       │           └── ui  
│       │               └── QuizControllerTest.java  
│       └── target  
│           ├── classes  
│           │   ├── module-info.class  
│           │   └── ui  
│           │       ├── App.class  
│           │       ├── AppController.class  
│           │       └── App.fxml  
│           └── test-classes  
│               └── ui  
│                   └── AppTest.class  
├── README.md  
└── readme.md  