#!/bin/bash
export SDKMAN_DIR="$HOME/.sdkman"
source "$SDKMAN_DIR/bin/sdkman-init.sh"
sdk env install
sdk env
cd quiz-app
mvn clean install
cd ui
mvn javafx:run
