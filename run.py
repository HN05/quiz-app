import os
import subprocess

os.chdir("quiz-app")
subprocess.run("mvn clean install -DskipTests", shell=True, check=True)
os.chdir("ui")
subprocess.run("mvn javafx:run", shell=True, check=True)
