package core.utils;

import core.Quiz;
import core.utils.QuizLoader;
import core.Question;
import java.io.IOException;

public class Context {
    private static final Context instance = new Context();
    private Quiz currentQuiz;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int totalQuestions = 0;

    private Context() {}

    public static Context getInstance() {
        return instance;
    }

    public void loadQuiz(String filename) {
        score = 0;
        currentQuestionIndex = 0;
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
        if (currentQuiz == null || currentQuestionIndex >= currentQuiz.getQuestions().size()) {
            return null;
        }
        return currentQuiz.getQuestions().get(currentQuestionIndex);
    }

    public void nextQuestion() {
        if (currentQuiz != null) {
            currentQuestionIndex++;
            // Clamp it so it does not exceed question length
            currentQuestionIndex = Math.min(currentQuestionIndex, totalQuestions-1);
        }
    }

    public void incrementScore() {
        score++;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }
}