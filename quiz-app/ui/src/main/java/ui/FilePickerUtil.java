package ui;

import java.io.File;
import java.nio.file.Paths;
import java.util.Optional;
import javafx.stage.FileChooser;
import javafx.stage.Window;

/** Util class for creating a file chooser. */
public class FilePickerUtil {
  private FilePickerUtil() {}

  private static final String USER_DIR = System.getProperty("user.dir");
  private static final File SAVE_DIR =
      Paths.get(USER_DIR, "..", "..", "quiz-archive").normalize().toFile();

  /**
   * Helper method for creating a filechooser.
   *
   * @return new FileChooser
   */
  private static FileChooser creatFileChooser() {
    FileChooser chooser = new FileChooser();
    chooser.setInitialDirectory(SAVE_DIR);
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON Files", "*.json"));
    return chooser;
  }

  /**
   * Gets selected file from chooser window.
   *
   * @param window The window of the application
   * @return Optional File
   */
  public static Optional<File> getQuizFile(Window window) {
    FileChooser chooser = creatFileChooser();
    chooser.setTitle("Load Quiz");
    return Optional.ofNullable(chooser.showOpenDialog(window));
  }

  /**
   * Create quiz file in chooser window.
   *
   * @param window application window
   * @return Optional File
   */
  public static Optional<File> createQuizFile(Window window) {
    FileChooser chooser = creatFileChooser();
    chooser.setTitle("Save Quiz");
    return Optional.ofNullable(chooser.showSaveDialog(window));
  }
}
