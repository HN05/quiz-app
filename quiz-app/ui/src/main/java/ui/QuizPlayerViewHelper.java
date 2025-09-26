package ui;

import core.model.Option;
import core.model.Question;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.List;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class QuizPlayerViewHelper {
  private final List<Button> answerButtons;
  private final Label questionLabel;
  private final Label feedbackLabel;
  private final Button nextButton;

  @SuppressFBWarnings(
      value = "EI_EXPOSE_REP2",
      justification = "JavaFX controls are intentionally shared, renderer mutates them by design")
  public QuizPlayerViewHelper(
      List<Button> answerButtons, Label questionLabel, Label feedbackLabel, Button nextButton) {
    this.answerButtons = answerButtons;
    this.questionLabel = questionLabel;
    this.feedbackLabel = feedbackLabel;
    this.nextButton = nextButton;
  }

  public void renderAnswerButtons(Option[] options, boolean answered) {
    for (int i = 0; i < answerButtons.size(); i++) {
      Button button = answerButtons.get(i);
      if (i < options.length) {
        // fill out option info
        Option option = options[i];
        button.setText(option.getOptionString());
        button.setUserData(option.getId());
        button.setDisable(answered);
      } else {
        // no option available for button
        button.setText("");
        button.setUserData(null);
        button.setDisable(true);
      }
    }
  }

  public void renderFinished(int score, int total) {
    questionLabel.setText("Quiz completed! You got " + score + "/" + total);
    for (var button : answerButtons) {
      button.setDisable(true);
    }
    nextButton.setText("Back to Home");
    nextButton.setVisible(true);
    feedbackLabel.setText("");
    feedbackLabel.getStyleClass().removeAll("correct", "incorrect");
  }

  public void renderFeedbackLabel(boolean answered, boolean isCorrect) {
    feedbackLabel.getStyleClass().removeAll("correct", "incorrect"); // clear the styles
    if (!answered) {
      feedbackLabel.setText("");
      return;
    }
    if (isCorrect) {
      feedbackLabel.setText("Correct!");
      feedbackLabel.getStyleClass().add("correct");
    } else {
      feedbackLabel.setText("Wrong!");
      feedbackLabel.getStyleClass().add("incorrect");
    }
  }

  public void renderQuestionLabel(Question question) {
    questionLabel.setText(question.getQuestion());
  }

  public void renderNextButton(boolean answered) {
    nextButton.setText("→");
    nextButton.setVisible(answered);
  }
}
