package ui;

import core.Quiz;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Optional;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import ui.util.QuizFactory;

// <Grok 4>
/**
 * Utility class for selecting existing JSON quiz files or creating new ones in the {@code
 * quiz-archive} directory (located at {@code <project-root>/quiz-archive}). Uses JavaFX FileChooser
 * JavaFX dialog (FilePicker.fxml) for both load and save operations, defaulting to the quiz-archive
 * folder.
 *
 * <p>Note: Assumes the quiz-archive directory exists relative to the project root.
 */
// <\Grok 4>
public class QuizPickerUtil {
  private QuizPickerUtil() {}

  private static final String USER_DIR = System.getProperty("user.dir");
  private static final File SAVE_DIR =
      Paths.get(USER_DIR, "..", "..", "quiz-archive").normalize().toFile();

  // <Grok 4>
  /**
   * Gets the save directory for quizzes.
   *
   * @return the quiz-archive directory file
   */
  public static File getSaveDir() {
    return SAVE_DIR;
  }

  /**
   * Displays a modal alert dialog with the specified type, title, and content. The dialog waits for
   * user acknowledgment before proceeding.
   *
   * @param type the alert type (e.g., INFORMATION, ERROR)
   * @param title the dialog title
   * @param content the main content text (no header is shown)
   */
  private static void showAlert(Alert.AlertType type, String title, String content) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(content);
    alert.show();
  }

  /**
   * Shows the custom file picker dialog for load or save mode.
   *
   * @param window the parent window
   * @param isSave true for save mode, false for load mode
   * @param title the dialog title
   * @return the controller instance after dialog closes (use getResult() to retrieve selected file)
   * @throws IOException if FXML loading fails
   */
  private static QuizPickerController showCustomPicker(Window window, boolean isSave, String title)
      throws IOException {
    if (window == null) {
      throw new IllegalArgumentException("window is NULL");
    }
    String resource = "/FilePicker.fxml";
    FXMLLoader fxmlLoader = new FXMLLoader(QuizPickerUtil.class.getResource(resource));
    if (fxmlLoader.getLocation() == null) {
      throw new IOException("Custom FXML resource not found on classpath: " + resource);
    }
    // Manually create and set controller to avoid potential instantiation issues
    // via FXML
    QuizPickerController controller = new QuizPickerController();
    fxmlLoader.setController(controller);

    Stage stage = new Stage();
    stage.initModality(Modality.WINDOW_MODAL);
    stage.initOwner(window);
    controller.setStage(stage);
    Parent root = fxmlLoader.load();
    controller.setMode(isSave);
    Scene scene = new Scene(root, 400, 300);
    stage.setScene(scene);
    stage.setTitle(title);
    stage.showAndWait();
    return controller;
  }

  /**
   * Opens the custom file picker dialog to select an existing JSON quiz file from the quiz-archive
   * directory. If no file is selected or the dialog is canceled, returns an empty Optional.
   *
   * @param window the parent window for the dialog (non-null recommended to avoid errors)
   * @return Optional of File containing the selected file, or empty if none selected
   */
  // <\Grok 4>
  public static Optional<Quiz> getQuiz(Window window) {
    if (window == null) {
      throw new IllegalArgumentException("window is NULL");
    }

    try {
      QuizPickerController controller = showCustomPicker(window, false, "Load Quiz");
      Optional<Quiz> quiz = controller.getRemoteQuiz();
      return quiz;
    } catch (IOException e) {
      e.printStackTrace();
      return Optional.empty();
    }
  }

  /**
   * Opens the custom file picker dialog to create or overwrite quiz in ther server. The user must
   * confirm the filename; if canceled, returns false
   *
   * @param window the parent window for the dialog (non-null recommended to avoid errors)
   * @param quizFactory a complete factory for creating a quiz. Only needs the name of the quiz to
   *     be created, which will be provided by the QuizPicker
   * @return Optional of File containing the saved file path, or empty if canceled
   * @throws IOException possibly throws io exception from showCustomPicker or
   *     QuizPickerController.addRemoteQuiz
   */
  public static Boolean createQuiz(Window window, QuizFactory quizFactory) throws IOException {
    if (window == null) {
      throw new IllegalArgumentException("window is NULL");
    }
    QuizPickerController controller = showCustomPicker(window, true, "Save Quiz");
    Optional<String> quizName = controller.getQuizName();
    if (quizName.isEmpty()) {
      throw new IllegalStateException(
          "quiz name is not set which should not be possible here after calling showCustomPicker");
    }
    Optional<Quiz> quiz = quizFactory.createQuiz(quizName.get());
    if (quiz.isEmpty()) {
      showAlert(Alert.AlertType.ERROR, "Error", "QuizFactory.createQuiz failed");
      return false;
    }
    Boolean success = controller.addRemoteQuiz(Optional.of(quiz.get()));
    if (!success) {
      System.err.println("somehow FilePickerController.addRemoteQuiz failed");
    }
    return success;
  }
}
