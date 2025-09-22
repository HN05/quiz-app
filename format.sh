#!/bin/bash
java -jar google-java-format.jar -i $(git ls-files '*.java')
cd quiz-app
mvn checkstyle:check | grep "^\[WARN\]"
