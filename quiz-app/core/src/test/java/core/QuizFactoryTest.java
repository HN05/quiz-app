package core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import core.model.Question;
import core.model.Quiz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests the QuizFactory class, every @DisplayNames is written by Chatgpt-5. */
public class QuizFactoryTest {

  private QuizFactory factory;

  @BeforeEach
  void setUp() {
    factory = new QuizFactory();
  }

  @Test
  @DisplayName("returns question at current editing index")
  void testGetCurrentQuestion() {
    factory.addQuestion("What letter is first in alphabet?", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("What letter is second in alphabet?", new String[] {"A", "B", "C", "D"}, 1);

    factory.setEditingIndex(1);
    Question current = factory.getCurrentQuestion().orElseThrow();
    assertEquals("What letter is second in alphabet?", current.getQuestionText());
  }

  @Test
  @DisplayName("adds questions to the created quiz")
  void testAddQuestion() {
    factory.addQuestion("What letter is first in alphabet?", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("What letter is second in alphabet?", new String[] {"A", "B", "C", "D"}, 1);
    factory.addQuestion("What letter is third in alphabet?", new String[] {"A", "B", "C", "D"}, 2);

    Quiz quiz = factory.createQuiz("Alphabet").orElseThrow();
    List<Question> questions = quiz.getQuestions();
    assertEquals(3, questions.size());

    Question current = questions.get(1);
    assertEquals("What letter is second in alphabet?", current.getQuestionText());
    assertEquals("B", current.getCorrectOption().getText());
  }

  @Test
  @DisplayName("rejects editing indexes outside the valid range")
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
  @DisplayName("iterates through all questions then stops")
  void testIterator() {
    factory.addQuestion("What letter is first in alphabet?", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("What letter is second in alphabet?", new String[] {"A", "B", "C", "D"}, 1);
    factory.addQuestion("What letter is third in alphabet?", new String[] {"A", "B", "C", "D"}, 2);
    Optional<Quiz> quiz = factory.createQuiz("test");
    Iterator<Question> iterator = quiz.get().iterator();
    assertNotNull(iterator.next());
    assertNotNull(iterator.next());
    assertNotNull(iterator.next());
    assertFalse(iterator.hasNext());
  }

  @Test
  @DisplayName("applies action to every stored question")
  void testForEachQuestion() {
    factory.addQuestion("First", new String[] {"A", "B", "C", "D"}, 0);
    factory.addQuestion("Second", new String[] {"E", "F", "G", "H"}, 1);

    var visited = new ArrayList<Question>();
    factory.forEachQuestion(visited::add);

    assertEquals(2, visited.size());
    assertEquals("First", visited.get(0).getQuestionText());
    assertEquals("Second", visited.get(1).getQuestionText());
  }
}
