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
    public void chooseFiles() {
        System.out.println("chooseFiles");
    }

    @FXML
    public void isCorrectAnswer() {
        System.out.println("isCorrectAnswer");
    }

    @FXML
    public void nextQuestion() {
        System.out.println("nextQuestion");
    }

    @FXML
    public void handleLoadQuiz() {
        System.out.println("handleLoadQuiz");
        context.loadQuiz();
        var a = 0;
    }

    @FXML
    public void handleAnswer() {
        System.out.println("handleAnswer");
    }

    @FXML
    public void handleNext() {
        System.out.println("handleNext");
    }
}
