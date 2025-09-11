
// [MADE BY GROK 4]
package ui;

import core.Quiz;  // Import from core module
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // Minimal integration with core: Create a Quiz and display something
        String quizInfo = "Quiz";

        Label label = new Label(quizInfo);
        StackPane root = new StackPane(label);
        Scene scene = new Scene(root, 300, 200);  // Small window

        stage.setTitle("Bare-Bones Quiz App");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
