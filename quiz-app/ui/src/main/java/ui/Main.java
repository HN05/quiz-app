package ui;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

// <Grok 4>
/** JavaFX App. */
// <\Grok 4>
public class Main extends Application {
  private static Scene scene = null;
  private static Controller controller = null;

  // <Grok 4>
  /**
   * Current controller.
   *
   * @return currently loaded controller
   */
  // <\Grok 4>
  public static Controller getController() {
    return controller;
  }

  // <Grok 4>
  /**
   * Current scene.
   *
   * @return currently selected scene
   */
  // <\Grok 4>
  
  @SuppressFBWarnings("MS_EXPOSE_REP")
  public static Scene getScene() {
    return scene;
  }

  @Override
  public void start(Stage stage) throws IOException {
    loadHome();
    stage.setScene(scene);
    stage.setTitle("quiz-app");
    stage.show();
  }

  static void loadHome() throws IOException {
    scene = new Scene(loadFxml("Home"), 600, 700);
  }

  static void setRoot(String fxml) throws IOException {
    scene.setRoot(loadFxml(fxml));
  }

  private static Parent loadFxml(String fxml) throws IOException {
    String resource = "/" + fxml + ".fxml"; // load from classpath root
    FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(resource));
    if (fxmlLoader.getLocation() == null) {
      throw new IOException("FXML resource not found on classpath: " + resource);
    }
    final Parent root = fxmlLoader.load();
    controller = fxmlLoader.getController();
    return root;
  }

  // <Grok 4>
  /**
   * Main method.
   *
   * @param args program arguments
   */
  // <\Grok 4>
  public static void main(String[] args) {
    launch(args);
  }
}
