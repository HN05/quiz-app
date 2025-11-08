package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import core.DummyQuizData;
import ui.util.RemoteQuizAccess;

/** Tests the QuizPicker.fxml + QuizPickerController.java + QuizPickerUtil.java. */
@DisplayName("QuizPickerTest")
class QuizPickerTest extends ApplicationTest {

  RemoteQuizAccess remote;
  Button addQuestionButton;
  Button removeButton;
  ListView<String> questionsList;
  TextArea questionTextArea;
  TextField optionField1;
  TextField optionField2;
  TextField optionField3;
  TextField optionField4;
  TextField[] optionArray;

  @Override
  public void start(Stage stage) throws IOException {
    Main.setup();
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(HomeController.class, controller);
  }

  private void initCreateQuizScreen() {
    clickOn("#createButton");
    assertInstanceOf(CreateQuizController.class, Main.getController());

    removeButton = lookup("#removeButton").query();
    addQuestionButton = lookup("#addQuestionButton").query();
    questionsList = lookup("#questionsList").query();
    questionTextArea = lookup("#questionTextArea").query();
    optionField1 = lookup("#option1Field").query();
    optionField2 = lookup("#option2Field").query();
    optionField3 = lookup("#option3Field").query();
    optionField4 = lookup("#option4Field").query();
    optionArray = new TextField[] {optionField1, optionField2, optionField3, optionField4};
  }

  private void mockRemote() throws Exception {
    // Create mock
    remote = mock(RemoteQuizAccess.class);
    when(remote.saveRemoteQuiz(any())).thenReturn(Optional.empty());
    when(remote.getQuizNamesRemote()).thenReturn(List.of("Quiz1", "Quiz2", "Quiz3"));
    when(remote.getRemoteQuiz(null)).thenReturn(DummyQuizData.getDummyQuiz());
    when(remote.deleteRemoteQuiz(null)).thenReturn(Optional.empty());
    // Inspired by this:
    // https://stackoverflow.com/questions/1196192/how-to-read-the-value-of-a-private-field-from-a-different-class-in-java
    Field field = QuizPickerUtil.class.getDeclaredField("remote");
    field.setAccessible(true);
    field.set(null, remote);
  }

  private void clickAddQuestion() {
    interact(
        () -> {
          addQuestionButton.fire();
        });
  }

  private void clickRemoveButton() {
    interact(
        () -> {
          removeButton.fire();
        });
  }

  private void fillOptions(String[] texts) {
    interact(
        () -> {
          for (int i = 0; i < optionArray.length; i++) {
            optionArray[i].setText(texts[i]);
          }
        });
  }

  private void fillOptions() {
    fillOptions(new String[] {"1", "2", "3", "4"});
  }

  private void fillQuestion(String text) {
    interact(
        () -> {
          questionTextArea.setText(text);
        });
  }

  @Test
  @DisplayName("monotest")
  void monotest() throws Exception {

    // try to overwrite quiz existing quiz
    initCreateQuizScreen();
    mockRemote();
    fillQuestion("b");
    fillOptions();
    clickOn("#rb2");
    clickAddQuestion();
    clickOn("#saveButton");
    clickOn("#quizNameField");
    write("Quiz1");
    clickOn("#selectButton"); 
    clickOn("Cancel"); // Dissaprove the "Overwrite Quiz" alert
    clickOn("#saveButton");
    clickOn("#quizNameField");
    write("Quiz1");
    clickOn("#selectButton");
    clickOn("OK"); // Approve the "Overwrite Quiz" alert
    clickOn("OK"); // Success screen afterwards

    mockRemote();
    clickOn("#deleteButton");
    clickOn("Quiz1");
    clickOn("#selectButton");
    clickOn("OK"); // Success alert
    verify(remote).deleteRemoteQuiz("Quiz1");

    // try to get quiz
    clickOn("#loadButton");
    clickOn("Quiz2");
    clickOn("#selectButton");
    verify(remote).getRemoteQuiz("Quiz2");
  }
}
