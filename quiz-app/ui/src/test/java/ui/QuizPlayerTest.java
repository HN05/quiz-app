package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.DummyQuizData;
import core.Quiz;
import java.io.IOException;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import ui.util.QuizSession;

/** Tests the QuizPlayer.fxml + QuizPlayerController.java + QuizPlayerViewHelper.java. */
@DisplayName("QuizPlayerTest")
class QuizPlayerTest extends ApplicationTest {

  Quiz dummy_quiz;

  @Override
  public void start(Stage stage) throws IOException {
    Main.setup();
    dummy_quiz = DummyQuizData.getDummyQuiz();
    QuizSession session = QuizSession.getInstance();
    session.setQuiz(dummy_quiz);
    Main.setPage(Main.Page.QuizPlayer);
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(QuizPlayerController.class, controller);
  }

  void click_correct_answer() {
    
  }

  @Test
  void monotest() {

    Label feedbackLabel = lookup("#feedback").query();
    String correctString = "Correct!";
    String wrongString = "Wrong!";
    assertNotEquals(correctString, feedbackLabel.getText());
    assertNotEquals(wrongString, feedbackLabel.getText());

    sleep(1000);
    // Click on wrong answer
    clickOn("#answer1");
    assertEquals(wrongString, feedbackLabel.getText());
    clickOn("#nextButton");

    sleep(1000);
    // Click on correct one
    clickOn("#answer2");
    assertEquals(wrongString, feedbackLabel.getText());
    clickOn("#nextButton");

    sleep(1000);
    // Wrong
    clickOn("#answer4");
    assertEquals(wrongString, feedbackLabel.getText());
    clickOn("#nextButton");

    sleep(1000);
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
