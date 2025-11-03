// <Grok 4>

package ui;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.List;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ui.util.RemoteQuizAccess;

/**
 * Controller for the custom FilePicker.fxml dialog. Handles load (list selection) and save (name
 * input) modes for selecting or creating JSON quiz files in the quiz-archive directory. Returns the
 * selected/created file via a result property after dialog close.
 */
public class FilePickerController implements Initializable {

  @FXML private Label titleLabel;
  @FXML private VBox loadVbox;
  @FXML private ListView<String> filesList;
  @FXML private VBox saveVbox;
  @FXML private TextField fileNameField;
  @FXML private Button selectButton;
  @FXML private Button cancelButton;

  /** Flag indicating whether the dialog is in save mode (true) or load mode (false). */
  private boolean isSaveMode = false;

  /** The dialog stage for setting owner and modality. */
  private Stage stage;

  // </Grok 4>
  private RemoteQuizAccess server;
  // <Grok 4>

  /**
   * The result of the file selection, containing the selected or created file, or empty if
   * canceled.
   */
  private Optional<String> result = Optional.empty();

  /** The directory where quizzes are stored, obtained from {@link FilePickerUtil#getSaveDir()}. */
  private final File saveDir = FilePickerUtil.getSaveDir();

  /**
   * {@inheritDoc}
   *
   * <p>Initializes the controller after FXML injection. Defaults to load mode and updates the UI
   * accordingly.
   *
   * @param location the location used to resolve relative paths for the root object, or {@code
   *     null}
   * @param resources the resources used to localize the root object, or {@code null}
   */
  @Override
  public void initialize(URL location, ResourceBundle resources) {
    // </Grok 4>
    // connect to server
    this.server = new RemoteQuizAccess();
    // <Grok 4>
    // Default to load mode UI
    try {
      updateUi();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  /**
   * Sets the mode of the dialog to either save (true) or load (false) and updates the UI to reflect
   * the change.
   *
   * @param isSave true for save mode, false for load mode
   * @throws IOException 
   */
  public void setMode(boolean isSave) throws IOException {
    this.isSaveMode = isSave;
    updateUi();
  }

  /**
   * Updates the UI elements based on the current mode (save or load). Configures visibility of
   * load/save sections, button texts, and initializes mode-specific content.
   * @throws IOException 
   */
  private void updateUi() throws IOException {
    titleLabel.setText(isSaveMode ? "Save Quiz" : "Load Quiz");
    loadVbox.setVisible(!isSaveMode);
    saveVbox.setVisible(isSaveMode);
    selectButton.setText(isSaveMode ? "Save" : "Open");
    if (!isSaveMode) {
      getFileNames();
    } else {
      fileNameField.setText("NewQuiz.json");
    }
  }

  /**
   * Sets the dialog stage for owner and modality purposes.
   *
   * @param stage the stage to set
   */
  @SuppressFBWarnings(
      value = "EI_EXPOSE_REP2",
      justification = "JavaFX Stage is intentionally shared for dialog ownership and modality.")
  public void setStage(Stage stage) {
    this.stage = stage;
  }

  /**
   * Retrieves the result of the file selection after the dialog is closed.
   *
   * @return an Optional containing the selected or created File, or empty if the operation was
   *     canceled
   */
  public Optional<String> getResult() {
    return result;
  }

  /**
   * Sets the result of the file selection.
   *
   * @param newResult the Optional containing the File to set, or empty for no result
   */
  private void setResult(Optional<String> newResult) {
    this.result = newResult;
  }

  /**
   * Handles the selection action (Open in load mode, Save in save mode). Validates input based on
   * mode, constructs the File, sets the result, and closes the dialog. Shows an error alert if
   * validation fails.
   */
  @FXML
  private void handleSelect() {
    if (isSaveMode) {
      String name = fileNameField.getText().trim();
      if (name.isEmpty()) {
        showAlert(AlertType.ERROR, "Error", "File name cannot be empty.");
        return;
      }
      if (name.toLowerCase().endsWith(".json")) {
        showAlert(AlertType.ERROR, "Error", "File name should not end with '.json'");
        return;
      }
      setResult(Optional.of(name));
    } else {
      String name = filesList.getSelectionModel().getSelectedItem();
      if (name == null) {
        showAlert(AlertType.ERROR, "Error", "No file selected.");
        return;
      }
      File file = new File(saveDir, name);
      setResult(Optional.of(file.getName()));
    }
    stage.close();
  }

  /** Handles the cancel action by closing the dialog without setting a result. */
  @FXML
  private void handleCancel() {
    stage.close();
  }

  /**
   * Gets all file names stored on the server
   * 
   * Loads the list of existing JSON files in the save directory into the filesList ListView.
   * Creates the directory if it does not exist and shows a warning if creation fails.
   * @throws IOException 
   */
  // </Grok 4>
  private void getFileNames() throws IOException {
    filesList.getItems().clear();
    List<String> quiz_names = this.server.getQuizNamesRemote();
    for (String name : quiz_names) {
      filesList.getItems().add(name);
    }
  }
  // <Grok 4>

  /**
   * Displays a modal alert dialog with the specified type, title, and content text. Sets the dialog
   * owner to the current stage if available.
   *
   * @param type the AlertType (e.g., ERROR, WARNING)
   * @param title the title of the alert
   * @param content the content text to display
   */
  private void showAlert(AlertType type, String title, String content) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(content);
    if (stage != null) {
      alert.initOwner(stage);
    }
    alert.show();
  }
}

// </Grok 4>
