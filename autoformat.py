import os
import subprocess

os.chdir("quiz-app") # cd to correct dir

# Run spotless silently
subprocess.run("mvn spotless:apply", shell=True, stdout=subprocess.DEVNULL)
