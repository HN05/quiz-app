#!/usr/bin/env bash
set -e

cd "$(dirname "$0")"

if [ -f "$HOME/.sdkman/bin/sdkman-init.sh" ]; then
  # shellcheck disable=SC1091
  source "$HOME/.sdkman/bin/sdkman-init.sh"
else
  echo "Fant ikke sdkman-init.sh. Installer SDKMAN! eller oppdater banen." >&2
  exit 1
fi

cd quiz-app
sdk env install >/dev/null

mvn -T 1C clean install -DskipTests

( cd rest && mvn spring-boot:run ) &
REST_PID=$!
trap "kill $REST_PID 2>/dev/null || true" EXIT

cd ui
mvn javafx:run
