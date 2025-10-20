package ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.when;

import java.io.File;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;

/**
 * Test the FilePickerUtil class with mockito. The class is impractical to test with testfx since
 * the ui is os provided.
 */
class FilePickerUtilTest {

  @Test
  @DisplayName("getQuizFileTest")
  void getQuizFileTest() {

    File dummyFile = new File("test.json");
    Window dummyWindow = mock(Window.class);

    try (MockedConstruction<FileChooser> mocked =
        mockConstruction(
            FileChooser.class,
            (mock, context) -> {
              // Stub showOpenDialog to return a dummy file
              when(mock.showOpenDialog(any(Window.class))).thenReturn(dummyFile);

              // Stub getExtensionFilters to return a real list (prevents nullpointerexception).
              ObservableList<FileChooser.ExtensionFilter> filters =
                  FXCollections.observableArrayList();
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
