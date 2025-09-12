package ui;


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


    @FXML
    public void chooseFiles() {}

    @FXML
    public void isCorrectAnswer() {}

    @FXML
    public void nextQuestion() {}

    @FXML
    public void handleLoadQuiz() {}

    @FXML
    public void handleAnswer() {}

    @FXML
    public void handleNext() {}
}
