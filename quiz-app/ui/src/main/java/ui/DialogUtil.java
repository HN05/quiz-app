package ui;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Window;

public class DialogUtil {
  private DialogUtil() {}  

  /**
   * Displays a modal alert dialog with the specified type, title, and content text. Sets the dialog
   * owner to the current stage if available.
   *
   * @param type the AlertType (e.g., ERROR, WARNING)
   * @param title the title of the alert
   * @param content the content text to display
   */
  public static void showAlert(Window owner, AlertType type, String title, String content) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setContentText(content);
    alert.setHeaderText(null);
    
    // Non-blocking in tests to avoid FX thread deadlock
    if (Boolean.getBoolean("testfx.nonblocking.dialogs")) {
      alert.show();  // Lets FX thread continue; test can interact
    } else {
      alert.showAndWait();  // Blocking for prod UX
    }
  }

  public static void showAlert(AlertType type, String title, String content) {
    showAlert(null, type, title, content);
  }
}
