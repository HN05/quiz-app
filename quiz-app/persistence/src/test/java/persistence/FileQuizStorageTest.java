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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.core.exc.JacksonIOException;

/** Tests for the FileQuizStorage class. */
class FileQuizStorageTest {
  @TempDir Path tempDir; // is removed automatically
  private final String tempFile = "temp_test.json";

  @Test
  void saveAndLoadTest() throws IOException {
    // Create test data
    Option[] options = new Option[2];
    UUID correctId = new UUID(0, 0);
    options[0] = new Option("Wrong", UUID.randomUUID());
    options[1] = new Option("4", correctId);
    Question q1 = new Question("2 + 2 = ?", correctId, options);
    List<Question> questions = new ArrayList<>();
    questions.add(q1);
    Quiz originalQuiz = new Quiz(questions, "My Quiz");

    // Save
    FileQuizStorage storage = new FileQuizStorage();
    String filePath = tempDir.resolve(tempFile).toString();
    storage.save(originalQuiz, filePath);

    // Load
    Quiz loadedQuiz = storage.load(filePath);

    // Assert equality
    assertEquals(originalQuiz.getName(), loadedQuiz.getName());
    assertEquals(1, loadedQuiz.getQuestions().size());
    Question loadedQ = loadedQuiz.getQuestions().get(0);
    assertEquals("2 + 2 = ?", loadedQ.getQuestionText());
    assertEquals("4", loadedQ.getCorrectOption().getText());
  }

  @Test
  void loadNonExistentFileThrows() {
    FileQuizStorage loader = new FileQuizStorage();
    assertThrows(JacksonIOException.class, () -> loader.load("nonexistent.json"));
  }
}
