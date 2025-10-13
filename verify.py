import os
import subprocess

os.chdir("quiz-app") # cd to correct dir

# Ansi color codes
RED = '\033[91m'
RESET = '\033[0m'

# Get warnings from checkstyle
result = subprocess.run(
    "mvn checkstyle:check",
    capture_output=True,
    shell = True,
    text=True
)

if "[WARN]" in result.stdout:
    print(f"{RED}Checkstyle has warnings:{RESET}")
    for line in result.stdout.splitlines():
        if line.startswith("[WARN]"):
            print(line)
    exit(1)

subprocess.run("mvn clean verify", shell=True,check=True)
