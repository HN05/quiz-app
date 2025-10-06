package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

import org.mockito.MockedConstruction;
import org.mockito.Mockito;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.Window;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

public class FilePickerUtilTest extends ApplicationTest{
    
    @Override
    public void start(Stage stage) throws IOException {
    Main.loadHome();
    stage.setScene(Main.getScene());
    stage.show();
    Controller controller = Main.getController();
    assertInstanceOf(HomeController.class, controller);
    }

    @Test
    @DisplayName("getQuizFileTest")
    void getQuizFileTest(){
        
        File dummyFile = new File("test.json");
        Window dummyWindow = mock(Window.class);

        try (MockedConstruction<FileChooser> mocked = mockConstruction(FileChooser.class,
                (mock, context) -> {
                    // Stub showOpenDialog to return a dummy file
                    when(mock.showOpenDialog(any(Window.class))).thenReturn(dummyFile);

                    // Stub getExtensionFilters to return a real list (prevents nullpointerexception).
                    ObservableList<FileChooser.ExtensionFilter> filters = FXCollections.observableArrayList();
                    when(mock.getExtensionFilters()).thenReturn(filters);
                })) {
            Optional<File> returned = FilePickerUtil.getQuizFile(dummyWindow);
            assertTrue(returned.isPresent(), "Expected Optional with a file");
            assertEquals(dummyFile, returned.get()); 
        }
    }
    @Test
    @DisplayName("Throws IllegalArgumentException when window is null")
    void testNullWindowThrows() {
        assertThrows(IllegalArgumentException.class, () -> FilePickerUtil.getQuizFile(null));
    }
    








}
