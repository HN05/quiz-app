module quiz.ui {
    requires quiz.core;
    requires javafx.controls;
    requires javafx.fxml;
    //opens ui to javafx.graphics;
    opens ui to javafx.fxml;
}
