package ui;

import core.utils.Context;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;

public class HomeController implements Controller {
    @FXML
    private Button loadButton;

    @FXML
    public void handleLoadQuiz() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Load Quiz");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("JSON Files", "*.json"));
        File selectedFile = chooser.showOpenDialog(loadButton.getScene().getWindow());
        if (selectedFile != null) {
            Context context = Context.getInstance();
            context.loadQuiz(selectedFile.getPath());
            try {
                Main.setRoot("Primary");
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Quiz loaded: " + context.getTotalQuestions() + " questions");
        }
    }
}