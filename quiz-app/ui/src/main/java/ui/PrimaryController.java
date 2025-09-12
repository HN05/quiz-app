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
    private List<Button> answerButtons;

    private final QuizSession session = QuizSession.getInstance();

    // answered should be refactored out to seperate view class
    private boolean answered = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.answerButtons = Arrays.asList(answer1, answer2, answer3, answer4);
        render();
    }

    @FXML
    public void handleAnswer(ActionEvent event) {
        if (answered) return;
        answered = true;

        // Extract the id
        Button selectedButton = (Button) event.getSource();
        UUID selectedId = (UUID) selectedButton.getUserData();
        if (selectedId == null) return;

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

    // everything below should be refactored out into seperate view class

    private void render() {
        Question currentQuestion = session.getCurrentQuestion();

        if (session.isFinished()) {
            renderFinished();
            return;
        }

        Option[] options = currentQuestion.getOptions();
        renderAnswerButtons(options);

        renderFeedbackLabel();

        questionLabel.setText(currentQuestion.getQuestion());
        nextButton.setText("→");
        nextButton.setVisible(answered);
    }

    private void renderFinished() {
        questionLabel.setText("Quiz completed! You got " + session.getScore() + "/" + session.getTotalQuestions());
        for (var button : answerButtons) {
            button.setDisable(true);
        }
        nextButton.setText("Back to Home");
        nextButton.setVisible(true);
        feedbackLabel.setText("");
        feedbackLabel.getStyleClass().removeAll("correct", "incorrect");
    }

    private void renderAnswerButtons(Option[] options) {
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

    private void renderFeedbackLabel() {
        feedbackLabel.getStyleClass().removeAll("correct", "incorrect"); // clear the styles
        if (!answered) {
            feedbackLabel.setText("");
            return;
        }
        if (session.isCorrect()) {
            feedbackLabel.setText("Riktig!");
            feedbackLabel.getStyleClass().add("correct");
        } else {
            feedbackLabel.setText("Feil!");
            feedbackLabel.getStyleClass().add("incorrect");
        }
    }
}