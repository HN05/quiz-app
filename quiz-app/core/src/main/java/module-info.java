module quiz.core {
  exports core;
  exports core.model;

  opens core.model to
      com.fasterxml.jackson.databind;

  requires com.fasterxml.jackson.databind;
  requires static com.github.spotbugs.annotations;
}
