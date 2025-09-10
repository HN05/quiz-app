module quiz.ui {
    requires quiz.core;
    requires javafx.controls;
    // [Grok 4] Remove: requires javafx.fxml;
    opens ui to javafx.graphics;
}
