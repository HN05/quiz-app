package core.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests for the Option class. */
class OptionTest {

  @Test
  @DisplayName("Tests creation and getters")
  void testQuestionCreationAndGetters() {
    UUID id = UUID.randomUUID();
    String optText = "hellothere";
    Option opt = new Option(optText, id);
    assertEquals(optText, opt.getText());
    assertEquals(id, opt.getId());
    opt = new Option(optText);
    assertEquals(optText, opt.getText());
  }

  @Test
  @DisplayName("Tests invalid args to constructor")
  void testInvalidArgs() {
    UUID dummyId = UUID.randomUUID();
    // Test name
    assertThrows(NullPointerException.class, () -> new Option(null));
    assertThrows(NullPointerException.class, () -> new Option(null, dummyId));
    assertThrows(IllegalArgumentException.class, () -> new Option(""));
    assertThrows(IllegalArgumentException.class, () -> new Option("", dummyId));
    // Test id
    assertThrows(NullPointerException.class, () -> new Option("hellothere", null));
  }
}
