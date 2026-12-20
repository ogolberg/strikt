#!/usr/bin/env bash
# Publishes every module to a scratch local Maven repository and checks that
# all expected artifacts were produced. Kotlin silently skips publications for
# targets it cannot build on the current host, which would otherwise lead to an
# incomplete release.
#
# Usage: verify-publications.sh <version>
set -euo pipefail

version="${1:?usage: verify-publications.sh <version>}"
repo="$(mktemp -d)"
trap 'rm -rf "$repo"' EXIT

./gradlew -Dmaven.repo.local="$repo" -Pversion="$version" publishToMavenLocal

expected=(
  strikt-bom
  strikt-core
  strikt-core-jvm
  strikt-core-js
  strikt-core-linuxx64
  strikt-core-macosarm64
  strikt-android
  strikt-arrow
  strikt-jackson
  strikt-jvm
  strikt-mockk
  strikt-protobuf
  strikt-spring
)

missing=0
for artifact in "${expected[@]}"; do
  if [ -f "$repo/gg/ole/strikt/$artifact/$version/$artifact-$version.pom" ]; then
    echo "ok       $artifact"
  else
    echo "MISSING  $artifact"
    missing=1
  fi
done
exit "$missing"
