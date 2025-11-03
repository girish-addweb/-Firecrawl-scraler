@echo off
REM Enhanced FireCrawl Scraper - Windows Setup Script

echo ============================================================
echo    Enhanced FireCrawl Scraper v2.0 - Setup
echo ============================================================

REM Check Java version
echo Checking Java version...
java -version
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 11 or higher from:
    echo   - Oracle JDK: https://www.oracle.com/java/technologies/downloads/
    echo   - OpenJDK: https://openjdk.org/
    echo   - Microsoft OpenJDK: https://docs.microsoft.com/en-us/java/openjdk/
    pause
    exit /b 1
)

REM Check Maven
echo Checking Maven...
call mvn -version
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven from: https://maven.apache.org/install.html
    echo Or use the Maven wrapper: mvnw.cmd instead of mvn
    pause
    exit /b 1
)

REM Build the project
echo Building Enhanced FireCrawl Scraper...
call mvn clean install
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Build failed. Please check the error messages above.
    pause
    exit /b 1
)

echo.
echo ============================================================
echo    Setup completed successfully!
echo ============================================================
echo.
echo Quick start examples:
echo.
echo Interactive mode:
echo   run.bat
echo.
echo Command line examples:
echo   run.bat --url https://example.com --depth 2
echo   run.bat --csv sample-input\sample_urls.csv
echo   run.bat --sitemap https://example.com/sitemap.xml
echo.
echo For help:
echo   run.bat --help
echo.

pause
