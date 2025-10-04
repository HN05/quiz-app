package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.IOException;
import javafx.scene.control.ListView;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

/**
 * Tests the CreateQuiz.fxml + CreateQuizController.java + CreateQuizViewHelper.java.
 */
@DisplayName("CreateQuizTest")
public class CreateQuizTest extends ApplicationTest {

  @Override
  public void start(Stage stage) throws IOException {
    Main.loadHome();
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(HomeController.class, controller);
  }

  @Test
  @DisplayName("monotest")
  public void monotest() {
    // Navigate to Create Quiz
    clickOn("#createButton");
    assertInstanceOf(CreateQuizController.class, Main.getController());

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
    ListView<String> questionsList = lookup("#questionsList").query();
    assertEquals(2, questionsList.getItems().size());
    assertEquals("b", questionsList.getItems().get(0));
    assertEquals("a", questionsList.getItems().get(1));

    // Select the question for editing/removal
    clickOn("b");
    clickOn("#option1Field");
    press(KeyCode.CONTROL).press(KeyCode.A).release(KeyCode.A).release(KeyCode.CONTROL);
    write("4");
    clickOn("#rb1");
    clickOn("#addQuestionButton");

    sleep(200);

    // Re-select the question to make remove button visible
    clickOn("b");
    // Remove the question
    clickOn("#removeButton");

    // Verify the list has 1 question left
    assertEquals(1, questionsList.getItems().size());
    assertEquals("a", questionsList.getItems().get(0));

    // Go back to home
    clickOn("#backButton");
    assertInstanceOf(HomeController.class, Main.getController());
  }
}
