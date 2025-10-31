module quiz.ui {
  requires quiz.core;
  requires quiz.persistence;
  requires quiz.ui.util;
  requires javafx.controls;
  requires javafx.fxml;
  requires javafx.graphics;
  requires static com.github.spotbugs.annotations;

  exports ui;

  // opens ui to javafx.graphics;
  opens ui to
      javafx.fxml;
}
