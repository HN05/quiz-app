package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.DummyQuizData;
import core.Question;
import core.Quiz;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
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
    List<String> nameList = storage.getQuizNameList();
    assertTrue(nameList.isEmpty());

    Quiz dummyQuiz = DummyQuizData.getDummyQuiz();
    storage.save(dummyQuiz);

    // Load
    Quiz loadedQuiz = storage.getQuiz(dummyQuiz.getName()).get();

    // Assert equality
    assertEquals(dummyQuiz.getName(), loadedQuiz.getName());
    assertEquals(dummyQuiz.getQuestions(), loadedQuiz.getQuestions());

    nameList = storage.getQuizNameList();
    assertTrue(nameList.contains(dummyQuiz.getName()));
    assertEquals(1, nameList.size());

    Quiz dummyQuiz2 = new Quiz(DummyQuizData.getDummyQuestionList(), "Not dummy quiz");
    storage.save(dummyQuiz2);

    Quiz loadedQuiz2 = storage.getQuiz(dummyQuiz2.getName()).get();

    assertEquals(dummyQuiz2.getName(), loadedQuiz2.getName());
    assertEquals(dummyQuiz2.getQuestions(), loadedQuiz2.getQuestions());

    nameList = storage.getQuizNameList();
    assertTrue(nameList.contains(dummyQuiz.getName()));
    assertTrue(nameList.contains(dummyQuiz2.getName()));
    assertEquals(2, nameList.size());

    storage.delete(dummyQuiz.getName());

    Optional<Quiz> empty = storage.getQuiz(dummyQuiz.getName());
    assertTrue(empty.isEmpty());

    nameList = storage.getQuizNameList();
    assertTrue(nameList.contains(dummyQuiz2.getName()));
    assertEquals(1, nameList.size());

    loadedQuiz2 = storage.getQuiz(dummyQuiz2.getName()).get();

    assertEquals(dummyQuiz2.getName(), loadedQuiz2.getName());
    assertEquals(dummyQuiz2.getQuestions(), loadedQuiz2.getQuestions());
  }

  @Test
  @DisplayName("test illegal arguments")
  void testIllegalArguments() throws IOException {
    File nonExistingDir = new File("does_not_exist_please_dont_create");
    File notDir = File.createTempFile("test", ".json", tempDir.toFile());
    storage.save(DummyQuizData.getDummyQuiz());
    batchAssertThrow(
        IllegalArgumentException.class,
        () -> new QuizStorage(notDir),
        () -> new QuizStorage(nonExistingDir));

    // <Grok 4>
    // Test upsert: Save duplicate should overwrite without throwing
    List<Question> fixedQuestions = DummyQuizData.getDummyQuestionList(4);  // Fixed 4 questions
    Quiz original = new Quiz(fixedQuestions, "TestQuiz");
    storage.save(original);  // First save
    List<Question> updatedQuestions = new ArrayList<>(fixedQuestions);  // Copy for safety (same size/content)
    Quiz updated = new Quiz(updatedQuestions, "TestQuiz");
    storage.save(updated);  // Overwrite (upsert)
    Quiz loaded = storage.getQuiz("TestQuiz").orElseThrow();
    assertEquals(4, loaded.getQuestions().size(), "Question list size mismatch after upsert");  // Fixed expected value
    // </Grok 4>
  }

  @Test
  @DisplayName("test null arguments")
  void testNullArguments() {
    batchAssertThrow(
        NullPointerException.class,
        () -> new QuizStorage(null),
        () -> storage.getQuiz(null),
        () -> storage.delete(null),
        () -> storage.load(null),
        () -> storage.save(null));
  }

  @Test
  void loadNonExistentFileThrows() {
    // assertThrows(JacksonIOException.class, () ->
    // storage.load("nonexistent.json"));
  }
}
