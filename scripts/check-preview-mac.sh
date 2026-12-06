#!/bin/bash
set -euo pipefail
cd "$(dirname "$0")/.."
qa=$(mktemp -d)
trap 'rm -rf "$qa"' EXIT
swift build --product NotepadMac
bin=$(swift build --show-bin-path)
sources=()
for source in Sources/NotepadMac/*.swift; do
    [[ "$source" == */main.swift ]] || sources+=("$source")
done
swiftc -I "$bin/Modules" "$bin"/NotepadCore.build/*.swift.o \
    "${sources[@]}" "$bin/NotepadMac.build/DerivedSources/resource_bundle_accessor.swift" \
    Tests/PreviewSmoke/main.swift -o "$qa/preview-smoke"
NOTEPAD_SESSION_DIR="$qa/session" "$qa/preview-smoke"
