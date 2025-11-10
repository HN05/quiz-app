package ui;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import client.logic.QuizFactory;
import client.logic.RemoteQuizAccess;
import core.DummyQuizData;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import ui.pages.picker.QuizPickerLauncher;

/** Tests the QuizPicker.fxml + QuizPickerController.java + QuizPickerUtil.java. */
@DisplayName("QuizPickerTest")
class QuizPickerTest extends ApplicationTest {

  RemoteQuizAccess remote;
  Window window;

  @Override
  public void start(Stage stage) throws IOException {
    Main.setup();
    stage.setScene(Main.getScene());
    stage.show();
    window = stage;
  }

  @Test
  @DisplayName("monotest")
  void monotest() throws Exception {
    // try to overwrite quiz existing quiz
    mockRemote();

    QuizFactory factory = new QuizFactory();
    factory.addQuestion("hello", new String[] {"hel", "lo"}, 0);
    // runs non blocking
    Platform.runLater(
        () -> {
          assertFalse(QuizPickerLauncher.createQuiz(window, factory));
        });
    // waits for javafx to update
    WaitForAsyncUtils.waitForFxEvents();

    clickOn("#quizNameField");
    write("Quiz1");
    clickOn("#selectButton");
    clickOn("Cancel"); // Dissaprove the "Overwrite Quiz" alert

    Platform.runLater(
        () -> {
          assertTrue(QuizPickerLauncher.createQuiz(window, factory));
        });
    // waits for javafx to update
    WaitForAsyncUtils.waitForFxEvents();
    clickOn("#quizNameField");
    write("Quiz1");
    clickOn("#selectButton");
    clickOn("OK"); // Approve the "Overwrite Quiz" alert
    clickOn("OK"); // Success screen afterwards

    mockRemote();
    clickOn("#deleteButton");
    clickOn("Quiz1");
    clickOn("#selectButton");
    clickOn("OK"); // Success alert
    verify(remote).deleteRemoteQuiz("Quiz1");

    // try to get quiz
    clickOn("#loadButton");
    clickOn("Quiz2");
    clickOn("#selectButton");
    verify(remote).getRemoteQuiz("Quiz2");
  }

  @Test
  @DisplayName("Test passing null args")
  void testNullArgs() {
    batchAssertThrow(
        NullPointerException.class,
        () -> QuizPickerLauncher.createQuiz(window, null),
        () -> QuizPickerLauncher.createQuiz(null, new QuizFactory()),
        () -> QuizPickerLauncher.deleteQuiz(null),
        () -> QuizPickerLauncher.getQuiz(null));
  }

  private void mockRemote() throws Exception {
    // Create mock
    remote = mock(RemoteQuizAccess.class);
    when(remote.saveRemoteQuiz(any())).thenReturn(Optional.empty());
    when(remote.getQuizNamesRemote()).thenReturn(List.of("Quiz1", "Quiz2", "Quiz3"));
    when(remote.getRemoteQuiz(null)).thenReturn(DummyQuizData.getDummyQuiz());
    when(remote.deleteRemoteQuiz(null)).thenReturn(Optional.empty());
    // Inspired by this:
    // https://stackoverflow.com/questions/1196192/how-to-read-the-value-of-a-private-field-from-a-different-class-in-java
    Field field = QuizPickerLauncher.class.getDeclaredField("remote");
    field.setAccessible(true);
    field.set(null, remote);
  }

  private <T extends Throwable> void batchAssertThrow(Class<T> exception, Executable... actions) {
    for (Executable action : actions) {
      assertThrows(exception, action);
    }
  }
}
