package core.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;
import org.junit.jupiter.api.Test;

import core.model.Option;
import core.model.Question;

/**
 * Tests for the Question class.
 */
public class QuestionTest {

  @Test
  void testQuestionCreationAndGetters() {
    UUID correctId = UUID.randomUUID();
    Option[] options = {
        new Option("Wrong", UUID.randomUUID()),
        new Option("Right", correctId)
    };
    Question q = new Question("What is 2+2?", correctId, options);
    assertEquals("What is 2+2?", q.getQuestion());
    assertEquals(2, q.getOptions().length);
    assertArrayEquals(options, q.getOptions());
  }

  @Test
  void testGetCorrectOption() {
    UUID correctId = new UUID(0, 0);
    Option correct = new Option("4", correctId);
    Option wrong = new Option("5", UUID.randomUUID());
    Option[] options = {wrong, correct};
    Question q = new Question("2 + 2 = ?", correctId, options);
    assertEquals(correct, q.getCorrectOption());
  }

  @Test
  void testGetCorrectOptionThrowsIfNotFound() {
    UUID fakeId = UUID.randomUUID();
    Option[] options = {new Option("A", UUID.randomUUID())};
    Question q = new Question("Test?", fakeId, options);
    assertThrows(IllegalStateException.class, () -> q.getCorrectOption());
  }

  @Test
  void basicTest() {
    assertTrue(true);
  }
}