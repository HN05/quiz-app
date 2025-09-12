package core.utils;

import java.io.IOException;

import core.Quiz;

public class Context {
    private static final Context instance = new Context();
    // private Quiz currentlyLoadedQuiz;

    private Context(){}

    public static Context getInstance(){
        return instance;
    }
    public void loadQuiz(){
        /*
        QuizLoader quizLoader = new QuizLoader();
        try {
            currentlyLoadedQuiz = quizLoader.load("questions.json");
        }
        catch(IOException e){
            e.printStackTrace();
        }
        */
    }

}
