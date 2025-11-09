package ui;

import core.Option;
import core.Question;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.List;
import java.util.UUID;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

// <Grok 4>
/**
 * Utility class for managing the UI logic related to question options and correct answer selection
 * in the quiz creation view. It handles interactions with text fields for options, radio buttons
 * for selecting the correct answer, and provides methods for loading, clearing, and validating
 * question data.
 *
 * <p>This class encapsulates JavaFX-specific behaviors, such as toggle groups for radio buttons and
 * alert dialogs, to keep the main controller focused on higher-level orchestration. It is designed
 * to be instantiated once per quiz creation session and shared with the controller.
 *
 * @author Your Name (or Team)
 * @version 1.0
 * @see CreateQuizController
 * @see core.Question
 * @see javafx.scene.control.ToggleGroup
 */
// <\Grok 4>
public class CreateQuizViewHelper {
  private List<TextField> options;
  private List<RadioButton> correctOptionButtons;
  private ToggleGroup toggleGroup;
  private Button removeButton;
  private Button addQuestionButton;
  private static final int OPTION_COUNT = 4;

  // <Grok 4>
  /**
   * Constructs a new view logic instance, initializing the toggle group for radio buttons and
   * pre-selecting the first radio button as the default correct option.
   *
   * <p>Note: This constructor intentionally exposes and shares JavaFX controls for mutation, as
   * required by the UI design. FindBugs suppression is applied for this pattern, because fxml data
   * from the Controller cannot be shared with this class
   *
   * @param options the list of text fields for option inputs (expected size: 4)
   * @param correctOptionButtons the list of radio buttons for correct answer selection (expected
   *     size: 4)
   * @param removeButton the button to show/hide for question removal
   * @param addQuestionButton the button to update text for add/update modes
   * @throws IllegalArgumentException is thrown when options or correctOptionButtons is not 4
   */
  // <\Grok 4>
  @SuppressFBWarnings(
      value = "EI_EXPOSE_REP2",
      justification = "JavaFX controls are intentionally shared, renderer mutates them by design")
  public CreateQuizViewHelper(
      List<TextField> options,
      List<RadioButton> correctOptionButtons,
      Button removeButton,
      Button addQuestionButton) {

    if (options.size() != OPTION_COUNT) {
      throw new IllegalArgumentException("options must be of length " + OPTION_COUNT);
    }
    if (correctOptionButtons.size() != OPTION_COUNT) {
      throw new IllegalArgumentException("correctOptionButtons must be of length " + OPTION_COUNT);
    }

    this.options = options;
    this.correctOptionButtons = correctOptionButtons;
    this.removeButton = removeButton;
    this.addQuestionButton = addQuestionButton;
    toggleGroup = new ToggleGroup();

    for (var radioButton : correctOptionButtons) {
      radioButton.setToggleGroup(toggleGroup);
    }
    correctOptionButtons.get(0).setSelected(true);
  }

  // <Grok 4>
  /**
   * Clears all option text fields and resets the correct answer selection to the first radio
   * button.
   */
  // <\Grok 4>
  public void clearFields() {
    for (var option : options) {
      option.clear();
    }
    toggleGroup.selectToggle(correctOptionButtons.get(0));
  }

  // <Grok 4>
  /**
   * Retrieves the index of the currently selected correct option radio button.
   *
   * @return the zero-based index of the selected radio button
   * @throws IllegalStateException if no radio button is selected or the selection is invalid
   */
  // <\Grok 4>
  public int getCorrectIndex() {
    RadioButton selectedRadioButton = (RadioButton) toggleGroup.getSelectedToggle();
    if (selectedRadioButton == null) {
      throw new IllegalStateException("One radio button should always be selected");
    }
    for (int i = 0; i < correctOptionButtons.size(); i++) {
      if (selectedRadioButton == correctOptionButtons.get(i)) {
        return i;
      }
    }
    throw new IllegalStateException("Could not find correct id");
  }

  // <Grok 4>
  /**
   * Retrieves the trimmed text from all option fields as a string array.
   *
   * @return an array of option texts (size matches the number of fields)
   */
  // <\Grok 4>
  public String[] getOptionTexts() {
    return options.stream().map(o -> o.getText().trim()).toArray(String[]::new);
  }

  // <Grok 4>
  /**
   * Loads the given question's options into the text fields and selects the correct radio button.
   * Assumes the question has exactly as many options as configured fields.
   *
   * @param question the question to load (must not be null)
   * @throws IllegalArgumentException if opts length is not 4
   */
  // <\Grok 4>
  public void loadQuestion(Question question) {
    Option[] options = question.getOptions();
    if (options.length != OPTION_COUNT) {
      throw new IllegalArgumentException("options.length is not OPTION_COUNT: " + OPTION_COUNT);
    }
    UUID correctId = question.getCorrectOptionId();
    for (int i = 0; i < options.length; i++) {
      Option option = options[i];
      TextField field = this.options.get(i);
      field.setText(option.getText());

      if (option.getId().equals(correctId)) {
        toggleGroup.selectToggle(correctOptionButtons.get(i));
      }
    }
  }

  // <Grok 4>
  /**
   * Resets the UI to "add new question" mode by updating the add button text and hiding the remove
   * button.
   */
  public void clearEditingMode() {
    addQuestionButton.setText("Add Question");
    removeButton.setVisible(false);
  }

  /**
   * Displays a modal alert dialog with the specified type, title, and content. The dialog waits for
   * user acknowledgment before proceeding.
   *
   * @param type the alert type (e.g., INFORMATION, ERROR)
   * @param title the dialog title
   * @param content the main content text (no header is shown)
   */
  public void showAlert(Alert.AlertType type, String title, String content) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(content);
    alert.show();
  }
  // <\Grok 4>
}
