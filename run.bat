@echo off
REM Enhanced FireCrawl Scraper - Windows Run Script

echo Starting Enhanced FireCrawl Scraper...

REM Check if JAR exists
if exist "target\enhanced-firecrawl-scraper-2.0.0.jar" (
    echo Running from JAR file...
    java -jar target\enhanced-firecrawl-scraper-2.0.0.jar %*
) else (
    echo JAR not found, running with Maven...
    mvn exec:java -Dexec.args="%*"
)

pause
