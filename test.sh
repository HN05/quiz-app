#!/bin/bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk env install
cd quiz-app
mvn clean test
FILE="jacoco/index.html"
case "$(uname)" in
    Darwin*) open "$FILE";;
    Linux*) xdg-open "$FILE";;
    *) start "$REPORT";;
esac
