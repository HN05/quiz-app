package core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.model.Question;
import core.model.Quiz;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class QuizFactoryTest {

  private QuizFactory factory;

  @BeforeEach
  void setUp() {
    factory = new QuizFactory();
  }

  @Test
  void testGetCurrentQuestion() {
    factory.addQuestion("What letter is first in alphabet?", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("What letter is second in alphabet?", new String[] {"A", "B", "C", "D"}, 1);

    factory.setEditingIndex(1);
    Question current = factory.getCurrentQuestion().orElseThrow();
    assertEquals("What letter is second in alphabet?", current.getQuestion());
  }

  @Test
  void testAddQuestion() {
    factory.addQuestion("What letter is first in alphabet?", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("What letter is second in alphabet?", new String[] {"A", "B", "C", "D"}, 1);
    factory.addQuestion("What letter is third in alphabet?", new String[] {"A", "B", "C", "D"}, 2);

    Quiz quiz = factory.createQuiz("Alphabet").orElseThrow();
    List<Question> questions = quiz.getQuestions();
    assertEquals(3, questions.size());

    Question current = questions.get(1);
    assertEquals("What letter is second in alphabet?", current.getQuestion());
    assertEquals("B", current.getCorrectOption().getOptionString());
  }

  @Test
  void testSetEditingThrowsException() {
    assertThrows(
        IllegalArgumentException.class,
        () -> {
          factory.setEditingIndex(-100);
        });
    factory.addQuestion("What letter is first in alphabet?", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("What letter is second in alphabet?", new String[] {"A", "B", "C", "D"}, 1);
    factory.addQuestion("What letter is third in alphabet?", new String[] {"A", "B", "C", "D"}, 2);
    assertThrows(
        IllegalArgumentException.class,
        () -> {
          factory.setEditingIndex(100);
        });
  }

  @Test
  void testIterator() {
    factory.addQuestion("What letter is first in alphabet?", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("What letter is second in alphabet?", new String[] {"A", "B", "C", "D"}, 1);
    factory.addQuestion("What letter is third in alphabet?", new String[] {"A", "B", "C", "D"}, 2);
    var a = factory.createQuiz("test");
    var I = a.get().iterator();
    assertNotNull(I.next());
    assertNotNull(I.next());
    assertNotNull(I.next());
    assertFalse(I.hasNext());
  }

  /* @Test
  void testCreateQuiz() {
    factory.addQuestion("What letter is first in alphabet?", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("What letter is second in alphabet?", new String[] {"A", "B", "C", "D"}, 1);
    factory.addQuestion("What letter is third in alphabet?", new String[] {"A", "B", "C", "D"}, 2);
    Quiz quiz = factory.createQuiz("testQuiz").orElseThrow();

    List<Question> questions = quiz.getQuestions();

  } */
}
