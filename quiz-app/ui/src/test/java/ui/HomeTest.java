package ui;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.IOException;
import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

@DisplayName("HomeTest")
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
}
