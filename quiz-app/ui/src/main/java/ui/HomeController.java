package ui;

import core.QuizIo;
import core.QuizSession;
import java.io.File;
import java.io.IOException;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import persistence.QuizPersistence;

/**
 * Controller for the home view of the quiz application. Handles user interactions for loading
 * existing quizzes and creating new ones. This class is responsible for managing the file selection
 * dialog for loading quizzes and transitioning between views using the Main class's setRoot method.
 */
public class HomeController implements Controller {

  /**
   * The load button in the FXML layout. This button triggers the quiz loading functionality when
   * clicked.
   */
  @FXML private Button loadButton;

  /**
   * The singleton instance of the quiz session. Provides access to the application's quiz state and
   * context.
   */
  private final QuizSession context = QuizSession.getInstance();

<<<<<<< HEAD
  /**
   * Opens a file chooser dialog to select a JSON file for loading a quiz.
   *
   * @return the selected file, or null if no file was selected or the dialog was cancelled
   */
  private File getFile() {
    FileChooser chooser = new FileChooser();
    chooser.setTitle("Load Quiz");
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON Files", "*.json"));
    return chooser.showOpenDialog(loadButton.getScene().getWindow());
  }

  /**
   * Handles the event when the user clicks the load quiz button. Opens a file dialog to select a
   * JSON quiz file, loads it into the quiz session, and navigates to the quiz player view. Error
   * handling for IO exceptions is minimal and prints stack traces for now.
   */
=======
>>>>>>> main
  @FXML
  public void handleLoadQuiz() {
    Optional<File> selectedFile = FilePickerUtil.getQuizFile(loadButton.getScene().getWindow());
    if (selectedFile.isEmpty()) return;

<<<<<<< HEAD
    QuizIo loader = new QuizPersistence();
    try {
      context.loadQuiz(loader, selectedFile.getPath());
=======
    String filePath = selectedFile.get().getPath();
    IQuizIO loader = new QuizPersistence();

    try {
      context.loadQuiz(loader, filePath);
>>>>>>> main
    } catch (IOException e) {
      // add error handeling later
      e.printStackTrace();
    }

    try {
      Main.setRoot("QuizPlayer");
    } catch (IOException e) {
      // add error handeling later
      e.printStackTrace();
    }
  }

  /**
   * Handles the event when the user clicks the create quiz button. Navigates to the create quiz
   * view. Error handling for IO exceptions prints stack traces for now.
   */
  @FXML
  public void handleCreateQuiz() {
    try {
      Main.setRoot("CreateQuiz");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
