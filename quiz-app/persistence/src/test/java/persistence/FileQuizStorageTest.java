package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.model.Option;
import core.model.Question;
import core.model.Quiz;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.io.TempDir;

/** Tests for the FileQuizStorage class. */
class FileQuizStorageTest {

  @TempDir Path tempDir; // is removed automatically

  private final String tempFile = "temp_test.json";
  private FileQuizStorage storage;
  private Quiz dummyQuiz;

  private <T extends Throwable> void batchAssertThrow(Class<T> exception, Executable... actions) {
    for (Executable action : actions) {
      assertThrows(exception, action);
    }
  }

  @BeforeEach
  void setUp() {
    storage = new FileQuizStorage();
    // Create test data
    Option[] options = new Option[2];
    UUID correctId = new UUID(0, 0);
    options[0] = new Option("Wrong", UUID.randomUUID());
    options[1] = new Option("4", correctId);
    Question q1 = new Question("2 + 2 = ?", correctId, options);
    List<Question> questions = new ArrayList<>();
    questions.add(q1);
    dummyQuiz = new Quiz(questions, "My Quiz");
  }

  @Test
  void saveAndLoadTest() throws IOException {
    // Save
    String filePath = tempDir.resolve(tempFile).toString();
    storage.save(dummyQuiz, filePath);

    // Load
    Quiz loadedQuiz = storage.load(filePath);

    // Assert equality
    assertEquals(dummyQuiz.getName(), loadedQuiz.getName());
    assertEquals(1, loadedQuiz.getQuestions().size());
    Question loadedQ = loadedQuiz.getQuestions().get(0);
    assertEquals("2 + 2 = ?", loadedQ.getQuestionText());
    assertEquals("4", loadedQ.getCorrectOption().getText());
  }

  @Test
  @DisplayName("test illegal arguments")
  void testIllegalArguments() {
    batchAssertThrow(
        IllegalArgumentException.class, () -> storage.load(""), () -> storage.save(dummyQuiz, ""));
  }

  @Test
  @DisplayName("test null arguments")
  void testNullArguments() {
    batchAssertThrow(
        NullPointerException.class,
        () -> storage.load(null),
        () -> storage.save(null, "quiz.json"),
        () -> storage.save(dummyQuiz, null));
  }

  @Test
  void loadNonExistentFileThrows() {
    assertThrows(IOException.class, () -> storage.load("nonexistent.json"));
  }
}
