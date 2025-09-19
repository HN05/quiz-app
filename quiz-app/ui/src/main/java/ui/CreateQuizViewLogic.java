package ui;

import java.util.List;
import java.util.UUID;

import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class CreateQuizViewLogic {
  private List<TextField> options;
  private List<RadioButton> correctOptionButtons;
  private ToggleGroup toggleGroup;

  public CreateQuizViewLogic(List<TextField> options, List<RadioButton> correctOptionButtons) {
    this.options = options;
    this.correctOptionButtons = correctOptionButtons;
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
}