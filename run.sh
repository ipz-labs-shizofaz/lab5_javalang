#!/bin/bash
set -e

# Create bin directory if not exists
mkdir -p bin

# Compile all .java files into bin/
javac -d bin $(find src -name "*.java")

# Run the main class
java -cp bin app.Main
