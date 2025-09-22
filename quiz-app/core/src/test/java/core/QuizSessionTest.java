package core;

import java.lang.reflect.Field;
import java.net.URISyntaxException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import core.model.Option;
import core.model.Question;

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

    
    /* // loader inn en quiz med 5 spørsmål
    session.loadQuiz("quiz.json"); */

    String path = java.nio.file.Paths.get(java.util.Objects.requireNonNull(QuizSessionTest.class.getClassLoader().getResource("quiz.json")).toURI()).toString();
    session.loadQuiz(path);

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

  private static void getPrivate(Object target, String fileName) {
    try {
      Field f = target.getClass().getDeclaredField(fileName);
      f.setAccessible(true);
      f.get(target);
    } catch (ReflectiveOperationException e) {
      throw new RuntimeException(e);
    }
  }

  private static Question makeQuestion(String text, UUID correctId) {
    Option o1 = new Option("Riktig", correctId); // matcher correctId
    Option o2 = new Option("Feil 1", UUID.randomUUID());
    Option o3 = new Option("Feil 2", UUID.randomUUID());
    Option o4 = new Option("Feil 3", UUID.randomUUID());
    Option[] options = new Option[] { o1, o2, o3, o4 };
    return new Question(text, correctId, options);
  }

  @Test
  void IncreaseScoreByCorrectAnswer() {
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

  @Test
  void hasNextQuestion() {
    for (int i = 0; i < 5; i++) {
      Question qNext = null;

      try {
        qNext = session.nextQuestion();
      } catch (Exception e) {
        e.printStackTrace();
        fail("nextQuestion kastet en exception");
      }

      if (i == 4) {
        assertNull(qNext);
        assertTrue(session.isFinished());
      } else {
        assertNotNull(qNext);
        assertFalse(session.isFinished());
        assertSame(qNext, session.getCurrentQuestion());

      }

    }

  }

}
