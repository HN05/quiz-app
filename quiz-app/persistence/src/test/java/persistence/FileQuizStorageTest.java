package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.model.DummyQuizData;
import core.model.Quiz;
import java.io.IOException;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.core.exc.JacksonIOException;

/** Tests for the FileQuizStorage class. */
class FileQuizStorageTest {

  @TempDir Path tempDir; // is removed automatically

  private final String tempFile = "temp_test.json";
  private FileQuizStorage storage;

  private <T extends Throwable> void batchAssertThrow(Class<T> exception, Executable... actions) {
    for (Executable action : actions) {
      assertThrows(exception, action);
    }
  }

  @BeforeEach
  void setUp() {
    storage = new FileQuizStorage();
  }

  @Test
  void saveAndLoadTest() throws IOException {
    Quiz dummyQuiz = DummyQuizData.getDummyQuiz();
    // Save
    String filePath = tempDir.resolve(tempFile).toString();
    storage.save(dummyQuiz, filePath);

    // Load
    Quiz loadedQuiz = storage.load(filePath);

    // Assert equality
    assertEquals(dummyQuiz.getName(), loadedQuiz.getName());
    assertEquals(dummyQuiz.getQuestions(), loadedQuiz.getQuestions());
  }

  @Test
  @DisplayName("test illegal arguments")
  void testIllegalArguments() {
    batchAssertThrow(
        IllegalArgumentException.class,
        () -> storage.load(""),
        () -> storage.save(DummyQuizData.getDummyQuiz(), ""));
  }

  @Test
  @DisplayName("test null arguments")
  void testNullArguments() {
    batchAssertThrow(
        NullPointerException.class,
        () -> storage.load(null),
        () -> storage.save(null, "quiz.json"),
        () -> storage.save(DummyQuizData.getDummyQuiz(), null));
  }

  @Test
  void loadNonExistentFileThrows() {
    assertThrows(JacksonIOException.class, () -> storage.load("nonexistent.json"));
  }
}
