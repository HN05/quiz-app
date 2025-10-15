import os
import subprocess

os.chdir("quiz-app") # cd to correct dir

# Run spotless silently
subprocess.run("mvn spotless:apply", shell=True, stdout=subprocess.DEVNULL)

# Get remaining warnings from checkstyle
result = subprocess.run(
    "mvn checkstyle:check",
    capture_output=True,
    text=True,
    shell=True
)

print("Ran autformat, you might have to add and commit again.")
print("Also might be some unresolved warnings, you should fix them before pushing, will be printed out below:")
print()
for line in result.stdout.splitlines():
    if line.startswith("[WARN]"):
        print(line)
