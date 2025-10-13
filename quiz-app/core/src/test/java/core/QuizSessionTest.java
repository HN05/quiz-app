package core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.model.Option;
import core.model.Question;
import core.model.Quiz;
import java.lang.reflect.Field;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Test for the QuizSession class. */
public class QuizSessionTest {
  private QuizSession session;

  @BeforeEach
  void setUp() throws URISyntaxException {
    session = QuizSession.getInstance();

    // Nullstiller private felter
    setPrivate(session, "score", 0);
    setPrivate(session, "isFinished", false);
    setPrivate(session, "isCorrect", false);
    setPrivate(session, "currentQuestion", null);
  }

  private static void setPrivate(Object target, String fileName, Object value) {
    try {
      Field f = target.getClass().getDeclaredField(fileName);
      f.setAccessible(true);
      f.set(target, value);
    } catch (ReflectiveOperationException e) {
      throw new RuntimeException(e);
    }
  }

  private static Question makeQuestion(String text, UUID correctId) {
    Option o1 = new Option("Riktig", correctId); // matcher correctId
    Option o2 = new Option("Feil 1", UUID.randomUUID());
    Option o3 = new Option("Feil 2", UUID.randomUUID());
    Option o4 = new Option("Feil 3", UUID.randomUUID());
    Option[] options = new Option[] {o1, o2, o3, o4};
    return new Question(text, correctId, options);
  }

  /** Checks if increasing score for Quiz Session works. */
  @Test
  void increaseScoreByCorrectAnswer() {
    UUID correctId = UUID.randomUUID();
    Question q = makeQuestion("Hva er 1 + 1?", correctId);
    setPrivate(session, "currentQuestion", q);
    setPrivate(session, "score", 0);

    // If correct answer
    session.sumbitAnswer(correctId);
    assertEquals(1, session.getScore());
    assertTrue(session.isCorrect(), "isCorrect should be true if the answer is correct");

    // If wrong anser
    session.sumbitAnswer(UUID.randomUUID());
    assertEquals(1, session.getScore());
    assertFalse(session.isCorrect(), "isCorrect should be false if the answer is wrong");
  }

  /** Checks if has next question works. */
  @Test
  void hasNextQuestion() {

    // Creating a hardcoded quiz
    Option o1 = new Option("3", UUID.randomUUID());
    Option[] options = new Option[] {o1};
    Question q1 = new Question("Hva er 2 + 3?", UUID.randomUUID(), options);
    Question q2 = new Question("Hva er 3 + 4?", UUID.randomUUID(), options);
    Question q3 = new Question("Hva er 4 + 5?", UUID.randomUUID(), options);
    ArrayList<Question> question = new ArrayList<Question>(List.of(q1, q2, q3));
    Quiz testQuiz = new Quiz(question, "testquiz");

    // Set quiz state in quizSession
    session.setQuiz(testQuiz);

    // Check if iterator starts at expected first question
    Question firstQ = session.getCurrentQuestion();
    assertEquals(q1, firstQ);
    assertFalse(session.isFinished());

    // Check if iterator correcty iterates to expected next question
    Question secondQ = session.nextQuestion();
    assertEquals(q2, secondQ);
    assertFalse(session.isFinished());

    // Check if iterator behaves as expected when no more question left in quiz
    session.nextQuestion(); // Move to last question
    Question fourthQ = session.nextQuestion();
    assertNull(fourthQ);
    assertTrue(session.isFinished());
  }

  @Test
  @DisplayName("TestCalculateScoreIncrement")
  void TestCalculateScoreIncrement() {

    var result = session.CalculateScoreIncrement(0L, 1000L);
    assertEquals(result, 100);

    result = session.CalculateScoreIncrement(0L, 10000L);
    assertEquals(result, 100);

    result = session.CalculateScoreIncrement(0L, 20000L);
    assertEquals(result, 90);

    result = session.CalculateScoreIncrement(5000L, 60000L);
    assertEquals(result, 55);
  }
}
