#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 4 ]]; then
  echo "Usage: $0 <NEW_GROUP_ID> <NEW_ROOT_ARTIFACT_ID> <NEW_BASE_PACKAGE> <NEW_APP_NAME>" >&2
  exit 1
fi

NEW_GROUP_ID="$1"
NEW_ROOT_ARTIFACT_ID="$2"
NEW_BASE_PACKAGE="$3"
NEW_APP_NAME="$4"

OLD_GROUP_ID="com.example.template"
OLD_ROOT_ARTIFACT_ID="service-template"
OLD_BASE_PACKAGE="com.example.template"
OLD_APP_NAME="service-template"

OLD_PATH="${OLD_BASE_PACKAGE//.//}"
NEW_PATH="${NEW_BASE_PACKAGE//.//}"

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"

replace_in_files() {
  find . -type f \( \
    -name '*.java' -o -name '*.yml' -o -name '*.yaml' -o -name '*.md' -o -name '*.xml' -o \
    -name 'Dockerfile' -o \( -path '*/.github/workflows/*' -a -name '*.yml' \) \) \
    ! -path './.git/*' ! -path '*/target/*' \
    -print0 | while IFS= read -r -d '' f; do
    if grep -q "$OLD_GROUP_ID\|$OLD_ROOT_ARTIFACT_ID\|$OLD_BASE_PACKAGE\|$OLD_APP_NAME" "$f" 2>/dev/null; then
      sed -i.bak \
        -e "s/${OLD_GROUP_ID//./\\.}/${NEW_GROUP_ID//./\\.}/g" \
        -e "s/${OLD_ROOT_ARTIFACT_ID}/${NEW_ROOT_ARTIFACT_ID}/g" \
        -e "s/${OLD_BASE_PACKAGE//./\\.}/${NEW_BASE_PACKAGE//./\\.}/g" \
        -e "s/${OLD_APP_NAME}/${NEW_APP_NAME}/g" \
        "$f" && rm -f "$f.bak"
    fi
  done
}

move_java_tree() {
  local base="$1"
  local src_old="$base/java/$OLD_PATH"
  local src_new="$base/java/$NEW_PATH"
  if [[ -d "$src_old" ]]; then
    mkdir -p "$(dirname "$src_new")"
    mv "$src_old" "$src_new"
    # prune empty dirs left under old package root
    local d
    d="$(dirname "$src_old")"
    while [[ "$d" == *"/com"* ]] && [[ -d "$d" ]]; do
      rmdir "$d" 2>/dev/null || break
      d="$(dirname "$d")"
    done
  fi
}

replace_in_files

for kind in main test; do
  move_java_tree "$ROOT/src/$kind"
done

echo "Rename complete. Run: mvn -B clean verify"
echo "If any placeholder remains, search for: $OLD_GROUP_ID $OLD_ROOT_ARTIFACT_ID $OLD_BASE_PACKAGE"
