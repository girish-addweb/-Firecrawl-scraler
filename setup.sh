#!/bin/bash
# Enhanced FireCrawl Scraper - Unix/Linux/macOS Setup Script

echo "============================================================"
echo "   Enhanced FireCrawl Scraper v2.0 - Setup"
echo "============================================================"

# Check Java version
echo "Checking Java version..."
if ! java -version &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install Java 11 or higher:"
    echo "  - Ubuntu/Debian: sudo apt install openjdk-11-jdk"
    echo "  - CentOS/RHEL: sudo yum install java-11-openjdk-devel"
    echo "  - macOS: brew install openjdk@11"
    echo "  - Or download from: https://openjdk.org/"
    exit 1
fi

# Check Maven
echo "Checking Maven..."
if ! mvn -version &> /dev/null; then
    echo "ERROR: Maven is not installed or not in PATH"
    echo "Please install Maven:"
    echo "  - Ubuntu/Debian: sudo apt install maven"
    echo "  - CentOS/RHEL: sudo yum install maven"
    echo "  - macOS: brew install maven"
    echo "  - Or download from: https://maven.apache.org/install.html"
    exit 1
fi

# Build the project
echo "Building Enhanced FireCrawl Scraper..."
mvn clean install
if [ $? -ne 0 ]; then
    echo "ERROR: Build failed. Please check the error messages above."
    exit 1
fi

echo ""
echo "============================================================"
echo "   Setup completed successfully!"
echo "============================================================"
echo ""
echo "Quick start examples:"
echo ""
echo "Interactive mode:"
echo "  ./run.sh"
echo ""
echo "Command line examples:"
echo "  ./run.sh --url https://example.com --depth 2"
echo "  ./run.sh --csv sample-input/sample_urls.csv"
echo "  ./run.sh --sitemap https://example.com/sitemap.xml"
echo ""
echo "For help:"
echo "  ./run.sh --help"
echo ""

# Make run script executable
chmod +x run.sh

echo "Setup complete! Use ./run.sh to start the scraper."
