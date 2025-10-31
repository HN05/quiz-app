package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.DummyQuizData;
import core.Quiz;
import java.io.IOException;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.io.TempDir;

/** Tests for the QuizStorage class. */
class QuizStorageTest {

  @TempDir Path tempDir; // is removed automatically

  private QuizStorage storage;

  private <T extends Throwable> void batchAssertThrow(Class<T> exception, Executable... actions) {
    for (Executable action : actions) {
      assertThrows(exception, action);
    }
  }

  @BeforeEach
  void setUp() {
    storage = new QuizStorage(tempDir.toFile());
  }

  @Test
  void saveAndLoadTest() throws IOException {
    Quiz dummyQuiz = DummyQuizData.getDummyQuiz();
    storage.save(dummyQuiz);

    // Load
    Quiz loadedQuiz = storage.getQuiz(dummyQuiz.getName()).get();

    // Assert equality
    assertEquals(dummyQuiz.getName(), loadedQuiz.getName());
    assertEquals(dummyQuiz.getQuestions(), loadedQuiz.getQuestions());
  }

  @Test
  @DisplayName("test illegal arguments")
  void testIllegalArguments() {
    // batchAssertThrow(
    //     IllegalArgumentException.class,
    //     () -> storage.load(""),
    //     () -> storage.save(DummyQuizData.getDummyQuiz(), ""));
  }

  @Test
  @DisplayName("test null arguments")
  void testNullArguments() {
    batchAssertThrow(
        NullPointerException.class,
        () -> new QuizStorage(null),
        () -> storage.getQuiz(null),
        () -> storage.save(null));
  }

  @Test
  void loadNonExistentFileThrows() {
    // assertThrows(JacksonIOException.class, () -> storage.load("nonexistent.json"));
  }
}
