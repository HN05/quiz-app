#!/bin/bash
java -jar google-java-format.jar -i $(git ls-files '*.java')
