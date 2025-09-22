package ui;

import core.QuizSession;
import core.IQuizIO;

import java.io.File;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import persistence.QuizPersistence;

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

    IQuizIO loader = new QuizPersistence();
    context.loadQuiz(loader, selectedFile.getPath());
    try {
      Main.setRoot("QuizPlayer");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  @FXML
  public void handleCreateQuiz() {
    try {
      Main.setRoot("CreateQuiz");
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
