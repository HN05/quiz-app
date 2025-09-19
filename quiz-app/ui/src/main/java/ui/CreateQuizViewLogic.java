package ui;

import java.util.List;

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
}