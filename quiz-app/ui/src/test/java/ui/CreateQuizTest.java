package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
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
import ui.util.RemoteQuizAccess;

/** Tests the CreateQuiz.fxml + CreateQuizController.java + CreateQuizViewHelper.java. */
@DisplayName("CreateQuizTest")
class CreateQuizTest extends ApplicationTest {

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

  private void mockRemote() throws Exception {
    // Create mock
    remote = mock(RemoteQuizAccess.class);
    when(remote.putRemoteQuiz(any())).thenReturn(Optional.empty());
    when(remote.getQuizNamesRemote()).thenReturn(List.of("Quiz1", "Quiz2", "Quiz3"));
    // Inspired by this:
    // https://stackoverflow.com/questions/1196192/how-to-read-the-value-of-a-private-field-from-a-different-class-in-java
    Field field = QuizPickerUtil.class.getDeclaredField("remote");
    field.setAccessible(true);
    field.set(null, remote);
  }

  private void navigateToScreen() {
    clickOn("#createButton");
    assertInstanceOf(CreateQuizController.class, Main.getController());
  }

  private void initFields() {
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
    navigateToScreen();

    initFields();

    mockRemote();

    // try to add empty question
    clickAddQuestion();
    clickOn("OK");
    assertEquals(0, questionsList.getItems().size());

    // 2. it tries to add a question with 3 empty options
    clickOn("#questionTextArea");
    write("Empty options");
    clickOn("#option1Field");
    write("1");
    // options 2,3,4 empty
    clickAddQuestion();

    clickOn("OK");
    assertEquals(0, questionsList.getItems().size());

    // Now add a proper question to proceed
    clickOn("#option2Field");
    write("2");
    clickOn("#option3Field");
    write("3");
    clickOn("#option4Field");
    write("4");
    clickOn("#addQuestionButton");

    assertEquals(1, questionsList.getItems().size());

    // Clear fields for next add, interact makes it run on main thread
    interact(
        () -> {
          questionTextArea.clear();
          optionField1.clear();
          optionField2.clear();
          optionField3.clear();
          optionField4.clear();
        });

    // Add a question
    fillQuestion("b");
    fillOptions();
    clickOn("#rb4");
    clickAddQuestion();

    // Add a question
    fillQuestion("a");
    fillOptions();
    clickOn("#rb4");
    clickAddQuestion();

    // Verify the question was added to the list
    assertEquals(3, questionsList.getItems().size());
    assertEquals("b", questionsList.getItems().get(1));
    assertEquals("a", questionsList.getItems().get(2));

    // Select the question for editing/removal
    clickOn("b");
    interact(
        () -> {
          optionField1.clear();
        });
    clickOn("#option1Field");
    write("42");
    clickAddQuestion();

    clickOn("b");
    clickRemoveButton();

    // Verify the list has 2 questions left
    assertEquals(2, questionsList.getItems().size());
    assertEquals("a", questionsList.getItems().get(1));

    // 4. tries to create quiz without any questions
    clickOn("a");
    clickRemoveButton();
    // Remove the other one if any, but assuming the first test one is "Question
    // with empty options"
    clickOn(questionsList.getItems().get(0));
    clickRemoveButton();
    assertEquals(0, questionsList.getItems().size());
    // clickOn("#saveButton");
    // clickOn("OK");
    // // Verify still in create mode
    // assertInstanceOf(CreateQuizController.class, Main.getController());
    //
    // // 3. tries to save quiz with empty title
    // // Add a question
    // fillQuestion("T");
    // fillOptions();
    // clickAddQuestion();
    //
    // assertEquals(1, questionsList.getItems().size());
    //
    // // Leave empty
    // clickOn("#saveButton");
    // clickOn("#cancelButton");
    // // Verify still in create mode
    // assertInstanceOf(CreateQuizController.class, Main.getController());
    // // Set title
    //
    // // Click save
    // clickOn("#saveButton");
    // TextField fileNameField = lookup("#fileNameField").query();
    // // Verify in save mode
    // assertEquals("NewQuiz.json", fileNameField.getText());
    //
    // // 5. try to set the file name field to emtpy when saving quiz
    // interact(
    //     () -> {
    //       fileNameField.clear();
    //     });
    // // Leave empty
    // clickOn("#selectButton");
    // clickOn("OK");
    // // Verify dialog still open
    // assertInstanceOf(CreateQuizController.class, Main.getController());
    //
    // // Then trying to set it to something valid
    // interact(
    //     () -> {
    //       fileNameField.clear();
    //     });
    // clickOn("#fileNameField");
    // write("quiz");
    // clickOn("#selectButton");
    // clickOn("OK"); // Dismiss the "Quiz saved successfully!" alert
    //
    // // Verify back to home after save
    // assertInstanceOf(HomeController.class, Main.getController());
  }
}
