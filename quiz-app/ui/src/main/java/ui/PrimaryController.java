package ui;

import core.QuizSession;
import core.model.Option;
import core.model.Question;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;
import java.util.UUID;

public class PrimaryController implements Controller, Initializable {
    @FXML
    private Label questionLabel;
    @FXML
    private Label feedbackLabel;
    @FXML
    private Button answer1;
    @FXML
    private Button answer2;
    @FXML
    private Button answer3;
    @FXML
    private Button answer4;
    @FXML
    private Button nextButton;

    private final QuizSession session = QuizSession.getInstance();
    private GameViewRenderer viewRenderer = null;

    // could make a view controller later if state becomes too much
    private boolean answered = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        List<Button> answerButtons = Arrays.asList(answer1, answer2, answer3, answer4);
        this.viewRenderer = new GameViewRenderer(answerButtons, questionLabel, feedbackLabel, nextButton);
        render();
    }

    @FXML
    public void handleAnswer(ActionEvent event) {
        if (answered)
            return;
        answered = true;

        // Extract the id
        Button selectedButton = (Button) event.getSource();
        UUID selectedId = (UUID) selectedButton.getUserData();
        if (selectedId == null){
            return;
        }
        session.sumbitAnswer(selectedId);
        render();
    }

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

    private void render() {
        Question currentQuestion = session.getCurrentQuestion();

        if (session.isFinished()) {
            viewRenderer.renderFinished(session.getScore(), session.getTotalQuestions());
            return;
        }

        Option[] options = currentQuestion.getOptions();
        viewRenderer.renderAnswerButtons(options, answered);

        viewRenderer.renderFeedbackLabel(answered, session.isCorrect());

        viewRenderer.renderQuestionLabel(currentQuestion);
        viewRenderer.renderNextButton(answered);
    }
}