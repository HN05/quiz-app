#!/bin/bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk env install
sdk env
cd quiz-app
mvn clean install
cd ui
mvn javafx:run
