package ui;

import core.Quiz;
import core.utils.QuizLoader;
import java.io.IOException;
import java.io.InputStream;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * Main entry point for the quiz application UI using JavaFX.
 */
public class Main extends Application {

  /**
   * Starts the JavaFX application, loading a quiz from resources and displaying its name.
   *
   * @param stage the primary stage for the application
   * @throws Exception if an error occurs during startup
   */
  @Override
  public void start(Stage stage) throws Exception {
    try {
      QuizLoader loader = new QuizLoader();
      InputStream is = Main.class.getClassLoader().getResourceAsStream("questions.json");
      if (is == null) {
        throw new IOException("questions.json not found on classpath");
      }
      Quiz quiz = loader.load(is);
      String quizInfo = "Loaded Quiz: " + quiz.getName();
      Label label = new Label(quizInfo);
      StackPane root = new StackPane(label);
      Scene scene = new Scene(root, 300, 200);
      stage.setTitle("Quiz App");
      stage.setScene(scene);
      stage.show();
    } catch (IOException e) {
      Label label = new Label("Failed to load quiz: " + e.getMessage());
      StackPane root = new StackPane(label);
      Scene scene = new Scene(root, 300, 200);
      stage.setTitle("Quiz App Error");
      stage.setScene(scene);
      stage.show();
    }
  }

  /**
   * Launches the JavaFX application.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    launch();
  }
}