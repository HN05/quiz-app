package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

/** Tests the CreateQuiz.fxml + CreateQuizController.java + CreateQuizViewHelper.java. */
@DisplayName("CreateQuizTest")
public class CreateQuizTest extends ApplicationTest {

  @AfterEach
  void tearDown() {
    // No cleanup needed
  }

  @Override
  public void start(Stage stage) throws IOException {
    Main.loadHome();
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(HomeController.class, controller);
    File saveDir = FilePickerUtil.getSaveDir();
    if (!saveDir.exists()) {
      saveDir.mkdirs();
    }
  }

  @Test
  @DisplayName("monotest")
  public void monotest() {
    // Navigate to Create Quiz
    clickOn("#createButton");
    assertInstanceOf(CreateQuizController.class, Main.getController());

    ListView<String> questionsList = lookup("#questionsList").query();
    int initialSize = questionsList.getItems().size();

    // 1. it tries to add a question when the question field is empty
    clickOn("#addQuestionButton");
    clickOn("OK");
    assertEquals(initialSize, questionsList.getItems().size());

    // 2. it tries to add a question with 3 empty options
    clickOn("#questionTextArea");
    write("Empty options");
    clickOn("#option1Field");
    write("1");
    // options 2,3,4 empty
    clickOn("#rb1");
    clickOn("#addQuestionButton");
    clickOn("OK");
    assertEquals(initialSize, questionsList.getItems().size());

    // Now add a proper question to proceed
    clickOn("#option2Field");
    write("2");
    clickOn("#option3Field");
    write("3");
    clickOn("#option4Field");
    write("4");
    clickOn("#addQuestionButton");
    assertEquals(initialSize + 1, questionsList.getItems().size());

    // Clear fields for next add
    clickOn("#questionTextArea");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    clickOn("#option1Field");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    clickOn("#option2Field");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    clickOn("#option3Field");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    clickOn("#option4Field");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);

    // Add a question
    clickOn("#questionTextArea");
    write("b");
    clickOn("#option1Field");
    write("3");
    clickOn("#option2Field");
    write("5");
    clickOn("#option3Field");
    write("6");
    clickOn("#option4Field");
    write("7");
    clickOn("#rb4");
    clickOn("#addQuestionButton");

    // Add a question
    clickOn("#questionTextArea");
    write("a");
    clickOn("#option1Field");
    write("3");
    clickOn("#option2Field");
    write("9");
    clickOn("#option3Field");
    write("2");
    clickOn("#option4Field");
    write("f");
    clickOn("#rb4");
    clickOn("#addQuestionButton");

    // Verify the question was added to the list
    assertEquals(3, questionsList.getItems().size());
    assertEquals("b", questionsList.getItems().get(1));
    assertEquals("a", questionsList.getItems().get(2));

    // Select the question for editing/removal
    clickOn("b");
    clickOn("#option1Field");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    write("4");
    clickOn("#rb1");
    clickOn("#addQuestionButton");

    // Re-select the question to make remove button visible
    clickOn("b");

    // Remove the question
    clickOn("#removeButton");

    // Verify the list has 2 questions left
    assertEquals(2, questionsList.getItems().size());
    assertEquals("a", questionsList.getItems().get(1));

    // 4. tries to create quiz without any questions
    clickOn("a");
    clickOn("#removeButton");
    // Remove the other one if any, but assuming the first test one is "Question with empty options"
    clickOn(questionsList.getItems().get(0));
    clickOn("#removeButton");
    assertEquals(0, questionsList.getItems().size());
    clickOn("#saveButton");
    clickOn("OK");
    // Verify still in create mode
    assertInstanceOf(CreateQuizController.class, Main.getController());

    // 3. tries to save quiz with empty title
    // Add a question
    clickOn("#questionTextArea");
    write("Title test question");
    clickOn("#option1Field");
    write("1");
    clickOn("#option2Field");
    write("2");
    clickOn("#option3Field");
    write("3");
    clickOn("#option4Field");
    write("4");
    clickOn("#rb1");
    clickOn("#addQuestionButton");
    assertEquals(1, questionsList.getItems().size());
    // Clear title
    clickOn("#quizNameField");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    press(KeyCode.DELETE).release(KeyCode.DELETE);
    // Leave empty
    clickOn("#saveButton");
    clickOn("#cancelButton");
    // Verify still in create mode
    assertInstanceOf(CreateQuizController.class, Main.getController());
    // Set title
    clickOn("#quizNameField");
    write("Test Title");

    // Click save
    clickOn("#saveButton");
    // Verify in save mode
    TextField fileNameField = lookup("#fileNameField").query();
    assertEquals("NewQuiz.json", fileNameField.getText());

    // 5. try to set the file name field to emtpy when saving quiz
    clickOn("#fileNameField");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    press(KeyCode.DELETE).release(KeyCode.DELETE);
    // Leave empty
    clickOn("#selectButton");
    clickOn("OK");
    // Verify dialog still open
    assertInstanceOf(CreateQuizController.class, Main.getController());

    // Then trying to set it to something not ending in .json
    clickOn("#fileNameField");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    press(KeyCode.DELETE).release(KeyCode.DELETE);
    write("saved-quiz");
    clickOn("#selectButton");
    clickOn("OK"); // Dismiss the "Quiz saved successfully!" alert

    // Verify back to home after save
    assertInstanceOf(HomeController.class, Main.getController());

    // Verify file was created as saved-quiz.json
    File savedFile = new File(FilePickerUtil.getSaveDir(), "saved-quiz.json");
    assertTrue(savedFile.exists());
    File wrongFile = new File(FilePickerUtil.getSaveDir(), "saved-quiz");
    assertFalse(wrongFile.exists());
  }
}
