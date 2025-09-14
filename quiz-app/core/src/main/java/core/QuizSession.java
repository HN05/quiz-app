package core;

import java.io.IOException;
import java.util.UUID;

import core.model.Question;
import core.model.Quiz;

public class QuizSession {
    private static final QuizSession instance = new QuizSession();
    private Quiz currentQuiz;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int totalQuestions = 0;
    private boolean isFinished = false;
    private boolean isCorrect = false;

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
        if (currentQuiz == null) return null;
        if (currentQuestionIndex >= totalQuestions) return null;
        // should never be out of bounds
        return currentQuiz.getQuestions().get(currentQuestionIndex);
    }

    public void nextQuestion() {
        if (isFinished || currentQuiz == null)
            return;
        currentQuestionIndex++;
        if (currentQuestionIndex == totalQuestions) {
            // Quiz finished
            isFinished = true;
        }
    }

    public void sumbitAnswer(UUID optionId) {
        isCorrect = getCurrentQuestion().getCorrectOptionId().equals(optionId);
        if (isCorrect) {
            score++;
        }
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
}