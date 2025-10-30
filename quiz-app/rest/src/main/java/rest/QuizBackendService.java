// <Chat-gpt 5>
package rest;

import core.model.Quiz;
import persistence.FileQuizStorage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class QuizBackendService {

  private static final Pattern QUIZ_NAME_PATTERN = Pattern.compile("^[A-Za-z0-9._-]+$");
  private static final String FILE_EXTENSION = ".json";

  private final FileQuizStorage quizStorage;
  private final Path archiveRoot;

  public QuizBackendService(FileQuizStorage quizStorage) {
    this.quizStorage = Objects.requireNonNull(quizStorage);
    // </Chat-gpt 5>
    this.archiveRoot = Paths.get(System.getProperty("user.dir"), "quiz-archive").normalize();
    // <Chat-gpt 5>
    try {
      Files.createDirectories(archiveRoot);
    } catch (IOException e) {
      throw new ResponseStatusException(
          HttpStatus.INTERNAL_SERVER_ERROR, "Unable to create quiz archive directory", e);
    }
  }

  public List<String> listQuizzes() {
    try {
      return Files.list(archiveRoot)
          .filter(path -> path.getFileName().toString().endsWith(FILE_EXTENSION))
          .map(path -> stripExtension(path.getFileName().toString()))
          .sorted()
          .collect(Collectors.toUnmodifiableList());
    } catch (IOException e) {
      throw new ResponseStatusException(
          HttpStatus.INTERNAL_SERVER_ERROR, "Unable to list quizzes", e);
    }
  }

  public Quiz loadQuiz(String quizName) {
    Path target = resolveQuizPath(quizName);
    if (!Files.exists(target)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz '" + quizName + "' not found");
    }
    try {
      return quizStorage.load(target.toString());
    } catch (IOException e) {
      throw new ResponseStatusException(
          HttpStatus.INTERNAL_SERVER_ERROR, "Failed to load quiz '" + quizName + "'", e);
    }
  }

  public void saveQuiz(String quizName, Quiz quiz) {
    Objects.requireNonNull(quiz);
    if (!quizName.equals(quiz.getName())) {
      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST, "Quiz name in payload must match path parameter");
    }
    Path target = resolveQuizPath(quizName);
    try {
      quizStorage.save(quiz, target.toString());
    } catch (IOException e) {
      throw new ResponseStatusException(
          HttpStatus.INTERNAL_SERVER_ERROR, "Failed to save quiz '" + quizName + "'", e);
    }
  }

  private Path resolveQuizPath(String quizName) {
    validateQuizName(quizName);
    return archiveRoot.resolve(quizName + FILE_EXTENSION).normalize();
  }

  private void validateQuizName(String quizName) {
    if (quizName == null || quizName.isBlank() || !QUIZ_NAME_PATTERN.matcher(quizName).matches()) {
      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST, "Illegal quiz name: only letters, digits, '.', '_', '-' allowed");
    }
  }

  private static String stripExtension(String filename) {
    return filename.substring(0, filename.length() - FILE_EXTENSION.length());
  }
}
// </Chat-gpt 5>
