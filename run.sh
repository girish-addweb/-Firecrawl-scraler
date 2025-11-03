#!/bin/bash
# Enhanced FireCrawl Scraper - Unix/Linux/macOS Run Script

echo "Starting Enhanced FireCrawl Scraper..."

# Check if JAR exists
if [ -f "target/enhanced-firecrawl-scraper-2.0.0.jar" ]; then
    echo "Running from JAR file..."
    java -jar target/enhanced-firecrawl-scraper-2.0.0.jar "$@"
else
    echo "JAR not found, running with Maven..."
    mvn exec:java -Dexec.args="$*"
fi
