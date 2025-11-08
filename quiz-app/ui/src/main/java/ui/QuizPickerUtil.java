package ui;

import core.Quiz;
import java.io.IOException;
import java.util.Objects;
import java.util.Optional;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import ui.util.QuizFactory;
import ui.util.RemoteQuizAccess;

/**
 * The interface for other code sections to open the Quiz picker. There are three modes: Create, Get
 * and Delete.
 */
public class QuizPickerUtil {
  private QuizPickerUtil() {}

  private static RemoteQuizAccess remote = new RemoteQuizAccess();

  // <Grok 4>
  /**
   * Shows the custom file picker dialog for load or save mode.
   *
   * @param window the parent window
   * @param isSave true for save mode, false for load mode
   * @param title the dialog title
   * @return the controller instance after dialog closes (use getResult() to retrieve selected file)
   */
  private static QuizPickerController showCustomPicker(
      Window window, boolean isSave, String title) {
    Objects.requireNonNull(window);
    Objects.requireNonNull(title);

    String resource = "/QuizPicker.fxml";
    FXMLLoader fxmlLoader = new FXMLLoader(QuizPickerUtil.class.getResource(resource));

    // Manually create and set controller to avoid potential instantiation issues
    // via FXML
    QuizPickerController controller = new QuizPickerController(remote);
    fxmlLoader.setController(controller);

    Stage stage = new Stage();
    stage.initModality(Modality.WINDOW_MODAL);
    stage.initOwner(window);
    controller.setStage(stage);

    Parent root;
    try {
      root = fxmlLoader.load();
    } catch (IOException e) {
      throw new RuntimeException("Fxml file not found, app is corrupt");
    }

    controller.setMode(isSave);

    Scene scene = new Scene(root, 400, 300);
    stage.setScene(scene);
    stage.setTitle(title);
    stage.showAndWait();

    return controller;
  }

  // <\Grok 4>
  /**
   * Will open a quiz picker dialog and when you sellect a quiz and enter ok it will fetch that quiz
   * and return it.
   */
  public static Optional<Quiz> getQuiz(Window window) {
    if (window == null) {
      throw new IllegalArgumentException("window is NULL");
    }

    QuizPickerController controller = showCustomPicker(window, false, "Load Quiz");
    Optional<Quiz> quiz = controller.getRemoteQuiz();
    return quiz;
  }

  /**
   * Opens the custom file picker dialog to create or overwrite quiz in ther server. The user must
   * confirm the filename; if canceled, returns false
   *
   * @param window the parent window for the dialog (non-null recommended to avoid errors)
   * @param quizFactory a complete factory for creating a quiz. Only needs the name of the quiz to
   *     be created, which will be provided by the QuizPicker
   * @return boolean indicating success
   */
  public static boolean createQuiz(Window window, QuizFactory quizFactory) {
    Objects.requireNonNull(window);
    Objects.requireNonNull(quizFactory);

    QuizPickerController controller = showCustomPicker(window, true, "Save Quiz");

    Optional<String> quizName = controller.getQuizName();
    if (quizName.isEmpty()) {
<<<<<<< HEAD
      return false;
    }

    Optional<Quiz> quiz = quizFactory.createQuiz(quizName.get());
    if (quiz.isEmpty()) {
      controller.showAlert(Alert.AlertType.ERROR, "Error", "QuizFactory.createQuiz failed");
      return false;
    }

    return controller.saveRemoteQuiz(quiz.get());
=======
      return false;
    }

    try {
      Optional<Quiz> quiz = quizFactory.createQuiz(quizName.get());
      return controller.saveRemoteQuiz(quiz.get());
    } catch (IllegalArgumentException e) {
      controller.showAlert(Alert.AlertType.ERROR, "Error", "QuizFactory.createQuiz failed: " + e.getMessage());
      return false;
    }
>>>>>>> 317-implement-better-ui-tests
  }

  /**
   * Opens Quiz Picker dialog and after you have sellected a quiz and pressed OK it will deleted the
   * quiz.
   */
  public static boolean deleteQuiz(Window window) {
    if (window == null) {
      throw new IllegalArgumentException("window is NULL");
    }

    QuizPickerController controller = showCustomPicker(window, false, "Delete Quiz");
    Optional<String> quizName = controller.getQuizName();
    if (quizName.isEmpty()) {
      System.out.println("No quiz selected in Quiz Picker popup");
      return false;
    } else {
      boolean status = controller.deleteRemoteQuiz();
      return status;
    }
  }
}
