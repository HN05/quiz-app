package ui;

import core.utils.Context;
import core.Question;
import core.Option;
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
    @FXML private Label questionLabel;
    @FXML private Label feedbackLabel;
    @FXML private Button answer1;
    @FXML private Button answer2;
    @FXML private Button answer3;
    @FXML private Button answer4;
    @FXML private Button nextButton;
    private List<Button> answerButtons;

    Context context = Context.getInstance();
    private boolean answered = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.answerButtons = Arrays.asList(answer1, answer2, answer3, answer4);
        render();
    }

    private void renderFinished() {
        int total = context.getTotalQuestions();
        if (total > 0) {
            int right = context.getScore();
            int wrong = total - right;
            questionLabel.setText("Quiz completed! You got " + right + " right and " + wrong + " wrong.");
        } else {
            questionLabel.setText("Load a quiz first!");
        }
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
                button.setDisable(false);
            } else {
                // no option available for button
                button.setText("");
                button.setUserData(null);
                button.setDisable(true);
            }
        }
    }

    private void render() {
        Question currentQuestion = context.getCurrentQuestion();
        if (currentQuestion == null) {
            renderFinished();
            return;
        }
        questionLabel.setText(currentQuestion.getQuestion());
        renderAnswerButtons(currentQuestion.getOptions());
        answered = false;
        nextButton.setText("→");
        nextButton.setVisible(false);
        feedbackLabel.setText("");
        feedbackLabel.getStyleClass().removeAll("correct", "incorrect");
        System.out.println("Rendered question: " + currentQuestion.getQuestion());
    }

    @FXML
    public void handleAnswer(ActionEvent event) {
        if (answered) return;
        Button selectedButton = (Button) event.getSource();
        UUID selectedId = (UUID) selectedButton.getUserData();
        if (selectedId == null) return;
        Question currentQuestion = context.getCurrentQuestion();
        UUID correctId = currentQuestion.getCorrectOptionId();
        boolean isCorrect = selectedId.equals(correctId);
        if (isCorrect) {
            feedbackLabel.setText("Riktig!");
            feedbackLabel.getStyleClass().add("correct");
            context.incrementScore();
            System.out.println("Correct answer selected. Score updated to: " + context.getScore());
        } else {
            feedbackLabel.setText("Feil!");
            feedbackLabel.getStyleClass().add("incorrect");
            System.out.println("Incorrect answer selected.");
        }
        answer1.setDisable(true);
        answer2.setDisable(true);
        answer3.setDisable(true);
        answer4.setDisable(true);
        nextButton.setVisible(true);
        answered = true;
    }

    @FXML
    public void handleNext(ActionEvent event) {
        if (context.getCurrentQuestion() == null) {
            try {
                Main.setRoot("Home");
            } catch (IOException e) {
                e.printStackTrace();
            }
            return;
        }
        context.nextQuestion();
        render();
        System.out.println("Advanced to next question. Current index: " + context.getCurrentQuestionIndex());
    }
}