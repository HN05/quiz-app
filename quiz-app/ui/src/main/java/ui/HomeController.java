package ui;

import core.IQuizIO;
import core.QuizSession;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import persistence.QuizPersistence;

public class HomeController implements Controller {
  @FXML private Button loadButton;
  private final String fileSepartor = FileSystems.getDefault().getSeparator();

  private final QuizSession context = QuizSession.getInstance();

  private File getFile() {

    FileChooser chooser = new FileChooser();
    chooser.setInitialDirectory(
        new File(
            System.getProperty("user.dir")
                + fileSepartor
                + ".."
                + fileSepartor
                + ".."
                + fileSepartor
                + "quiz-archive"));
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
    try {
      context.loadQuiz(loader, selectedFile.getPath());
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
