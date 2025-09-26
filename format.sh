#!/bin/bash
cd quiz-app
mvn spotless:apply > /dev/null
mvn checkstyle:check | grep "^\[WARN\]"
