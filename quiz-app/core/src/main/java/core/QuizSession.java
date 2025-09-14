package core;

import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;

import core.model.Question;
import core.model.Quiz;

public class QuizSession {
    private static final QuizSession instance = new QuizSession();
    private Quiz currentQuiz;
    private Question currentQuestion;
    private int score = 0;
    private int totalQuestions = 0;
    private boolean isFinished = false;
    private boolean isCorrect = false;
    private Iterator<Question> iterator;

    private QuizSession() {
    }
    
    public static QuizSession getInstance() {
        return instance;
    }
    
    public int getScore() {
        return score;
    }
    
    public int getTotalQuestions() {
        return totalQuestions;
    }
    
    public boolean isFinished() {
        return isFinished;
    }
    
    public boolean isCorrect() {
        return isCorrect;
    }
    
    public Question getCurrentQuestion() {
        return currentQuestion;
    }
    
    public Question nextQuestion() {
        if (iterator.hasNext()) {
            currentQuestion = iterator.next();
        }
        else {
            isFinished = true;
            return null;
        }
        return currentQuestion;
    }
    
    public void sumbitAnswer(UUID optionId) {
        if (optionId.equals(currentQuestion.getCorrectOptionId())) {
            score++;
            isCorrect = true;
        }
        else {
            isCorrect = false;
        }
    }
    
    public void loadQuiz(String filename) {
        score = 0;
        QuizLoader loader = new QuizLoader();
        try {
            currentQuiz = loader.load(filename);
            iterator = currentQuiz.iterator();
            nextQuestion();
            totalQuestions = currentQuiz.getQuestions().size();
            isFinished = false;
        } catch (IOException e) {
            e.printStackTrace();
            currentQuiz = null;
            totalQuestions = 0;
            return;
        }
    }
}
