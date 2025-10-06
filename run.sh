#!/bin/bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk env install
cd quiz-app
mvn clean install -DskipTests=true
cd ui
mvn javafx:run
