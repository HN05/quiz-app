package ui;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Optional;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

// <Grok 4>
/**
 * Utility class for selecting existing JSON quiz files or creating new ones in the {@code
 * quiz-archive} directory (located at {@code <project-root>/quiz-archive}). Uses JavaFX FileChooser
 * JavaFX dialog (FilePicker.fxml) for both load and save operations, defaulting to the
 * quiz-archive folder.
 *
 * <p>Note: Assumes the quiz-archive directory exists relative to the project root.
 */
// <\Grok 4>
public class FilePickerUtil {
  private FilePickerUtil() {}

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
   * Shows the custom file picker dialog for load or save mode.
   *
   * @param window the parent window
   * @param isSave true for save mode, false for load mode
   * @param title the dialog title
   * @return the controller instance after dialog closes (use getResult() to retrieve selected file)
   * @throws IOException if FXML loading fails
   */
  private static FilePickerController showCustomPicker(Window window, boolean isSave, String title)
      throws IOException {
    if (window == null) {
      throw new IllegalArgumentException("window is NULL");
    }
    String resource = "/FilePicker.fxml";
    FXMLLoader fxmlLoader = new FXMLLoader(FilePickerUtil.class.getResource(resource));
    if (fxmlLoader.getLocation() == null) {
      throw new IOException("Custom FXML resource not found on classpath: " + resource);
    }
    // Manually create and set controller to avoid potential instantiation issues via FXML
    FilePickerController controller = new FilePickerController();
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
  public static Optional<File> getQuizFile(Window window) throws IllegalArgumentException {
    if (window == null) {
      throw new IllegalArgumentException("window is NULL");
    }

    try {
      FilePickerController controller = showCustomPicker(window, false, "Load Quiz");
      return controller.getResult();
    } catch (IOException e) {
      e.printStackTrace();
      return Optional.empty();
    }
  }

  // <Grok 4>
  /**
   * Opens the custom file picker dialog to create or overwrite a JSON quiz file in the quiz-archive directory. The
   * user must confirm the filename; if canceled, returns an empty Optional.
   *
   * @param window the parent window for the dialog (non-null recommended to avoid errors)
   * @return Optional of File containing the saved file path, or empty if canceled
   */
  // <\Grok 4>
  public static Optional<File> createQuizFile(Window window) throws IllegalArgumentException {
    if (window == null) {
      throw new IllegalArgumentException("window is NULL");
    }
    try {
      FilePickerController controller = showCustomPicker(window, true, "Save Quiz");
      return controller.getResult();
    } catch (IOException e) {
      e.printStackTrace();
      return Optional.empty();
    }
  }
}
