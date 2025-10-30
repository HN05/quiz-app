module quiz.core {
  exports core;
  exports core.model;

  opens core.model to
      tools.jackson.databind;

  requires tools.jackson.databind;
  requires static com.github.spotbugs.annotations;
}
