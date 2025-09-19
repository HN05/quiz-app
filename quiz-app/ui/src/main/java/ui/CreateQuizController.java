package ui;

import core.QuizSaver;
import core.model.Option;
import core.model.Question;
import core.model.Quiz;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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

  private List<Question> questions = new ArrayList<>();
  private int editingIndex = -1;
  private CreateQuizViewLogic viewLogic;

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    quizNameField.setText("Untitled Quiz");
    removeButton.setVisible(false);

    var options = Arrays.asList(option1Field, option2Field, option3Field, option4Field);
    var radioButtons = Arrays.asList(rb1, rb2, rb3, rb4);

    viewLogic = new CreateQuizViewLogic(options, radioButtons);

    // Handle ListView selection for editing
    questionsList.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
      @Override
      public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
        if (newValue != null) {
          String selected = newValue.toString();
          if (selected.matches("^\\d+\\. .*")) {
            try {
              editingIndex = Integer.parseInt(selected.substring(0, selected.indexOf('.'))) - 1;
              if (editingIndex >= 0 && editingIndex < questions.size()) {
                loadQuestionToFields(questions.get(editingIndex));
                addQuestionButton.setText("Update Question");
                removeButton.setVisible(true);
              }
            } catch (NumberFormatException e) {
              // Invalid selection format, ignore
            }
          }
        } else {
          clearEditingMode();
        }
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
    UUID correctId = null;
    RadioButton selectedRb = (RadioButton) toggleGroup.getSelectedToggle();
    if (selectedRb != null) {
      if (selectedRb == rb1) correctId = optionIds[0];
      else if (selectedRb == rb2) correctId = optionIds[1];
      else if (selectedRb == rb3) correctId = optionIds[2];
      else if (selectedRb == rb4) correctId = optionIds[3];
    }
    if (correctId == null) {
      showAlert(Alert.AlertType.ERROR, "Error", "Please select a correct option.");
      return;
    }

    // Create question
    Question newQuestion = new Question(questionText, correctId, options);

    if (editingIndex >= 0) {
      // Update existing question
      questions.set(editingIndex, newQuestion);
    } else {
      // Add new question
      questions.add(newQuestion);
    }

    updateListView();
    clearEditingMode();
    questionsList.getSelectionModel().clearSelection();
  }

  @FXML
  public void handleRemoveQuestion(ActionEvent event) {
    if (editingIndex < 0) {
      return;
    }
    questions.remove(editingIndex);
    updateListView();
    clearEditingMode();
    questionsList.getSelectionModel().clearSelection();
  }

  @FXML
  public void handleSaveQuiz(ActionEvent event) {
    if (questions.isEmpty()) {
      showAlert(Alert.AlertType.ERROR, "Error", "No questions added.");
      return;
    }

    String name = quizNameField.getText().trim();
    if (name.isEmpty()) {
      name = "Untitled Quiz";
    }
    Quiz quiz = new Quiz(questions, name);

    File selectedFile = getSaveFile();
    if (selectedFile == null) {
      return;
    }

    try {
      QuizSaver saver = new QuizSaver();
      saver.save(quiz, selectedFile.getPath());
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

  private void clearFields() {
    questionTextArea.clear();
    option1Field.clear();
    option2Field.clear();
    option3Field.clear();
    option4Field.clear();
    toggleGroup.selectToggle(rb1);
  }

  private void clearEditingMode() {
    editingIndex = -1;
    addQuestionButton.setText("Add Question");
    removeButton.setVisible(false);
    clearFields();
  }

  private void updateListView() {
    questionsList.getItems().clear();
    for (int i = 0; i < questions.size(); i++) {
      questionsList.getItems().add((i + 1) + ". " + questions.get(i).getQuestion());
    }
  }

  private void loadQuestionToFields(Question q) {
    questionTextArea.setText(q.getQuestion());
    Option[] opts = q.getOptions();
    option1Field.setText(opts.length > 0 ? opts[0].getOptionString() : "");
    option2Field.setText(opts.length > 1 ? opts[1].getOptionString() : "");
    option3Field.setText(opts.length > 2 ? opts[2].getOptionString() : "");
    option4Field.setText(opts.length > 3 ? opts[3].getOptionString() : "");

    UUID correctId = q.getCorrectOptionId();
    if (correctId != null) {
      for (int i = 0; i < 4; i++) {
        if (opts.length > i && opts[i].getId().equals(correctId)) {
          switch (i) {
            case 0:
              toggleGroup.selectToggle(rb1);
              break;
            case 1:
              toggleGroup.selectToggle(rb2);
              break;
            case 2:
              toggleGroup.selectToggle(rb3);
              break;
            case 3:
              toggleGroup.selectToggle(rb4);
              break;
            default:
              // Unexpected index, no action
              break;
          }
          break;
        }
      }
    }
  }

  private void showAlert(Alert.AlertType type, String title, String content) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(content);
    alert.showAndWait();
  }

}