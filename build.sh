#!/bin/bash

set -e

# Navigate to the project directory
cd "$(dirname "$0")"

echo "========================================"
echo "TURING MACHINE SIMULATOR - BUILD SCRIPT"
echo "COSC 352 - Final Capstone Project"
echo "========================================"

# Verify Java installation
if ! command -v java >/dev/null 2>&1; then
    echo "ERROR: Java is not installed."
    echo "Please install JDK 17 or later."
    exit 1
fi

# Verify Java compiler installation
if ! command -v javac >/dev/null 2>&1; then
    echo "ERROR: Java compiler is not installed."
    echo "Please install JDK 17 or later."
    exit 1
fi

echo ""
echo "Java version:"
java -version

echo ""
echo "Java compiler version:"
javac -version

echo ""
echo "Removing previous compiled files..."

rm -f Main.class
rm -f TuringMachine.class
rm -f Transition.class
rm -f TuringMachineTest.class

echo ""
echo "Compiling Java source files..."

javac --release 17 -encoding UTF-8 \
    Main.java \
    TuringMachine.java \
    Transition.java \
    TuringMachineTest.java

echo ""
echo "Compilation successful."

echo ""
echo "Running automated tests..."
echo ""

java TuringMachineTest

echo ""
echo "========================================"
echo "BUILD COMPLETED SUCCESSFULLY"
echo "All automated tests passed."
echo "Run ./run.sh to start the simulator."
echo "========================================"