package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.model.Option;
import core.model.Question;
import core.model.Quiz;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Tests for the QuizLoader class. */
public class QuizPersistenceTest {
  @TempDir Path tempDir; // is removed automatically
  private final String tempFile = "temp_test.json";
  private final String testFile = "test.json";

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
    QuizPersistence loader = new QuizPersistence();
    String filePath = tempDir.resolve(tempFile).toString();
    loader.save(originalQuiz, filePath);

    // Load
    Quiz loadedQuiz = loader.load(filePath);

    // Assert equality
    assertEquals(originalQuiz.getName(), loadedQuiz.getName());
    assertEquals(1, loadedQuiz.getQuestions().size());
    Question loadedQ = loadedQuiz.getQuestions().get(0);
    assertEquals("2 + 2 = ?", loadedQ.getQuestion());
    assertEquals("4", loadedQ.getCorrectOption().getOptionString());
  }

  @Test
  void loadFromQuestionsFileTest() throws IOException {
    // Load from classpath resource
    InputStream is = QuizPersistenceTest.class.getClassLoader().getResourceAsStream(testFile);
    assertNotNull(is, "questions.json must be in src/main/resources or src/test/resources");

    QuizPersistence loader = new QuizPersistence();
    Quiz loadedQuiz = loader.load(is);

    // Asserts based on questions.json structure
    assertEquals("Math Quiz", loadedQuiz.getName());
    assertEquals(5, loadedQuiz.getQuestions().size());
    Question loadedQ = loadedQuiz.getQuestions().get(0);
    assertEquals("2 + 2 = ?", loadedQ.getQuestion());
    assertEquals("4", loadedQ.getCorrectOption().getOptionString());
  }

  @Test
  void loadNonExistentFileThrows() {
    QuizPersistence loader = new QuizPersistence();
    assertThrows(IOException.class, () -> loader.load("nonexistent.json"));
  }
}
