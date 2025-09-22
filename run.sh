#!/bin/bash
sdk env install
sdk env
cd quiz-app
mvn clean install
cd ui
mvn javafx:run
