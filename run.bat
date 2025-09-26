@echo off
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk env install
sdk env
cd quiz-app
call mvn clean install
cd ui
call mvn javafx:run
