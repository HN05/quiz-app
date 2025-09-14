package core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

import core.model.Option;
import core.model.Question;
import core.model.Quiz;

/**
 * Tests for the Quiz class.
 */
public class QuizTest {

  @Test
  void testQuizCreationAndName() {
    Question q1 = new Question("Q1?", UUID.randomUUID(), new Option[]{new Option("A")});
    List<Question> questions = List.of(q1);
    Quiz quiz = new Quiz(questions, "Math Quiz");
    assertEquals("Math Quiz", quiz.getName());
    assertEquals(1, quiz.getQuestions().size());
  }

  @Test
  void testQuizIteration() {
    Question q1 = new Question("Q1?", UUID.randomUUID(), new Option[]{new Option("A")});
    Question q2 = new Question("Q2?", UUID.randomUUID(), new Option[]{new Option("B")});
    List<Question> questions = List.of(q1, q2);
    Quiz quiz = new Quiz(questions, "Test Quiz");
    Iterator<Question> it = quiz.iterator();
    assertTrue(it.hasNext());
    assertEquals(q1, it.next());
    assertTrue(it.hasNext());
    assertEquals(q2, it.next());
    assertFalse(it.hasNext());
  }

  @Test
  void testImmutableQuestionsList() {
    Question q = new Question("Q?", UUID.randomUUID(), new Option[]{new Option("A")});
    List<Question> original = new ArrayList<>(List.of(q));
    Quiz quiz = new Quiz(original, "Quiz");
    original.add(new Question("Extra", UUID.randomUUID(),
        new Option[]{new Option("B")}));
    assertEquals(1, quiz.getQuestions().size());
  }
}