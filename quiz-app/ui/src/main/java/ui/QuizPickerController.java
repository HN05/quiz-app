// <Grok 4>

package ui;

import core.Quiz;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ui.util.RemoteQuizAccess;

/**
 * Controller for the custom FilePicker.fxml dialog. Handles load (list selection) and save (name
 * input) modes for selecting or creating JSON quiz files in the quiz-archive directory. Returns the
 * selected/created file via a quizName property after dialog close.
 */
public class QuizPickerController implements Initializable {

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
  private RemoteQuizAccess remote;

  // <Grok 4>

  /**
   * The quizName of the file selection, containing the selected or created file, or empty if
   * canceled.
   */
  private Optional<String> quizName = Optional.empty();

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
    // connect to remote
    this.remote = new RemoteQuizAccess();
    // Add listener for selection to prefill text field in save mode
    filesList
        .getSelectionModel()
        .selectedItemProperty()
        .addListener(
            (observable, oldValue, newValue) -> {
              if (newValue != null && isSaveMode) {
                fileNameField.setText(newValue);
              }
            });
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
   * @throws IOException possibly throws IOException from updateUi
   */
  public void setMode(boolean isSave) throws IOException {
    this.isSaveMode = isSave;
    updateUi();
  }

  // </Grok 4>
  /** Gets the quiz object from the server. */
  public Optional<Quiz> getRemoteQuiz() throws IOException {
    if (this.quizName.isPresent()) {
      return Optional.ofNullable(this.remote.getRemoteQuiz(this.quizName.get()));
    } else {
      return Optional.empty();
    }
  }

  /**
   * Puts the Quiz object in the server.
   *
   * @param quiz The Quiz you want to add. Cannot be empty
   * @return Returns true if successfull and false otherwise
   * @throws IOException Possibly throws io exception from RemoteQuizAccess.putRemoteQuiz or
   */
  public Boolean addRemoteQuiz(Optional<Quiz> quiz) throws IOException {

    // if quiz is empty then its an invalid state
    if (quiz.isEmpty()) {
      throw new IllegalArgumentException("given quiz is empty");
    }

    // if quizName is present it means the quizName is successfullt set
    if (this.quizName.isPresent()) {
      String quizName =
          quiz.get().getName(); // Use quiz name to check if it already exists in the remote server
      boolean exists = false;
      try {
        List<String> existingNames = this.remote.getQuizNamesRemote();
        exists = existingNames.contains(quizName);
      } catch (IOException e) {
        // Log but assume non-existent (proceed to create)
        e.printStackTrace();
      }
      if (exists) {
        // Confirm overwrite
        Alert confirmAlert = new Alert(AlertType.CONFIRMATION);
        confirmAlert.setTitle("Overwrite Existing Quiz");
        confirmAlert.setHeaderText(null);
        confirmAlert.setContentText("Quiz '" + quizName + "' already exists. Overwrite it?");
        confirmAlert.initOwner(stage); // Modal on dialog
        Optional<ButtonType> result = confirmAlert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.OK) {
          return false; // Canceled
        }
      }

      Optional<Integer> status = this.remote.putRemoteQuiz(quiz.get());
      if (status.isPresent()) {
        if (status.get() == 500) {
          // When server returns 500 it means it could not create the quiz because it already exists
          showAlert(Alert.AlertType.ERROR, "Error", "Failed to create quiz. It already exists");
        } else {
          showAlert(Alert.AlertType.ERROR, "Error", "Failed to create quiz: " + status.get());
        }
        return false;
      }
      return true;
    }

    // if quizName is not set then throw. It should not happen when calling this function
    throw new IllegalStateException(
        "quiz name is not set when calling addRemoteQuiz. This is not allowed");
  }

  // <Grok 4>

  /**
   * Updates the UI elements based on the current mode (save or load). Configures visibility of
   * load/save sections, button texts, and initializes mode-specific content.
   *
   * @throws IOException possible throws IOException from getFileNames
   */
  private void updateUi() throws IOException {
    titleLabel.setText(isSaveMode ? "Save Quiz" : "Load Quiz");
    loadVbox.setVisible(true); // Always show list (for selection in load, browsing in save)
    saveVbox.setVisible(isSaveMode); // Text field only in save mode
    selectButton.setText(isSaveMode ? "Save" : "Open");
    getFileNames(); // Always populate list
    if (isSaveMode) {
      fileNameField.setText(""); // Start empty; selection will prefill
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
   * Retrieves the quizName of the file selection after the dialog is closed.
   *
   * @return an Optional containing the selected or created File, or empty if the operation was
   *     canceled
   */
  public Optional<String> getQuizName() {
    return quizName;
  }

  /**
   * Sets the quizName of the file selection.
   *
   * @param newResult the Optional containing the File to set, or empty for no quizName
   */
  private void setQuizName(Optional<String> newResult) {
    this.quizName = newResult;
  }

  /**
   * Handles the selection action (Open in load mode, Save in save mode). Validates input based on
   * mode, constructs the File, sets the quizName, and closes the dialog. Shows an error alert if
   * validation fails.
   */
  @FXML
  private void handleSelect() {

    // if add quiz mode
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
      setQuizName(Optional.of(name));
    }

    // if get quiz mode
    else {
      String name = filesList.getSelectionModel().getSelectedItem();
      if (name == null) {
        showAlert(AlertType.ERROR, "Error", "No file selected.");
        return;
      }
      setQuizName(Optional.of(name));
    }

    stage.close();
  }

  /** Handles the cancel action by closing the dialog without setting a quizName. */
  @FXML
  private void handleCancel() {
    stage.close();
  }

  /**
   * Gets all file names stored on the remote.
   *
   * <p>Loads the list of existing JSON files in the save directory into the filesList ListView.
   * Creates the directory if it does not exist and shows a warning if creation fails.
   *
   * @throws IOException possibly throws IOException from RemoteQuizAccess.getQuizNamesRemote
   */
  // </Grok 4>
  private void getFileNames() throws IOException {
    filesList.getItems().clear();
    List<String> quizNames = this.remote.getQuizNamesRemote();
    for (String name : quizNames) {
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
