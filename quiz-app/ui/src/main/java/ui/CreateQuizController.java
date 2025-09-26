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
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import persistence.QuizPersistence;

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
        .addListener((_, _, newValue) -> editingIndexChanged(newValue == null));
  }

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
      if (!option.isEmpty()) nonEmptyOptions++;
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

  @FXML
  public void handleRemoveQuestion(ActionEvent event) {
    session.removeCurrentQuestion();
    updateListView();
    clearEditingMode();
    questionsList.getSelectionModel().clearSelection();
  }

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

    File selectedFile = getSaveFile();
    if (selectedFile == null) {
      return;
    }

    try {
      QuizPersistence saver = new QuizPersistence();
      saver.save(quiz.get(), selectedFile.getPath());
      viewHelper.showAlert(Alert.AlertType.INFORMATION, "Success", "Quiz saved successfully!");
      // Optionally go back to home
      handleBack(null);
    } catch (IOException e) {
      viewHelper.showAlert(
          Alert.AlertType.ERROR, "Error", "Failed to save quiz: " + e.getMessage());
      e.printStackTrace();
    }
  }

  @FXML
  public void handleBack(ActionEvent event) {
    try {
      Main.setRoot("Home");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private File getSaveFile() {
    FileChooser chooser = new FileChooser();
    chooser.setTitle("Save Quiz");
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON Files", "*.json"));
    chooser.setInitialDirectory(
        new File(
            System.getProperty("user.dir")
                + fileSepartor
                + ".."
                + fileSepartor
                + ".."
                + fileSepartor
                + "quiz-archive"));
    return chooser.showSaveDialog(saveButton.getScene().getWindow());
  }

  private void clearEditingMode() {
    session.resetEditing();
    viewHelper.clearEditingMode();
    questionTextArea.clear();
    viewHelper.clearFields();
  }

  private void updateListView() {
    questionsList.getItems().clear();
    session.forEachQuestion(
        q -> {
          questionsList.getItems().add(q.getQuestion());
        });
  }
}
