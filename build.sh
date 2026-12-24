#!/usr/bin/env bash
# Compile ConvexHullGUI (or ConvexHullGUI-2012) with a current JDK, against the
# Eclipse 3.5 libraries in export/ConvexHullGUI.zip. This checks that the code
# compiles. It does not run the program: the SWT native libraries in the export
# are 32-bit (i386/ppc), and current macOS cannot load them.
#
# Usage: ./build.sh [ConvexHullGUI | ConvexHullGUI-2012]   (default: ConvexHullGUI)
# Output: build/<project>/classes
set -euo pipefail

cd "$(dirname "$0")"
project="${1:-ConvexHullGUI}"
[ -d "$project/src" ] || { echo "No such project: $project" >&2; exit 1; }
command -v javac > /dev/null || { echo "javac not found; install a JDK (8 or later)" >&2; exit 1; }

libs=build/eclipse-3.5
if [ ! -d "$libs" ]; then
    echo "Extracting the Eclipse 3.5 libraries from export/ConvexHullGUI.zip"
    mkdir -p "$libs"
    unzip -q -o export/ConvexHullGUI.zip 'ConvexHullGUI/plugins/*.jar' -x '*.source_*' -d "$libs"
fi
cp=$(find "$libs" -name '*.jar' | sort | tr '\n' ':')

out="build/$project/classes"
rm -rf "$out"
mkdir -p "$out"
javac -nowarn --release 8 -cp "$cp" -d "$out" "$project"/src/convexhullgui/*.java
echo "Compiled $(find "$out" -name '*.class' | wc -l | tr -d ' ') classes into $out"
