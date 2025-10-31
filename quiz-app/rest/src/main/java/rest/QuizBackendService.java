package rest;

import core.Quiz;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import persistence.QuizStorage;

@Service
public class QuizBackendService {
  private final QuizStorage quizStorage;

  public QuizBackendService(QuizStorage quizStorage) {
    Objects.requireNonNull(quizStorage);
    this.quizStorage = quizStorage;
  }

  public List<String> listQuizzes() {
    return quizStorage.getQuizNameList();
  }

  public Quiz getQuiz(String quizName) {
    Objects.requireNonNull(quizName);
    Optional<Quiz> quiz = quizStorage.getQuiz(quizName);
    if (quiz.isPresent()) {
      return quiz.get();
    }
    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found");
  }

  public void saveQuiz(Quiz quiz) {
    Objects.requireNonNull(quiz);
    try {
      quizStorage.save(quiz);
    } catch (IOException e) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Failed to save quiz");
    }
  }

  public void deleteQuiz(String quizName) {
    Objects.requireNonNull(quizName);
  }
}
