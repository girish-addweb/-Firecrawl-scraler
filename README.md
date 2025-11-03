# 🔥 Enhanced FireCrawl Scraper v2.0

**The most advanced web scraping automation with complete Firecrawl feature parity and beyond!**

## ✨ NEW ENHANCED FEATURES

### 🌐 **Proxy Support**
- HTTP/HTTPS/SOCKS5 proxy support
- Proxy authentication (username/password)
- Automatic proxy rotation (future enhancement)

### 🤖 **User Agent Rotation**
- Built-in collection of real browser user agents
- Automatic rotation for better anonymity
- Custom user agent support

### 🛡️ **Anti-Detection Technology**
- Disable WebDriver detection flags
- Mock browser properties (chrome, plugins, permissions)
- Random delays between requests
- Stealth browsing configurations

### 📋 **Multiple Input Sources**
- **CSV Files** - Load URLs from spreadsheets
- **XML Files** - Structured URL lists
- **Sitemap URLs** - Crawl from sitemaps (including sitemap indexes)
- **Text Files** - Simple URL lists
- **Single URLs** - Traditional single URL input

### 🌊 **Advanced Crawler Modes**
- **Single Page** - Crawl only specified URLs
- **Entire Site** - Start from homepage, crawl all internal links
- **Custom URLs** - Crawl specified URLs plus their direct links

### 📊 **Comprehensive Reporting**
- **HTML Reports** - Rich, interactive web reports with charts
- **Markdown Reports** - Clean documentation format
- **JSON Reports** - Structured data for processing
- **Success/Failure Analysis** - Detailed error categorization
- **Performance Metrics** - Response times, content analysis

### 🔧 **Command Line Interface**
- Full CLI support for automation
- Batch processing capabilities
- Integration with CI/CD pipelines

## 🚀 Quick Start

### Interactive Mode (Recommended for First Time)
```bash
# Extract and setup
unzip enhanced-firecrawl-scraper.zip
cd enhanced-firecrawl-scraper

# Build the project
mvn clean install

# Run interactive mode
mvn exec:java
# OR
java -jar target/enhanced-firecrawl-scraper-2.0.0.jar
```

### Command Line Mode
```bash
# Basic crawl
java -jar enhanced-firecrawl-scraper-2.0.0.jar --url https://example.com --depth 2

# Entire site crawl with proxy
java -jar enhanced-firecrawl-scraper-2.0.0.jar \
  --url https://docs.example.com \
  --entire-site \
  --proxy http://127.0.0.1:8080 \
  --depth 3 \
  --output my-crawl

# CSV input crawl
java -jar enhanced-firecrawl-scraper-2.0.0.jar \
  --csv sample-input/sample_urls.csv \
  --output csv-results

# Sitemap crawl
java -jar enhanced-firecrawl-scraper-2.0.0.jar \
  --sitemap https://example.com/sitemap.xml \
  --headless
```

## 📋 Interactive Mode Questions

When you run the scraper interactively, it will ask:

### 📥 **Input Configuration**
1. **Input Source**: Single URL, CSV, XML, Sitemap, or URL list
2. **File Path**: For file-based inputs (with sample file creation)
3. **Crawler Mode**: Single page, entire site, or custom URLs

### 🔧 **Enhancement Options**
4. **Proxy Server**: HTTP/SOCKS5 proxy configuration
5. **User Agent Rotation**: Enable/disable for better anonymity
6. **Anti-Detection**: Enable stealth browsing features
7. **Random Delays**: Variable delays between requests

### 🌊 **Crawling Options**
8. **Max Depth**: How deep to crawl (0-10)
9. **Page Limit**: Maximum pages to crawl
10. **Internal Links Only**: Stay within same domain
11. **Ignore Duplicates**: Skip already crawled URLs

### 🌐 **Browser Settings**
12. **Headless Mode**: Run with/without visible browser
13. **Screenshots**: Save page screenshots
14. **Raw HTML**: Save original HTML files
15. **Robots.txt**: Respect website rules

### 📁 **Output Configuration**
16. **Output Directory**: Where to save results
17. **Content Formats**: Markdown, HTML, Text, JSON
18. **Report Format**: HTML, Markdown, or JSON reports

### 🎯 **Advanced Filtering**
19. **Include Patterns**: Regex patterns for URLs to include
20. **Exclude Patterns**: Regex patterns for URLs to exclude
21. **Browser Actions**: Click buttons, scroll, wait, execute JavaScript

## 📁 Output Files Generated

After crawling, you'll get:

```
output/
├── crawl_results.csv              # Enhanced CSV with all data
├── sitemap.xml                   # XML sitemap of discovered URLs
├── crawl_report.html             # Rich interactive report
├── crawl_summary.md              # Markdown summary
├── page_001_example_com.md       # Individual page content
├── page_002_about.md             # Each page in chosen format(s)
├── page_003_contact.json         
├── screenshot_001_example_com.png # Screenshots (if enabled)
├── screenshot_002_about.png
├── raw_html_001_example_com.html  # Raw HTML (if enabled)
└── enhanced-firecrawl-scraper.log # Detailed execution log
```

## 🎯 Use Cases & Examples

### 1. **Documentation Scraping**
```bash
# Interactive setup
Input Source: Single URL
URL: https://docs.example.com
Crawler Mode: Entire Site
Max Depth: 3
Internal Links Only: Yes
Include Patterns: ^/docs/.*$
Output Formats: Markdown, HTML
```

### 2. **E-commerce Product Scraping**
```bash
# Command line
java -jar enhanced-firecrawl-scraper-2.0.0.jar \
  --url https://shop.example.com \
  --entire-site \
  --proxy http://rotating-proxy.com:8080 \
  --depth 2 \
  --output products-crawl
```

### 3. **Bulk URL Processing**
```bash
# CSV input with 1000 URLs
Input Source: CSV File
CSV File: my_urls.csv
Crawler Mode: Single Page
Proxy: http://127.0.0.1:8080
User Agent Rotation: Yes
Screenshots: Yes
```

### 4. **News Site Monitoring**
```bash
# Sitemap-based crawl
java -jar enhanced-firecrawl-scraper-2.0.0.jar \
  --sitemap https://news.example.com/sitemap.xml \
  --output daily-news \
  --headless
```

## ⚙️ Configuration Options

### Proxy Configuration
- **Format**: `http://host:port`, `socks5://host:port`
- **Authentication**: `http://user:pass@host:port`
- **Examples**: 
  - `http://127.0.0.1:8080`
  - `socks5://proxy.example.com:1080`

### User Agent Options
- **Built-in agents**: Chrome, Firefox, Safari on Windows/Mac/Linux
- **Rotation**: Automatic selection from pool
- **Custom**: Specify your own user agent string

### Anti-Detection Features
- Disable automation flags
- Mock browser properties
- Random request timing
- Stealth browser configuration

### Input File Formats

#### CSV Format
```csv
URL,Title,Description
https://example.com,Example,Test site
https://another.com,Another,Another site
```

#### XML Format
```xml
<?xml version="1.0" encoding="UTF-8"?>
<urls>
    <url>https://example.com</url>
    <url>https://another.com</url>
</urls>
```

#### Text Format
```
https://example.com
https://another.com
```

## 🔧 Advanced Features

### Browser Actions
Execute custom actions on each page:
- **Wait**: Pause for specified milliseconds
- **Click**: Click elements by CSS selector
- **Scroll**: Scroll up/down to load content
- **JavaScript**: Execute custom JavaScript code

### URL Filtering
- **Include Patterns**: `^/blog/.*$`, `^/docs/.*$`
- **Exclude Patterns**: `^/admin/.*$`, `^/private/.*$`
- **Internal Only**: Limit to same domain
- **Duplicate Detection**: Skip already crawled URLs

### Error Handling
Comprehensive error categorization:
- **TIMEOUT** - Page load timeout
- **NOT_FOUND** - 404 errors
- **FORBIDDEN** - 403 access denied
- **SERVER_ERROR** - 5xx server errors
- **SSL_ERROR** - Certificate issues
- **PROXY_ERROR** - Proxy connection failed

## 📊 Performance Optimization

### Speed Settings
- **Delay**: 0.5s (fast) to 5s+ (respectful)
- **Random Delays**: 0.5s to 2s variation
- **Concurrency**: Single-threaded for stability
- **Timeouts**: 30s page load, 10s element wait

### Resource Management
- **Memory**: Efficient content processing
- **Storage**: Configurable output directory
- **Logging**: Rotating log files with size limits

## 🛡️ Security & Ethics

### Respectful Crawling
- **Robots.txt**: Automatic compliance checking
- **Rate Limiting**: Configurable delays between requests
- **User Agent**: Proper identification
- **Error Handling**: Graceful failure recovery

### Privacy Features
- **Local Processing**: All data stays on your machine
- **Proxy Support**: Hide your IP address
- **User Agent Rotation**: Improve anonymity
- **Anti-Detection**: Reduce blocking risk

## 🔍 Troubleshooting

### Common Issues

#### Chrome Driver Issues
```bash
# The scraper automatically downloads ChromeDriver
# If issues occur, try:
# 1. Update Chrome to latest version
# 2. Clear WebDriverManager cache
rm -rf ~/.cache/selenium/
```

#### Proxy Connection Failed
```bash
# Check proxy format and connectivity
curl --proxy http://127.0.0.1:8080 https://httpbin.org/ip

# For authenticated proxies
curl --proxy http://user:pass@proxy.com:8080 https://httpbin.org/ip
```

#### Memory Issues with Large Crawls
```bash
# Increase JVM memory
java -Xmx4g -jar enhanced-firecrawl-scraper-2.0.0.jar --url https://example.com
```

#### Anti-Bot Detection
```bash
# Enable all anti-detection features
Anti-Detection: Yes
User Agent Rotation: Yes
Random Delays: Yes
Proxy: [your-proxy]
```

### Getting Help

1. **Check Logs**: `enhanced-firecrawl-scraper.log`
2. **Enable Debug**: Set log level to DEBUG in logback.xml
3. **Test Setup**: Try with `https://httpbin.org/html`
4. **Sample Files**: Use provided sample inputs for testing

## 📈 Performance Benchmarks

### Typical Performance
- **Small Site** (10-50 pages): 1-5 minutes
- **Medium Site** (100-500 pages): 10-30 minutes  
- **Large Site** (1000+ pages): 1-3 hours
- **CSV Input** (100 URLs): 5-15 minutes

### Factors Affecting Speed
- **Delay Settings**: Major impact on total time
- **Page Complexity**: JavaScript-heavy pages slower
- **Network Speed**: Proxy adds latency
- **Content Size**: Large pages take longer

## 🔄 Comparison with Original Firecrawl

| Feature | Enhanced Scraper | Original Firecrawl |
|---------|------------------|-------------------|
| **Proxy Support** | ✅ HTTP/SOCKS5 | ✅ Built-in |
| **Anti-Detection** | ✅ Multiple techniques | ✅ Enterprise-grade |
| **Input Sources** | ✅ CSV/XML/Sitemap/URLs | ✅ API-based |
| **Entire Site Crawl** | ✅ Recursive crawling | ✅ Full site mapping |
| **User Agent Rotation** | ✅ Built-in collection | ✅ Advanced rotation |
| **Reporting** | ✅ HTML/MD/JSON | ✅ API responses |
| **Local Processing** | ✅ Complete privacy | ❌ Cloud-based |
| **Cost** | ✅ Free | ❌ Subscription |
| **Customization** | ✅ Full source control | ❌ API limitations |
| **Scale** | ⚠️ Local machine limits | ✅ Enterprise scale |
| **Maintenance** | ⚠️ Self-maintained | ✅ Provider managed |

## 🛠️ Development & Customization

### Building from Source
```bash
git clone [your-repo]
cd enhanced-firecrawl-scraper
mvn clean install
```

### Adding Custom Features
- **New Input Types**: Extend `UrlInputService`
- **Custom Actions**: Add to `BrowserAction` enum
- **Report Formats**: Extend `ReportService`
- **Anti-Detection**: Modify `EnhancedWebCrawler.applyAntiDetectionScripts()`

### Testing
```bash
# Run all tests
mvn test

# Run with sample data
java -jar target/enhanced-firecrawl-scraper-2.0.0.jar --csv sample-input/sample_urls.csv
```

## 📝 License

MIT License - Use freely for personal and commercial projects.

## 🎉 Ready to Use!

1. **Extract the ZIP file**
2. **Run `mvn clean install`**
3. **Execute the JAR file**
4. **Follow the interactive prompts**
5. **Get comprehensive crawl results**

**This enhanced scraper provides enterprise-grade web crawling with complete control and privacy!** 🚀
