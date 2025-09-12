package core.utils;

import core.Quiz;
import core.utils.QuizLoader;
import core.Question;
import java.io.IOException;

public class QuizSession {
    private static final QuizSession instance = new QuizSession();
    private Quiz currentQuiz;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int totalQuestions = 0;
    private boolean isFinished = false;

    private QuizSession() {
    }

    public static QuizSession getInstance() {
        return instance;
    }

    public void loadQuiz(String filename) {
        score = 0;
        currentQuestionIndex = 0;
        isFinished = false;
        QuizLoader loader = new QuizLoader();
        try {
            currentQuiz = loader.load(filename);
            totalQuestions = currentQuiz.getQuestions().size();
        } catch (IOException e) {
            e.printStackTrace();
            currentQuiz = null;
            totalQuestions = 0;
        }
    }

    public Question getCurrentQuestion() {
        if (currentQuiz == null) {
            return null;
        }
        // should never be out of bounds
        return currentQuiz.getQuestions().get(currentQuestionIndex);
    }

    public void nextQuestion() {
        if (isFinished || currentQuiz == null)
            return;
        currentQuestionIndex++;
        if (currentQuestionIndex == totalQuestions) {
            // Quiz finished
            currentQuestionIndex--; // put back in bounds
            isFinished = true;
        }
    }

    public void incrementScore() {
        score++;
    }

    public int getScore() {
        return score;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }
}