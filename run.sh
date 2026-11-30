#!/bin/bash

set -e

# Navigate to the project directory
cd "$(dirname "$0")"

echo "========================================"
echo "TURING MACHINE SIMULATOR - RUN SCRIPT"
echo "COSC 352 - Final Capstone Project"
echo "========================================"

# Verify Java installation
if ! command -v java >/dev/null 2>&1; then
    echo "ERROR: Java is not installed."
    echo "Please install JDK 17 or later."
    exit 1
fi

# Check whether compilation is required
if [ ! -f Main.class ] || \
   [ ! -f TuringMachine.class ] || \
   [ ! -f Transition.class ] || \
   [ ! -f TuringMachineTest.class ] || \
   [ Main.java -nt Main.class ] || \
   [ TuringMachine.java -nt TuringMachine.class ] || \
   [ Transition.java -nt Transition.class ] || \
   [ TuringMachineTest.java -nt TuringMachineTest.class ]; then

    echo ""
    echo "Building project before execution..."

    bash build.sh
fi

echo ""
echo "Starting Turing Machine Simulator..."
echo ""

exec java -cp . Main