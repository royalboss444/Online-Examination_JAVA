#!/bin/bash

echo "Building Online Examination System..."
mvn clean package

if [ $? -ne 0 ]; then
    echo "Build failed!"
    exit 1
fi

echo ""
echo "Starting Online Examination System..."
java -jar target/online-examination-system-1.0.0.jar

