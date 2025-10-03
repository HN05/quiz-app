package ui;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import core.QuizIo;
import core.QuizSession;
import core.model.Quiz;
import java.io.IOException;
import java.io.InputStream;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import persistence.QuizPersistence;

public class QuizPlayerTest extends ApplicationTest {

  @Override
  public void start(Stage stage) throws IOException {
    Main.loadHome();
    InputStream filePath = HomeTest.class.getClassLoader().getResourceAsStream("quiz.json");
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
  public void testLoadQuiz() {}
}
