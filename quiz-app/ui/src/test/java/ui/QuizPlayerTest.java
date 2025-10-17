package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.QuizSession;
import core.QuizStorage;
import core.model.Quiz;
import java.io.IOException;
import java.io.InputStream;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import persistence.FileQuizStorage;

/** Tests the QuizPlayer.fxml + QuizPlayerController.java + QuizPlayerViewHelper.java. */
@DisplayName("QuizPlay Test")
public class QuizPlayerTest extends ApplicationTest {

  @Override
  public void start(Stage stage) throws IOException {
    Main.loadHome();
    /* InputStream filePath = QuizPlayerTest.class.getClassLoader().getResourceAsStream("quiz.json"); */
    String path = getClass().getClassLoader().getResource("quiz.json").getPath();
    QuizStorage storage = new FileQuizStorage();
    Quiz quiz = storage.load(path);
    /* Quiz quiz = storage.load(filePath); */
    QuizSession session = QuizSession.getInstance();
    session.setQuiz(quiz);
    Main.setRoot("QuizPlayer");
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(QuizPlayerController.class, controller);
  }

  @Test
  public void monotest() {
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

    Label finalAnswer = lookup("#questionHeader").query();
    boolean correct = finalAnswer.getText().contains("100/400");
    assertTrue(correct);
    clickOn("#nextButton");

    assertInstanceOf(HomeController.class, Main.getController());
  }
}
