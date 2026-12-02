#!/usr/bin/env bash
set -euo pipefail
PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
AOSP_DIR="${AOSP_DIR:-$PROJECT_ROOT/.aosp}"
BUILD_JOBS="${BUILD_JOBS:-$(nproc)}"
MANIFEST_URL="https://android.googlesource.com/platform/manifest"
MANIFEST_BRANCH="android16-release"

if ! command -v repo >/dev/null 2>&1; then
  echo "ERROR: Google's repo launcher is required. Install it using the official AOSP setup instructions." >&2
  exit 2
fi
if ! command -v git >/dev/null 2>&1 || ! command -v make >/dev/null 2>&1; then
  echo "ERROR: git and make are required." >&2
  exit 2
fi

mkdir -p "$AOSP_DIR"
cd "$AOSP_DIR"
if [[ ! -d .repo ]]; then
  repo init -u "$MANIFEST_URL" -b "$MANIFEST_BRANCH"
fi
repo sync -c --no-tags --optimized-fetch -j"$BUILD_JOBS"

mkdir -p vendor packages/apps
rm -rf vendor/flexo packages/apps/FlexoSettings
cp -a "$PROJECT_ROOT/aosp/vendor/flexo" vendor/flexo
cp -a "$PROJECT_ROOT/aosp/packages/apps/FlexoSettings" packages/apps/FlexoSettings

source build/envsetup.sh
lunch flexo_x86_64-userdebug
m -j"$BUILD_JOBS" systemimage
echo "FLEXO emulator system image built at out/target/product/generic_x86_64/."
