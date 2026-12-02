#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
bash -n "$ROOT/scripts/build-aosp.sh"
python3 - "$ROOT" <<'PY'
import pathlib, sys, xml.etree.ElementTree as ET
root = pathlib.Path(sys.argv[1])
for path in root.rglob("*.xml"):
    ET.parse(path)
print("Source validation passed: shell syntax and XML are valid.")
PY
