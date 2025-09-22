package ui;

import java.util.List;
import java.util.UUID;

import core.model.Option;
import core.model.Question;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class CreateQuizViewLogic {
  private List<TextField> options;
  private List<RadioButton> correctOptionButtons;
  private ToggleGroup toggleGroup;
  private Button removeButton;
  private Button addQuestionButton;


  @SuppressFBWarnings(
      value = "EI_EXPOSE_REP2",
      justification = "JavaFX controls are intentionally shared, renderer mutates them by design")
  public CreateQuizViewLogic(List<TextField> options, List<RadioButton> correctOptionButtons, Button removeButton, Button addQuestionButton) {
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

  public void clearFields() {
    for (var option : options) {
      option.clear();
    }
    toggleGroup.selectToggle(correctOptionButtons.get(0));
  }

  public UUID getCorrectId(UUID[] optionIds) {
    UUID correctId = null;
    RadioButton selectedRb = (RadioButton) toggleGroup.getSelectedToggle();
    if (selectedRb == null) {
      throw new IllegalStateException("One radio button should always be selected");
    }
    for (int i = 0; i < correctOptionButtons.size(); i++) {
      if (selectedRb == correctOptionButtons.get(i)) {
        correctId = optionIds[i];
      }
    }
    if (correctId == null) {
      throw new IllegalStateException("Somehow no correct id (is null)");
    }
    return correctId;
  }

  public void loadQuestion(Question question) {
    Option[] opts = question.getOptions();
    UUID correctId = question.getCorrectOptionId();
    for (int i = 0; i < opts.length; i++) {
      Option opt = opts[i];
      var field = options.get(i);
      field.setText(opt.getOptionString());

      if (opt.getId().equals(correctId)) {
        toggleGroup.selectToggle(correctOptionButtons.get(i));
      }
    }
  }

  public void clearEditingMode() {
    addQuestionButton.setText("Add Question");
    removeButton.setVisible(false);
  }
}