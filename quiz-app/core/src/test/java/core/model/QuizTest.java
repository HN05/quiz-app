package core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

/** Tests for the Quiz class. */
public class QuizTest {
  private UUID testCorrectId = UUID.randomUUID();
  private Question testQuestion =
      new Question(
          "Q1?", testCorrectId, new Option[] {new Option("A", testCorrectId), new Option("B")});
  private Question testQuestion2 =
      new Question(
          "Q2?", testCorrectId, new Option[] {new Option("B", testCorrectId), new Option("A")});

  // <Grok 4>
  @Test
  void testQuizCreationAndName() {
    List<Question> questions = List.of(testQuestion);
    Quiz quiz = new Quiz(questions, "Math Quiz");
    assertEquals("Math Quiz", quiz.getName());
    assertEquals(1, quiz.getQuestions().size());
  }

  @Test
  void testQuizIteration() {
    List<Question> questions = List.of(testQuestion, testQuestion2);
    Quiz quiz = new Quiz(questions, "Test Quiz");
    Iterator<Question> it = quiz.iterator();
    assertTrue(it.hasNext());
    assertEquals(testQuestion, it.next());
    assertTrue(it.hasNext());
    assertEquals(testQuestion2, it.next());
    assertFalse(it.hasNext());
  }

  @Test
  void testImmutableQuestionsList() {
    List<Question> original = new ArrayList<>(List.of(testQuestion));
    Quiz quiz = new Quiz(original, "Quiz");
    original.add(testQuestion2);
    assertEquals(1, quiz.getQuestions().size());
  }
  // </Grok 4>
}
