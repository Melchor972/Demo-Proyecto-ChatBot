#!/bin/sh
set -eu
mkdir -p out
find src/main/java src/test/java -name '*.java' > out/sources.txt
javac -encoding UTF-8 -d out @out/sources.txt
java -cp out fmatbot.PruebaDominio
java -cp out fmatbot.PruebaIntegracion

java -cp out fmatbot.PruebaFinal
