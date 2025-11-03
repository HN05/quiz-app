package integration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.util.RemoteQuizAccess;

class RemoteQuizAccessIT {

  static RemoteQuizAccess remote;
  static List<String> originalState;

  @BeforeAll
  static void setup() throws IOException {
    remote = new RemoteQuizAccess();
    originalState = remote.getQuizNamesRemote();
  }

  @Test
  @DisplayName("mytest")
  void testFlow() throws IOException {
    assertEquals(originalState, remote.getQuizNamesRemote());
  }

  @AfterAll
  static void cleanup() throws IOException {
    List<String> currentState = remote.getQuizNamesRemote();
    List<String> toCleanUp = currentState.stream().filter(q -> !originalState.contains(q)).toList();
    for (String quizName : toCleanUp) {
      remote.deleteQuizRemote(quizName);
    }
  }
}
