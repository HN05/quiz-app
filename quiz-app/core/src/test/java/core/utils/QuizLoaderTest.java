package core.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import com.fasterxml.jackson.databind.ObjectMapper;
import core.*;

public class QuizLoaderTest {
    private final String TEST_FILE = "test_quiz.json";
    private final String QUESTIONS_FILE = "questions.json";  // No leading / needed for getResourceAsStream
    private final ObjectMapper mapper = new ObjectMapper();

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
        QuizLoader loader = new QuizLoader();
        loader.save(originalQuiz, TEST_FILE);

        // Load
        Quiz loadedQuiz = loader.load(TEST_FILE);

        // Assert equality
        Assertions.assertEquals(originalQuiz.getName(), loadedQuiz.getName());
        Assertions.assertEquals(1, loadedQuiz.getQuestions().size());
        Question loadedQ = loadedQuiz.getQuestions().get(0);
        Assertions.assertEquals("2 + 2 = ?", loadedQ.getQuestion());
        Assertions.assertEquals("4", loadedQ.getCorrectOption().getOptionString());

        // Cleanup
        new File(TEST_FILE).delete();
    }

    @Test
    void loadFromQuestionsFileTest() throws IOException {
        // Load from classpath resource (works for both main and test resources)
        InputStream is = QuizLoaderTest.class.getClassLoader().getResourceAsStream(QUESTIONS_FILE);
        Assertions.assertNotNull(is, "questions.json must be in src/main/resources or src/test/resources");

        QuizLoader loader = new QuizLoader();
        Quiz loadedQuiz = loader.load(is);

        // Asserts based on questions.json structure
        Assertions.assertEquals("Math Quiz", loadedQuiz.getName());
        Assertions.assertEquals(1, loadedQuiz.getQuestions().size());
        Question loadedQ = loadedQuiz.getQuestions().get(0);
        Assertions.assertEquals("2 + 2 = ?", loadedQ.getQuestion());
        Assertions.assertEquals("4", loadedQ.getCorrectOption().getOptionString());
    }

    @Test
    void loadNonExistentFileThrows() {
        QuizLoader loader = new QuizLoader();
        Assertions.assertThrows(IOException.class, () -> loader.load("nonexistent.json"));
    }
}