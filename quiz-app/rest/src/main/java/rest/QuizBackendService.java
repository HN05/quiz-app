package rest;

import java.io.IOException;
import org.springframework.stereotype.Service;
import core.model.Quiz;
import core.QuizStorage;
import java.util.Collections;
import java.util.Objects;
import persistence.FileQuizStorage;

/**
 * Configures the quiz,
 * including autowired objects.
 */

@Service
public class QuizBackendService {

private static final String DEFAULT_STORAGE_FILE = "springbootserver-quizzes.json";

private final QuizStorage quizStorage;
private Quiz quiz;

public QuizBackendService() {
  this(loadDefaultQuiz());
}

public QuizBackendService(Quiz quiz) {
  this(quiz, new FileQuizStorage());
}

QuizBackendService(Quiz quiz, QuizStorage quizStorage) {
  this.quiz = Objects.requireNonNull(quiz);
  this.quizStorage = Objects.requireNonNull(quizStorage);
}

public Quiz getQuiz() {
  return quiz;
}

public void setQuiz(Quiz quiz) {
  this.quiz = Objects.requireNonNull(quiz);
}

private static Quiz loadDefaultQuiz() {
  QuizStorage storage = new FileQuizStorage();
  try {
    return storage.load(DEFAULT_STORAGE_FILE);
  } catch (IOException e) {
    System.err.println(
        "Could not read " + DEFAULT_STORAGE_FILE + ", falling back to an empty quiz (" + e + ")");
    return new Quiz(Collections.emptyList(), "Standardquiz");
  }
}


  /**
   * Saves the quiz to disk.
   * Should be called after each update.
   */
  public void autoSaveQuiz() {
    if (quiz != null) {
      try {
        quizStorage.save(quiz, DEFAULT_STORAGE_FILE);
      } catch (IOException e) {
        System.err.println("Couldn't auto-save quiz: " + e);
      }
    }
  }
}