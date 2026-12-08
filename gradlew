#!/usr/bin/env bash
set -euo pipefail
VERSION=8.9
BASE="${GRADLE_USER_HOME:-$HOME/.gradle}/wrapper/dists/gradle-$VERSION-bin/manual"
BIN="$BASE/gradle-$VERSION/bin/gradle"
if [ ! -x "$BIN" ]; then
  mkdir -p "$BASE"
  curl -fsSL "https://services.gradle.org/distributions/gradle-$VERSION-bin.zip" -o "$BASE/gradle.zip"
  unzip -q -o "$BASE/gradle.zip" -d "$BASE"
fi
exec "$BIN" "$@"
