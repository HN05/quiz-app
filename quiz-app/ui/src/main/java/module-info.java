module quiz.ui {
    requires quiz.core;
    requires javafx.controls;
    // Remove: requires javafx.fxml;
    opens ui to javafx.graphics;  // Remove javafx.fxml from here
}
