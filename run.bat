<<<<<<< HEAD
@echo on
=======
@echo off
>>>>>>> 1e2560a96325ee99d9089c91334b75e746473bc3
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk env install
sdk env
cd quiz-app
call mvn clean install
cd ui
call mvn javafx:run
