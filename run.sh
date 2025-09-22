#!/bin/bash
cd quiz-app
mvn clean install
cd ui
mvn javafx:run
