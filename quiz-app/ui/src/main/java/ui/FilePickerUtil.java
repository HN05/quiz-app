package ui;

import java.io.File;
import java.nio.file.Paths;
import java.util.Optional;
import javafx.stage.FileChooser;
import javafx.stage.Window;

// <Grok 4>
/**
 * Utility class for selecting existing JSON quiz files or creating new ones in the {@code
 * quiz-archive} directory (located at {@code <project-root>/quiz-archive}). Uses JavaFX FileChooser
 * dialogs, defaulting to the quiz-archive folder.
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
   * Creates and configures a FileChooser for JSON quiz files. If Quiz-Archive folder is not
   * present, defaults to home folder.
   *
   * @return a new FileChooser instance with JSON filter and initial directory set to quiz-archive
   */
  // <\Grok 4>
  private static FileChooser createFileChooser() {
    FileChooser chooser = new FileChooser();
    chooser.setInitialDirectory(SAVE_DIR);
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON Files", "*.json"));
    return chooser;
  }

  // <Grok 4>
  /**
   * Opens a file chooser dialog to select an existing JSON quiz file from the quiz-archive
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
    FileChooser chooser = createFileChooser();
    chooser.setTitle("Load Quiz");

    try {
      var fc = Optional.ofNullable(chooser.showOpenDialog(window));
      return fc;
    } catch (IllegalArgumentException e) {
      chooser.setInitialDirectory(new File(System.getProperty("user.home")));
      var fc = Optional.ofNullable(chooser.showOpenDialog(window));
      return fc;
    }
  }

  // <Grok 4>
  /**
   * Opens a save dialog to create or overwrite a JSON quiz file in the quiz-archive directory. The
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
    FileChooser chooser = createFileChooser();
    chooser.setTitle("Save Quiz");
    return Optional.ofNullable(chooser.showSaveDialog(window));
  }
}
