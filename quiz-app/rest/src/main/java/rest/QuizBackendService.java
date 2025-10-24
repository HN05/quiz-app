package todolist.springboot.restserver;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import org.springframework.stereotype.Service;
import todolist.core.TodoItem;
import todolist.core.TodoList;
import todolist.core.TodoModel;
import todolist.json.TodoPersistence;

/**
 * Configures the todo service,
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
   * Saves the TodoModel to disk.
   * Should be called after each update.
   */
  public void autoSaveTodoModel() {
    if (todoPersistence != null) {
      try {
        todoPersistence.saveTodoModel(this.todoModel);
      } catch (IllegalStateException | IOException e) {
        System.err.println("Couldn't auto-save TodoModel: " + e);
      }
    }
  }
}