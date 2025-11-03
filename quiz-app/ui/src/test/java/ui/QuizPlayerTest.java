package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.DummyQuizData;
import core.Option;
import core.Question;
import core.Quiz;
import java.io.IOException;
import java.util.Random;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import ui.util.QuizSession;

/** Tests the QuizPlayer.fxml + QuizPlayerController.java + QuizPlayerViewHelper.java. */
@DisplayName("QuizPlayerTest")
class QuizPlayerTest extends ApplicationTest {

  Quiz dummyQuiz;
  Label feedbackLabel;
  final String correctString = "Correct!";
  final String wrongString = "Wrong!";
  final Random rand = new Random();

  @Override
  public void start(Stage stage) throws IOException {
    Main.setup();
    dummyQuiz = DummyQuizData.getDummyQuiz();
    QuizSession session = QuizSession.getInstance();
    session.setQuiz(dummyQuiz);
    Main.setPage(Main.Page.QuizPlayer);
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(QuizPlayerController.class, controller);
  }

  private void click_answer(boolean correct) {
    Question question = QuizSession.getInstance().getCurrentQuestion();
    Option[] options = question.getOptions();
    Option correctOption = question.getCorrectOption();
    int index = 0;
    for (int i = 0; i < options.length; i++) {
      if ((correctOption != options[i]) ^ correct) { // ^ = XOR
        index = i;
        break;
      }
    }
    clickOn("#answer" + (index + 1));
    assertEquals(correct ? correctString : wrongString, feedbackLabel.getText());
    clickOn("#nextButton");
  }

  @Test
  void monotest() {
    feedbackLabel = lookup("#feedback").query();
    assertNotEquals(correctString, feedbackLabel.getText());
    assertNotEquals(wrongString, feedbackLabel.getText());

    double correctPercent = rand.nextDouble();
    int amount = QuizSession.getInstance().getTotalQuestions();
    int amountCorrect = (int) (amount * correctPercent);
    for (int i = 0; i < amount; i++) {
      click_answer(i < amountCorrect);
    }

    Label finalAnswer = lookup("#questionHeader").query();
    int totalScore = amount * 100;
    int correctScore = amountCorrect * 100;
    boolean correct = finalAnswer.getText().contains(correctScore + "/" + totalScore);
    assertTrue(correct);
    clickOn("#nextButton");

    assertInstanceOf(HomeController.class, Main.getController());
  }
}
