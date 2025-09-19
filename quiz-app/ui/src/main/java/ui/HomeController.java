package ui;

import core.QuizSession;
import core.QuizStorage;

import java.io.File;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import persistence.QuizLoader;

public class HomeController implements Controller {
  @FXML private Button loadButton;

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
    if (selectedFile == null) {
      return;
    }

    QuizStorage loader = new QuizLoader();
    context.loadQuiz(loader, selectedFile.getPath());
    try {
      Main.setRoot("Primary");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
