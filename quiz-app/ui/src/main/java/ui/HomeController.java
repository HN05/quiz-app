package ui;

import core.QuizSession;
import core.model.Quiz;
import java.io.File;
import java.io.IOException;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import persistence.FileQuizStorage;
import persistence.QuizStorage;

// <Grok 4>
/**
 * Controller for the home view of the quiz application. Handles user interactions for loading
 * existing quizzes and going to screen to create new ones. This class is responsible for managing
 * the file selection dialog for loading quizzes and transitioning between views using the Main
 * class's setRoot method.
 */
// <\Grok 4>
public class HomeController implements Controller {

  // <Grok 4>
  /**
   * The load button in the FXML layout. This button triggers the quiz loading functionality when
   * clicked.
   */
  // <\Grok 4>
  @FXML private Button loadButton;

  // <Grok 4>
  /** The singleton instance of the quiz session. Provides access to the application's quiz state */
  // <\Grok 4>
  private final QuizSession session = QuizSession.getInstance();

  // <Grok 4>
  /**
   * Handles the event when the user clicks the load quiz button. Opens a file dialog to select a
   * JSON quiz file, loads it into the quiz session, and navigates to the quiz player view.
   */
  // <\Grok 4>
  @FXML
  public void handleLoadQuiz() {
    Optional<File> selectedFile = FilePickerUtil.getQuizFile(loadButton.getScene().getWindow());
    if (selectedFile.isEmpty()) {
      return;
    }

    String filePath = selectedFile.get().getPath();
    QuizStorage storage = new FileQuizStorage();
    Quiz quiz;
    try {
      quiz = storage.load(filePath);
    } catch (IOException e) {
      throw new RuntimeException("Failed to load quiz from file: " + filePath, e);
    }
    session.setQuiz(quiz);

    try {
      Main.setRoot("QuizPlayer");
    } catch (IOException e) {
      throw new RuntimeException("Failed to navigate to quiz player view", e);
    }
  }

  // <Grok 4>
  /**
   * Handles the event when the user clicks the create quiz button. Navigates to the create quiz
   * view. Error handling for IO exceptions prints stack traces for now.
   */
  @FXML
  public void handleCreateQuiz() {
    try {
      Main.setRoot("CreateQuiz");
    } catch (IOException e) {
      // <\Grok 4>
      throw new RuntimeException("Failed to navigate to create quiz view", e);
    }
  }
}
