package ui;

import core.CreateQuizSession;
import core.QuizSaver;
import core.model.Option;
import core.model.Question;
import core.model.Quiz;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.UUID;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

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

  private CreateQuizViewLogic viewLogic;
  private CreateQuizSession session;

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    quizNameField.setText("Untitled Quiz");
    removeButton.setVisible(false);

    var options = Arrays.asList(option1Field, option2Field, option3Field, option4Field);
    var radioButtons = Arrays.asList(rb1, rb2, rb3, rb4);

    viewLogic = new CreateQuizViewLogic(options, radioButtons, removeButton, addQuestionButton);
    session = new CreateQuizSession();
    var selection = questionsList.getSelectionModel();
    selection.selectedItemProperty().addListener(new ChangeListener<String>() {
      @Override
      public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
        if (newValue == null) {
          clearEditingMode();
          return;
        }
        int newIndex = questionsList.getSelectionModel().getSelectedIndex();
        session.setEditingIndex(newIndex);
        switchQuestion(session.getCurrentQuestion());
        addQuestionButton.setText("Update Question");
        removeButton.setVisible(true);
      }
    });
  }

  @FXML
  public void handleAddQuestion(ActionEvent event) {
    String questionText = questionTextArea.getText().trim();
    if (questionText.isEmpty()) {
      showAlert(Alert.AlertType.ERROR, "Error", "Question text cannot be empty.");
      return;
    }

    String[] optionTexts = {
        option1Field.getText().trim(),
        option2Field.getText().trim(),
        option3Field.getText().trim(),
        option4Field.getText().trim()
    };

    // Check at least 2 options have text
    int nonEmptyOptions = 0;
    for (String ot : optionTexts) {
      if (!ot.isEmpty()) nonEmptyOptions++;
    }
    if (nonEmptyOptions < 2) {
      showAlert(Alert.AlertType.ERROR, "Error", "At least 2 options must have text.");
      return;
    }

    // Create options with IDs
    Option[] options = new Option[4];
    UUID[] optionIds = new UUID[4];
    for (int i = 0; i < 4; i++) {
      optionIds[i] = UUID.randomUUID();
      options[i] = new Option(optionTexts[i], optionIds[i]);
    }

    // Determine correct option ID based on radio button
    UUID correctId = viewLogic.getCorrectId(optionIds);
    
    // Create question
    Question newQuestion = new Question(questionText, correctId, options);

    session.addQuestion(newQuestion);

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
      showAlert(Alert.AlertType.ERROR, "Error", "No questions added.");
      return;
    }

    File selectedFile = getSaveFile();
    if (selectedFile == null) {
      return;
    }

    try {
      QuizSaver saver = new QuizSaver();
      saver.save(quiz.get(), selectedFile.getPath());
      showAlert(Alert.AlertType.INFORMATION, "Success", "Quiz saved successfully!");
      // Optionally go back to home
      handleBack(null);
    } catch (IOException e) {
      showAlert(Alert.AlertType.ERROR, "Error", "Failed to save quiz: " + e.getMessage());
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
    return chooser.showSaveDialog(saveButton.getScene().getWindow());
  }

  private void clearEditingMode() {
    session.resetEditing();
    viewLogic.clearEditingMode();
    clearFields();
  }

  private void clearFields() {
    questionTextArea.clear();
    viewLogic.clearFields();
  }

  private void updateListView() {
    questionsList.getItems().clear();
    session.forEachQuestion(q -> {
      questionsList.getItems().add(q.getQuestion());
    });
  }

  private void switchQuestion(Optional<Question> question) {
    question.ifPresent(q -> {
      questionTextArea.setText(q.getQuestion());
      viewLogic.loadQuestion(q);
    });
  }

  private void showAlert(Alert.AlertType type, String title, String content) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(content);
    alert.showAndWait();
  }

}