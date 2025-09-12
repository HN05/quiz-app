package ui;


import core.utils.Context;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class PrimaryController implements Controller{
    @FXML private Label questionLabel;
    @FXML private Label feedbackLabel;
    @FXML private Button answer1;
    @FXML private Button answer2;
    @FXML private Button answer3;
    @FXML private Button answer4;
    @FXML private Button loadButton;

    Context context = Context.getInstance();

    @FXML
    public void chooseFiles() {}

    @FXML
    public void isCorrectAnswer() {}

    @FXML
    public void nextQuestion() {}

    @FXML
    public void handleLoadQuiz() {
        context.loadQuiz();
        var a = 0;
    }

    @FXML
    public void handleAnswer() {}

    @FXML
    public void handleNext() {}
}
