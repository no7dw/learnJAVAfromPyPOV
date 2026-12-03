#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
if [[ -f "${ROOT}/.env.java" ]]; then
  # shellcheck disable=SC1091
  source "${ROOT}/.env.java"
fi

MODULE="${1:?module folder name e.g. 01-basics}"
CLASS="${2:?main class simple name e.g. OrderTotal}"
SRC_DIR="${ROOT}/modules/${MODULE}/java"
OUT_DIR="${ROOT}/modules/${MODULE}/java/out"

mkdir -p "${OUT_DIR}"
mapfile -t SOURCES < <(find "${SRC_DIR}" -name '*.java' -not -path '*/out/*' | sort)
if [[ ${#SOURCES[@]} -eq 0 ]]; then
  echo "No java sources in ${SRC_DIR}" >&2
  exit 1
fi
javac --release 17 -d "${OUT_DIR}" "${SOURCES[@]}"
# Run with repo root as cwd so relative data paths work for module 07
cd "${ROOT}"
java -cp "${OUT_DIR}" "${CLASS}"
