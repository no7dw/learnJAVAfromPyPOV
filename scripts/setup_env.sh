#!/usr/bin/env bash
set -euo pipefail

echo "==> Python → Java env check"

if command -v brew >/dev/null 2>&1; then
  if [[ ! -d /opt/homebrew/opt/openjdk@17 && ! -d /usr/local/opt/openjdk@17 ]]; then
    echo "Installing openjdk@17 via Homebrew..."
    brew install openjdk@17
  fi
  if ! command -v mvn >/dev/null 2>&1; then
    echo "Installing maven via Homebrew..."
    brew install maven
  fi
else
  echo "Homebrew not found. Install JDK 17+ and Maven manually."
fi

# Prefer JDK 17
if [[ -d /opt/homebrew/opt/openjdk@17 ]]; then
  JAVA_HOME_CANDIDATE="/opt/homebrew/opt/openjdk@17"
elif [[ -d /usr/local/opt/openjdk@17 ]]; then
  JAVA_HOME_CANDIDATE="/usr/local/opt/openjdk@17"
else
  JAVA_HOME_CANDIDATE="${JAVA_HOME:-}"
fi

if [[ -n "${JAVA_HOME_CANDIDATE}" ]]; then
  export JAVA_HOME="${JAVA_HOME_CANDIDATE}"
  export PATH="${JAVA_HOME}/bin:${PATH}"
fi

echo
echo "JAVA_HOME=${JAVA_HOME:-"(unset)"}"
java -version
javac -version
mvn -v | head -5
python3 --version

ENV_FILE="$(cd "$(dirname "$0")/.." && pwd)/.env.java"
cat > "${ENV_FILE}" <<ENV
export JAVA_HOME="${JAVA_HOME}"
export PATH="\${JAVA_HOME}/bin:\${PATH}"
ENV

echo
echo "Wrote ${ENV_FILE}"
echo "Add to your shell:  source $(basename "$(dirname "$0")")/../.env.java"
echo "Or:  source ${ENV_FILE}"
echo
echo "Done."
