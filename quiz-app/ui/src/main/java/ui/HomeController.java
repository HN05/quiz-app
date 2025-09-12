package ui;

import core.utils.QuizSession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;

public class HomeController implements Controller {
    @FXML
    private Button loadButton;

    private final QuizSession context = QuizSession.getInstance();

    private File getFile() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Load Quiz");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON Files", "*.json"));
        return chooser.showOpenDialog(loadButton.getScene().getWindow());
    }

    @FXML
    public void handleLoadQuiz() {
        File selectedFile = getFile();
        if (selectedFile == null)
            return;

        context.loadQuiz(selectedFile.getPath());
        try {
            Main.setRoot("Primary");
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Quiz loaded: " + context.getTotalQuestions() + " questions");
    }
}