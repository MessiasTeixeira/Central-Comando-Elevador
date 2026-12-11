#!/usr/bin/env sh
set -e
cd "$(dirname "$0")"
if ! command -v javac >/dev/null 2>&1; then
    echo "Java nao encontrado. Instale o JDK 17 ou superior e tente de novo."
    exit 1
fi
rm -rf out
javac --release 17 -encoding UTF-8 -d out -sourcepath src src/elevador/App.java
java -cp out elevador.App
