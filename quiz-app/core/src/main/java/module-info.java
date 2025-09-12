module quiz.core {
  exports core;
  exports core.utils;
  opens core to com.fasterxml.jackson.databind;
  requires com.fasterxml.jackson.databind;
}