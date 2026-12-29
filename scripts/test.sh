#!/bin/sh
set -eu
cd "$(dirname "$0")/.."
mkdir -p out/test
javac --release 17 -encoding UTF-8 -d out/test src/main/java/TDA/*.java src/main/java/EstudiosIndependientes/*.java src/test/java/EstudiosIndependientes/*.java
java -cp out/test EstudiosIndependientes.RutasMetroTest
