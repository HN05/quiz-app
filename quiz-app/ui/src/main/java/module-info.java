module quiz.ui {
    requires quiz.core;
    requires javafx.controls;
    requires javafx.fxml;
    exports ui;
    //opens ui to javafx.graphics;
    opens ui to javafx.fxml;
}
