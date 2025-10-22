package core.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for the Question class. */
class QuestionTest {

  // <Grok 4>
  @Test
  @DisplayName("Tests Question constructor and getters")
  void testQuestionCreationAndGetters() {
    for (int length = 2; length <= 4; length++) {
      Option[] options = DummyQuizData.getDummyOptionArray(length);
      Question question = new Question("Dummy question", options[length - 1].getId(), options);
      assertEquals("Dummy question", question.getQuestionText());
      assertArrayEquals(options, question.getOptions());
      assertEquals(options[length - 1], question.getCorrectOption());
      assertTrue(question.containsOptionId(options[0].getId()));
      assertFalse(question.containsOptionId(UUID.randomUUID()));
    }
  }

  @Test
  @DisplayName("Tests invalid args to constructor")
  void testInvalidInit() {
    Option[] options = DummyQuizData.getDummyOptionArray(4);

    // Test name
    assertThrows(NullPointerException.class, () -> new Question(null, options[3].getId(), options));
    assertThrows(
        IllegalArgumentException.class, () -> new Question("", options[3].getId(), options));

    // Test id
    UUID dummyId = UUID.randomUUID();
    assertThrows(NullPointerException.class, () -> new Question("Test?", null, options));
    assertThrows(IllegalArgumentException.class, () -> new Question("Test?", dummyId, options));

    // Test options
    assertThrows(NullPointerException.class, () -> new Question("Test?", options[3].getId(), null));

    Option[] shortOption = DummyQuizData.getDummyOptionArray(1);
    assertThrows(
        IllegalArgumentException.class,
        () -> new Question("Test?", shortOption[0].getId(), shortOption));

    Option[] longOption = DummyQuizData.getDummyOptionArray(5);
    assertThrows(
        IllegalArgumentException.class,
        () -> new Question("Test?", longOption[0].getId(), longOption));

    Option[] equalName = {new Option("equal?"), new Option("equal?")};
    assertThrows(
        IllegalArgumentException.class,
        () -> new Question("Test?", longOption[0].getId(), equalName));

    Option[] equalId = {new Option("1", dummyId), new Option("2?", dummyId)};
    assertThrows(
        IllegalArgumentException.class,
        () -> new Question("Test?", longOption[0].getId(), equalId));

    Option[] nullOpt = {new Option("opt1"), new Option("opt2"), null};
    assertThrows(
        NullPointerException.class, () -> new Question("Test?", nullOpt[0].getId(), nullOpt));
  }
  // </Grok 4>
}
