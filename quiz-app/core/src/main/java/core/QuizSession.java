package core;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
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

  private QuizSession() {}
@SuppressFBWarnings(value = "MS_EXPOSE_REP", justification = "This class is a mutable singleton by design; tests use reset() to clear state.")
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
    if (!iterator.hasNext()) {
      isFinished = true;
      return null;
    }
    currentQuestion = iterator.next();
    return currentQuestion;
  }

  public void sumbitAnswer(UUID optionId) {
    if (optionId.equals(currentQuestion.getCorrectOptionId())) {
      score++;
      isCorrect = true;
    } else {
      isCorrect = false;
    }
  }

  public void loadQuiz(IQuizIO loader, String filename) throws IOException {
    score = 0;
    currentQuiz = null;
    totalQuestions = 0;
    
    currentQuiz = loader.load(filename);
    isFinished = false;
    totalQuestions = currentQuiz.getQuestions().size();
    iterator = currentQuiz.iterator();
    nextQuestion();
  }

  public void setQuiz(Quiz quiz, int totalQuestions) {
    this.currentQuiz = quiz.clone(); //Makes clone so session cant be modified from outside through argument
  
    this.iterator = currentQuiz.iterator();
    this.totalQuestions = currentQuiz.getQuestions().size();

  }
}
