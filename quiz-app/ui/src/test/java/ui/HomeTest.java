package ui;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import core.QuizSession;
import java.io.IOException;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

public class HomeTest extends ApplicationTest {

  @Override
  public void start(Stage stage) throws IOException {
    Main.loadHome();
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(HomeController.class, controller);
  }

  @Test
  public void createQuiz() {
    clickOn("#createButton");
    assertInstanceOf(CreateQuizController.class, Main.getController());
  }

  @Test
  public void testLoadQuiz() {
    clickOn("#loadButton");
    moveBy(150, -370).clickOn(MouseButton.PRIMARY);
    press(KeyCode.ENTER);
    assertInstanceOf(QuizPlayerController.class, Main.getController());
    assertNotNull(QuizSession.getInstance().getCurrentQuestion());
  }
}
