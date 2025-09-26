package ui;

import core.QuizSession;
import core.model.Option;
import core.model.Question;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;
import java.util.UUID;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/**
 * Controller for the quiz player view in the JavaFX application. Manages user interactions for
 * answering questions and navigating through the quiz. Uses a view helper to render UI components
 * based on the quiz session state.
 */
public class QuizPlayerController implements Controller, Initializable {
  /** The label displaying the current question text. */
  @FXML private Label questionLabel;

  /** The label displaying feedback on the user's answer (e.g., "Correct!" or "Wrong!"). */
  @FXML private Label feedbackLabel;

  /** The first answer option button. */
  @FXML private Button answer1;

  /** The second answer option button. */
  @FXML private Button answer2;

  /** The third answer option button. */
  @FXML private Button answer3;

  /** The fourth answer option button. */
  @FXML private Button answer4;

  /** The button for proceeding to the next question or finishing the quiz. */
  @FXML private Button nextButton;

  /** The singleton quiz session managing the current quiz state. */
  private final QuizSession session = QuizSession.getInstance();

  /** Helper for rendering the view components. */
  private QuizPlayerViewHelper viewHelper = null;

  /**
   * Flag indicating if the current question has been answered. Could make a view controller later
   * if state becomes too much.
   */
  private boolean answered = false;

  /**
   * Initializes the controller after FXML loading. Sets up the view helper with UI components and
   * renders the initial state.
   *
   * @param location the location used to resolve relative paths for the root object
   * @param resources the resources used to localize the root object
   */
  @Override
  public void initialize(URL location, ResourceBundle resources) {
    List<Button> answerButtons = Arrays.asList(answer1, answer2, answer3, answer4);
    this.viewHelper =
        new QuizPlayerViewHelper(answerButtons, questionLabel, feedbackLabel, nextButton);
    render();
  }

  /**
   * Handles the action event when an answer button is clicked. Submits the selected answer to the
   * session if not already answered.
   *
   * @param event the action event
   */
  @FXML
  public void handleAnswer(ActionEvent event) {
    if (answered) {
      return;
    }
    answered = true;

    // Extract the id
    Button selectedButton = (Button) event.getSource();
    UUID selectedId = (UUID) selectedButton.getUserData();
    if (selectedId == null) {
      return;
    }

    session.sumbitAnswer(selectedId);

    render();
  }

  /**
   * Handles the action event when the next button is clicked. Proceeds to the next question or
   * returns to home if quiz is finished.
   *
   * @param event the action event
   */
  @FXML
  public void handleNext(ActionEvent event) {
    if (session.isFinished()) {
      try {
        Main.setRoot("Home");
      } catch (IOException e) {
        e.printStackTrace();
      }
      return;
    }
    session.nextQuestion();
    answered = false;
    render();
  }

  /**
   * Renders the current state of the quiz in the UI. Handles both ongoing questions and finished
   * quiz states.
   */
  private void render() {
    Question currentQuestion = session.getCurrentQuestion();

    if (session.isFinished()) {
      viewHelper.renderFinished(session.getScore(), session.getTotalQuestions());
      return;
    }

    Option[] options = currentQuestion.getOptions();
    viewHelper.renderAnswerButtons(options, answered);

    viewHelper.renderFeedbackLabel(answered, session.isCorrect());

    viewHelper.renderQuestionLabel(currentQuestion);
    viewHelper.renderNextButton(answered);
  }
}
