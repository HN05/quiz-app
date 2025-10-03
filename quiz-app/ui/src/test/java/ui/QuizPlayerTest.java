package ui;

import java.io.IOException;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

public class QuizPlayerTest extends ApplicationTest {
  private static Main main = null;

  @Override
  public void start(Stage stage) throws IOException {
    Main.loadHome();
    stage.setScene(Main.getScene());
    stage.show();
  }

  @Test
  public void monotest() {
    clickOn("#createButton");
  }
}
