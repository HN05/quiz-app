package ui;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.*;

import java.io.IOException;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

public class QuizPickerTest extends ApplicationTest {

  @Override
  public void start(Stage stage) throws IOException {
    Main.setup();
    stage.setScene(Main.getScene());
    stage.show();
    assertInstanceOf(HomeController.class, Main.getController());
  }

  @Test
  void monotest() {
    // clickOn("#loadButton");
    // ListView<String> list = lookup("#quizList").queryListView();
    // interact(() -> list.getSelectionModel().selectFirst());
    // clickOn("#selectButton");
  }
}
