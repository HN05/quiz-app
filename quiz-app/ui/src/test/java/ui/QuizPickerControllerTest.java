package ui;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;
import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import javafx.scene.control.ListView;
import javafx.stage.Stage;
import ui.util.QuizFactory;
import ui.util.QuizSession;
import ui.util.RemoteQuizAccess;


public class QuizPickerControllerTest extends ApplicationTest{
    
    QuizSession session;
    Controller controller;
    @Override
    public void start(Stage stage) throws IOException {

        Main.setup();
        Main.setPage(Main.Page.Home);
        session = QuizSession.getInstance();
        stage.setScene(Main.getScene());
        stage.show();
        controller = Main.getController();
        assertInstanceOf(HomeController.class, controller);

    }
    
    @Test
    void monotest(){
        
        clickOn("#loadButton");

        controller = Main.getController();
        
        ListView<String> list = lookup("#quizList").queryListView();

        interact(() -> list.getSelectionModel().selectFirst());

        clickOn("#selectButton");

        sleep(1000);

        assertFalse(session.isFinished());   

        
    }
}