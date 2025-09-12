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
        QuizLoader loader = new QuizLoader();
        try {
            currentQuiz = loader.load(filename);
            currentQuestionIndex = 0;
            score = 0;
            totalQuestions = currentQuiz.getQuestions().size();
        } catch (IOException e) {
            e.printStackTrace();
            currentQuiz = null;
            currentQuestionIndex = 0;
            score = 0;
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
            if (currentQuestionIndex < currentQuiz.getQuestions().size() - 1) {
                currentQuestionIndex++;
            } else {
                currentQuestionIndex = currentQuiz.getQuestions().size();
            }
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