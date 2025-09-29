package ui;

import core.QuizFactory;
import core.model.Quiz;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.FileSystems;
import java.util.Arrays;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
<<<<<<< HEAD
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
=======
import javafx.scene.control.*;
>>>>>>> de2487429bcb6468c1084e159c736ca46320cacf
import persistence.QuizPersistence;

/**
 * Controller for the CreateQuiz.fxml view, responsible for handling user interactions during quiz
 * creation. It manages the addition, editing, removal, and saving of questions within a quiz,
 * integrating with the {@link CreateQuizModule} for business logic and {@link CreateQuizViewLogic}
 * for UI-specific behaviors.
 *
 * <p>This class initializes the UI components, sets up event listeners for dynamic updates (e.g.,
 * list selection changes), and provides handlers for buttons like Add Question, Save, and Back. It
 * ensures validation (e.g., non-empty questions and at least two options) before processing
 * actions.
 *
 * @author Thobias Knudsen and Henrik Nordvik
 * @version 1.0
 * @see CreateQuizModule
 * @see CreateQuizViewLogic
 * @see persistence.QuizPersistence
 */
public class CreateQuizController implements Controller, Initializable {

  @FXML private TextField quizNameField;
  @FXML private TextArea questionTextArea;
  @FXML private TextField option1Field;
  @FXML private TextField option2Field;
  @FXML private TextField option3Field;
  @FXML private TextField option4Field;
  @FXML private RadioButton rb1;
  @FXML private RadioButton rb2;
  @FXML private RadioButton rb3;
  @FXML private RadioButton rb4;
  @FXML private ListView<String> questionsList;
  @FXML private Button addQuestionButton;
  @FXML private Button saveButton;
  @FXML private Button removeButton;

  private CreateQuizViewHelper viewHelper;
  private QuizFactory session;
  private final String fileSepartor = FileSystems.getDefault().getSeparator();

  /**
   * Initializes the controller after FXML injection. Sets default values, configures the view
   * logic, creates a new session, and adds a listener for list selection changes to toggle editing
   * mode.
   *
   * @param location (unused) the location used to resolve relative paths for the root object
   * @param resources (unused) the resources used to localize the root object
   */
  @Override
  public void initialize(URL location, ResourceBundle resources) {
    quizNameField.setText("Untitled Quiz");
    removeButton.setVisible(false);

    var options = Arrays.asList(option1Field, option2Field, option3Field, option4Field);
    var radioButtons = Arrays.asList(rb1, rb2, rb3, rb4);

    viewHelper = new CreateQuizViewHelper(options, radioButtons, removeButton, addQuestionButton);
    session = new QuizFactory();
    var selection = questionsList.getSelectionModel();
    selection
        .selectedItemProperty()
        .addListener((unused1, unused2, newValue) -> editingIndexChanged(newValue == null));
  }

  /**
   * Handles changes in the selected question in the list view. Clears editing mode if no item is
   * selected; otherwise, loads the selected question into the UI fields and enables update/remove
   * buttons.
   *
   * @param noneSelected true if no question is selected, false otherwise
   */
  private void editingIndexChanged(boolean noneSelected) {
    if (noneSelected) {
      clearEditingMode();
      return;
    }
    int newIndex = questionsList.getSelectionModel().getSelectedIndex();
    session.setEditingIndex(newIndex);
    session
        .getCurrentQuestion()
        .ifPresent(
            q -> {
              questionTextArea.setText(q.getQuestion());
              viewHelper.loadQuestion(q);
            });
    addQuestionButton.setText("Update Question");
    removeButton.setVisible(true);
  }

  /**
   * Handles the "Add Question" or "Update Question" button click. Validates the question text and
   * options (at least two non-empty), determines the correct answer, adds or updates the question
   * in the session, refreshes the list, and clears the form.
   *
   * @param event the action event from the button click
   */
  @FXML
  public void handleAddQuestion(ActionEvent event) {
    String questionText = questionTextArea.getText().trim();
    if (questionText.isEmpty()) {
      viewHelper.showAlert(Alert.AlertType.ERROR, "Error", "Question text cannot be empty.");
      return;
    }

    String[] optionTexts = viewHelper.getOptionTexts();

    // Check at least 2 options have text
    int nonEmptyOptions = 0;
    for (String option : optionTexts) {
      if (!option.isEmpty()) {
        nonEmptyOptions++;
      }
    }
    if (nonEmptyOptions < 2) {
      viewHelper.showAlert(Alert.AlertType.ERROR, "Error", "At least 2 options must have text.");
      return;
    }

    // Determine correct option ID based on radio button
    int correctIndex = viewHelper.getCorrectIndex();

    session.addQuestion(questionText, optionTexts, correctIndex);

    updateListView();
    clearEditingMode();
    questionsList.getSelectionModel().clearSelection();
  }

  /**
   * Handles the "Remove Question" button click. Removes the currently selected question from the
   * session, refreshes the list, and clears the editing mode.
   *
   * @param event the action event from the button click
   */
  @FXML
  public void handleRemoveQuestion(ActionEvent event) {
    session.removeCurrentQuestion();
    updateListView();
    clearEditingMode();
    questionsList.getSelectionModel().clearSelection();
  }

  /**
   * Handles the "Save Quiz" button click. Validates the quiz name and ensures at least one question
   * exists, then prompts for a file location and saves the quiz as JSON using {@link
   * QuizPersistence}. Shows success or error alerts accordingly.
   *
   * @param event the action event from the button click
   * @throws IOException if saving fails (e.g., file write error)
   */
  @FXML
  public void handleSaveQuiz(ActionEvent event) {

    String name = quizNameField.getText().trim();
    if (name.isEmpty()) {
      name = "Untitled Quiz";
    }
    Optional<Quiz> quiz = session.createQuiz(name);
    if (quiz.isEmpty()) {
      viewHelper.showAlert(Alert.AlertType.ERROR, "Error", "No questions added.");
      return;
    }

    Optional<File> selectedFile = FilePickerUtil.createQuizFile(saveButton.getScene().getWindow());
    if (selectedFile.isEmpty()) {
      return;
    }

    String filePath = selectedFile.get().getPath();
    QuizPersistence saver = new QuizPersistence();

    try {
      saver.save(quiz.get(), filePath);
    } catch (IOException e) {
      viewHelper.showAlert(
          Alert.AlertType.ERROR, "Error", "Failed to save quiz: " + e.getMessage());
      e.printStackTrace();
      return;
    }
    viewHelper.showAlert(Alert.AlertType.INFORMATION, "Success", "Quiz saved successfully!");
    handleBack(null);
  }

  /**
   * Handles the "Back" button click (or programmatic navigation). Loads the Home.fxml view,
   * replacing the current root.
   *
   * @param event the action event from the button click (nullable for programmatic calls)
   * @throws IOException if loading the FXML fails
   */
  @FXML
  public void handleBack(ActionEvent event) {
    try {
      Main.setRoot("Home");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  /**
   * Opens a file chooser dialog for selecting a save location for the quiz. Filters for JSON files
   * only.
   *
   * @return the selected file, or null if canceled
   */
  private File getSaveFile() {
    FileChooser chooser = new FileChooser();
    chooser.setTitle("Save Quiz");
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON Files", "*.json"));
    return chooser.showSaveDialog(saveButton.getScene().getWindow());
  }

  /**
   * Clears the editing mode by resetting the session, clearing UI fields, and resetting the add
   * button text.
   */
  private void clearEditingMode() {
    session.resetEditing();
    viewHelper.clearEditingMode();
    questionTextArea.clear();
    viewHelper.clearFields();
  }

  /**
   * Updates the questions list view by clearing it and repopulating with current questions from the
   * session.
   */
  private void updateListView() {
    questionsList.getItems().clear();
    session.forEachQuestion(
        q -> {
          questionsList.getItems().add(q.getQuestion());
        });
  }
}
