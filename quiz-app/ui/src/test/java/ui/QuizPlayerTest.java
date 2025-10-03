package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import core.QuizIo;
import core.QuizSession;
import core.model.Quiz;
import java.io.IOException;
import java.io.InputStream;

import javafx.scene.control.Label;
import javafx.stage.Stage;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import persistence.QuizPersistence;

@DisplayName("QuizPlay Test")
public class QuizPlayerTest extends ApplicationTest {

  @Override
  public void start(Stage stage) throws IOException {
    Main.loadHome();
    InputStream filePath = QuizPlayerTest.class.getClassLoader().getResourceAsStream("quiz.json");
    QuizIo loader = new QuizPersistence();
    Quiz quiz = loader.load(filePath);
    QuizSession session = QuizSession.getInstance();
    session.setQuiz(quiz);
    Main.setRoot("QuizPlayer");
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(QuizPlayerController.class, controller);
  }

  @Test
  public void testLoadQuiz() {
    Label feedbackLabel = lookup("#feedback").query();
    String correctString = "Correct!";
    String wrongString = "Wrong!";
    assertEquals("", feedbackLabel.getText());

    // Click on wrong answer
    clickOn("#answer1");
    clickOn("#nextButton");
    assertEquals(feedbackLabel.getText(), wrongString);

    // Click on correct one
    clickOn("#answer2");
    clickOn("#nextButton");
    assertEquals(feedbackLabel.getText(), correctString);

    // Wrong
    clickOn("#answer4");
    clickOn("#nextButton");
    assertEquals(feedbackLabel.getText(), wrongString);

    // Wrong
    clickOn("#answer3");
    clickOn("#nextButton");
    assertEquals(feedbackLabel.getText(), wrongString);
  }
}
