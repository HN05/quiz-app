// <Grok 4>

package ui;

import core.Quiz;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Objects;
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
  @FXML private ListView<String> quizList;
  @FXML private VBox saveVbox;
  @FXML private TextField quizNameField;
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
   * Constructs controller with remote object
   *
   * @param remote the remote access object used for calling server
   */
  @SuppressFBWarnings(
      value = "EI_EXPOSE_REP2",
      justification = "It is fine, no way to copy the remote")
  public QuizPickerController(RemoteQuizAccess remote) {
    this.remote = remote;
  }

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
    // Add listener for selection to prefill text field in save mode
    quizList
        .getSelectionModel()
        .selectedItemProperty()
        .addListener(
            (observable, oldValue, newValue) -> {
              if (newValue != null && isSaveMode) {
                quizNameField.setText(newValue);
              }
            });

    updateUi();
  }

  /**
   * Sets the mode of the dialog to either save (true) or load (false) and updates the UI to reflect
   * the change.
   *
   * @param isSave true for save mode, false for load mode
   */
  public void setMode(boolean isSave) {
    isSaveMode = isSave;
    updateUi();
  }

  // </Grok 4>
  /** Gets the quiz object from the server. */
  public Optional<Quiz> getRemoteQuiz() {
    if (quizName.isPresent()) {
      try {
        Optional<Quiz> optionalQuiz = Optional.ofNullable(remote.getRemoteQuiz(quizName.get()));
        return optionalQuiz;
      } catch (IOException e) {
        showAlert(AlertType.ERROR, "RemoteQuizAccess.getRemoteQuiz Failed", "Unknown error");
      }
    }
    return Optional.empty();
  }

  /**
   * Puts the Quiz object in the server.
   *
   * @param quiz The Quiz you want to add. Cannot be empty
   * @return Returns true if successfull and false otherwise
   */
  public boolean saveRemoteQuiz(Quiz quiz) {
    Objects.requireNonNull(quiz);

    // if quizName is present it means it will be overwritten by this new quiz
    List<String> existingNames;
    try {
      existingNames = remote.getQuizNamesRemote();
    } catch (IOException e) {
      return false;
    }

    boolean exists = existingNames.contains(quiz.getName());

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

    Optional<Integer> status;
    try {
      status = remote.saveRemoteQuiz(quiz);
    } catch (IOException e) {
      return false;
    }
    if (status.isPresent()) {
      showAlert(Alert.AlertType.ERROR, "Error", "Failed to create quiz: " + status.get());
    }
    showAlert(AlertType.INFORMATION, "Create Quiz Status", "Success! Quiz created");
    return status.isEmpty();
  }

  /**
   * @return boolean true when successfully deleted and false
   */
  public boolean deleteRemoteQuiz() {
    if (this.quizName.isEmpty()) {
      throw new IllegalStateException(
          "QuizPickerController.quizName is empty when calling QuizPickerController.deleteRemoteQuiz");
    }

    Optional<Integer> status = Optional.empty();
    try {
      remote.deleteRemoteQuiz(quizName.get());
    } catch (IOException e) {
      return false;
    }
    if (status.isPresent()) {
      showAlert(
          AlertType.WARNING,
          "QuizPickerController.deleteRemoteQuiz Failed",
          "Failed to delete quiz with HTTP kode: " + status.get());
      return false;
    }
    showAlert(AlertType.INFORMATION, "Delete Quiz Status", "Success! Quiz deleted");
    return true;
  }

  // <Grok 4>

  /**
   * Updates the UI elements based on the current mode (save or load). Configures visibility of
   * load/save sections, button texts, and initializes mode-specific content.
   *
   * @throws IOException possible throws IOException from getFileNames
   */
  private void updateUi() {
    titleLabel.setText(isSaveMode ? "Save Quiz" : "Load Quiz");
    loadVbox.setVisible(true); // Always show list (for selection in load, browsing in save)
    saveVbox.setVisible(isSaveMode); // Text field only in save mode
    if (isSaveMode) {
      quizNameField.setText(""); // Start empty; selection will prefill
    }
    try {
      updateQuizList();
    } catch (IOException e) {
      showAlert(AlertType.ERROR, "Could not fetch quizzes", "Check that the server is running");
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
      String name = quizNameField.getText().trim();
      if (name.isEmpty()) {
        showAlert(AlertType.ERROR, "Error", "File name cannot be empty.");
        return;
      }
      if (name.toLowerCase().endsWith(".json")) {
        showAlert(AlertType.ERROR, "Error", "File name should not end with '.json'");
        return;
      }
      setQuizName(Optional.of(name));
    } else { // if get quiz mode
      String name = quizList.getSelectionModel().getSelectedItem();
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
  private void updateQuizList() throws IOException {
    quizList.getItems().clear();
    List<String> quizNames = this.remote.getQuizNamesRemote();
    for (String name : quizNames) {
      quizList.getItems().add(name);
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
  public void showAlert(AlertType type, String title, String content) {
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
