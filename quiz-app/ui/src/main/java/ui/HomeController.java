package ui;

import core.IQuizIO;
import core.QuizSession;
import java.io.File;
import java.io.IOException;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import persistence.QuizPersistence;

public class HomeController implements Controller {
  @FXML private Button loadButton;

  private final QuizSession context = QuizSession.getInstance();

  @FXML
  public void handleLoadQuiz() {
    Optional<File> selectedFile = FilePickerUtil.getQuizFile(loadButton.getScene().getWindow());
    if (selectedFile.isEmpty()) return;

    String filePath = selectedFile.get().getPath();
    IQuizIO loader = new QuizPersistence();

    try {
      context.loadQuiz(loader, filePath);
    } catch (IOException e) {
      // add error handeling later
      e.printStackTrace();
    }

    try {
      Main.setRoot("QuizPlayer");
    } catch (IOException e) {
      // add error handeling later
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
