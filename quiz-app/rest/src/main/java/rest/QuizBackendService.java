package rest;

import core.Quiz;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import persistence.QuizStorage;

/**
 * Backendservice for rest api.
 */
@Service
public class QuizBackendService {
  private final QuizStorage quizStorage;
  
  /**
   * Constructs a QuizBackendService that uses supplied quizStorage object.
   *
   * @param quizStorage object
   */
  @SuppressFBWarnings(value = "EI_EXPOSE_REP2", justification = "Is injected by springboot")
  public QuizBackendService(QuizStorage quizStorage) {
    Objects.requireNonNull(quizStorage);
    this.quizStorage = quizStorage;
  }
  /**
   * Retuns a list of the names of all saved quizes.
   * 
   * @return list of quiz names.
   */
  public List<String> listQuizzes() {
    return quizStorage.getQuizNameList();
  }

  /**
   * Returns the requested quiz by name.
   * 
   * @param quizName name of quiz.
   * 
   * @return the quiz object requested.
   */
  public Quiz getQuiz(String quizName) {
    Objects.requireNonNull(quizName);
    Optional<Quiz> quiz = quizStorage.getQuiz(quizName);
    if (quiz.isPresent()) {
      return quiz.get();
    }
    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found");
  }

  /**
   * Saves the submitted quiz.
   *
   * @param quiz object
   */
  public void saveQuiz(Quiz quiz) {
    Objects.requireNonNull(quiz);
    try {
      quizStorage.save(quiz);
    } catch (IOException e) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Failed to save quiz");
    }
  }

  /**
   * Deletes any quiz from database that mathces submitted string.
   * 
   * @param quizName name of quiz to be removed.
   */
  public void deleteQuiz(String quizName) {
    Objects.requireNonNull(quizName);
    try {
      quizStorage.delete(quizName);
    } catch (IOException e) {
      throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Could not delete quiz");
    }
  }
}
