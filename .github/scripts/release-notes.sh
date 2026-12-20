#!/usr/bin/env bash
# Prints the CHANGELOG.md entry for a version: everything under its heading up
# to the next heading. Fails if the changelog has no entry for the version, so
# that a release cannot be published without one.
#
# Usage: release-notes.sh <version>
set -euo pipefail

version="${1:?usage: release-notes.sh <version>}"

notes="$(awk -v version="$version" '
  /^##+ / {
    if (found) exit
    if ($2 == version) { found = 1; next }
  }
  found { print }
' CHANGELOG.md)"

if [ -z "${notes//[[:space:]]/}" ]; then
  echo "CHANGELOG.md has no entry for version $version" >&2
  exit 1
fi

printf '%s\n' "$notes"
