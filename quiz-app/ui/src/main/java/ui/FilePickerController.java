package ui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * Controller for the custom FilePicker.fxml dialog. Handles load (list selection) and save (name input) modes
 * for selecting or creating JSON quiz files in the quiz-archive directory. Returns the selected/created file
 * via a result property after dialog close.
 */
public class FilePickerController implements Initializable {

  @FXML private Label titleLabel;
  @FXML private VBox loadVBox;
  @FXML private ListView<String> filesList;
  @FXML private VBox saveVBox;
  @FXML private TextField fileNameField;
  @FXML private Button selectButton;
  @FXML private Button cancelButton;

  private boolean isSaveMode = false;
  private Stage stage;
  private Optional<File> result = Optional.empty();
  private final File saveDir = FilePickerUtil.getSaveDir();

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    // Default to load mode UI
    updateUI();
  }

  public void setMode(boolean isSave) {
    this.isSaveMode = isSave;
    updateUI();
  }

  private void updateUI() {
    titleLabel.setText(isSaveMode ? "Save Quiz" : "Load Quiz");
    loadVBox.setVisible(!isSaveMode);
    saveVBox.setVisible(isSaveMode);
    selectButton.setText(isSaveMode ? "Save" : "Open");
    if (!isSaveMode) {
      loadFiles();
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

  public Optional<File> getResult() {
    return result;
  }

  private void setResult(Optional<File> newResult) {
    this.result = newResult;
  }

  @FXML
  private void handleSelect() {
    if (isSaveMode) {
      String name = fileNameField.getText().trim();
      if (name.isEmpty()) {
        showAlert(AlertType.ERROR, "Error", "File name cannot be empty.");
        return;
      }
      if (!name.toLowerCase().endsWith(".json")) {
        name += ".json";
      }
      File file = new File(saveDir, name);
      setResult(Optional.of(file));
    } else {
      String name = filesList.getSelectionModel().getSelectedItem();
      if (name == null) {
        showAlert(AlertType.ERROR, "Error", "No file selected.");
        return;
      }
      File file = new File(saveDir, name);
      setResult(Optional.of(file));
    }
    stage.close();
  }

    @FXML
    private void handleCancel() {
        stage.close();
    }

    private void loadFiles() {
        filesList.getItems().clear();
        if (!saveDir.exists()) {
            if (!saveDir.mkdirs()) {
                showAlert(AlertType.WARNING, "Warning", "Could not create quiz-archive directory.");
            }
            return;
        }
        File[] files = saveDir.listFiles((dir, n) -> n.toLowerCase().endsWith(".json"));
        if (files != null) {
            for (File f : files) {
                filesList.getItems().add(f.getName());
            }
        }
    }

    private void showAlert(AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        if (stage != null) {
            alert.initOwner(stage);
        }
        alert.showAndWait();
    }
}