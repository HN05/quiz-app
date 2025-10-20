package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

/** Tests the QuizPlayer.fxml + QuizPlayerController.java + QuizPlayerViewHelper.java. */
@DisplayName("QuizPlay Test")
public class QuizPlayerTest extends ApplicationTest {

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
    // Copy test.json from resources to saveDir for UI loading (overwrite if exists)
    try (InputStream is = QuizPlayerTest.class.getClassLoader().getResourceAsStream("test.json")) {
      if (is != null) {
        Files.copy(
            is, new File(saveDir, "test.json").toPath(), StandardCopyOption.REPLACE_EXISTING);
      }
    }
  }

  @Test
  public void monotest() {
    // Navigate to load quiz via UI
    clickOn("#loadButton");
    clickOn("#selectButton");
    clickOn("OK");
    // Select the quiz file in the dialog
    clickOn("test.json");
    clickOn("#selectButton");
    // Verify loaded into QuizPlayer
    assertInstanceOf(QuizPlayerController.class, Main.getController());

    Label feedbackLabel = lookup("#feedback").query();
    String correctString = "Correct!";
    String wrongString = "Wrong!";
    assertNotEquals(correctString, feedbackLabel.getText());
    assertNotEquals(wrongString, feedbackLabel.getText());
    // Click on wrong answer
    clickOn("#answer1");
    assertEquals(wrongString, feedbackLabel.getText());
    clickOn("#nextButton");
    // Click on correct one
    clickOn("#answer2");
    assertEquals(correctString, feedbackLabel.getText());
    clickOn("#nextButton");
    // Wrong
    clickOn("#answer4");
    assertEquals(wrongString, feedbackLabel.getText());
    clickOn("#nextButton");

    // Wrong
    clickOn("#answer3");
    assertEquals(wrongString, feedbackLabel.getText());
    clickOn("#nextButton");

    // Wrong
    clickOn("#answer3");
    assertEquals(wrongString, feedbackLabel.getText());

    clickOn("#nextButton");
    Label finalAnswer = lookup("#questionHeader").query();
    System.out.println(finalAnswer);
    boolean correct = finalAnswer.getText().contains("100/500");
    assertTrue(correct);

    clickOn("#nextButton");
    assertInstanceOf(HomeController.class, Main.getController());
  }
}
