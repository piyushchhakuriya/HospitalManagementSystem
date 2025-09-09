#!/bin/bash
mkdir -p out
javac -d out -sourcepath src src/hospital/Main.java
if [ $? -eq 0 ]; then
  echo "Build success. Running..."
  java -cp out hospital.Main
else
  echo "Build failed."
fi
