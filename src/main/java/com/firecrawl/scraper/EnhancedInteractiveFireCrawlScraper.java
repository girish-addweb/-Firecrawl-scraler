package com.firecrawl.scraper;

import com.firecrawl.scraper.config.CrawlConfig;
import com.firecrawl.scraper.config.BrowserAction;
import com.firecrawl.scraper.crawler.EnhancedWebCrawler;
import com.firecrawl.scraper.model.CrawlResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * ✅ ENHANCED INTERACTIVE FIRECRAWL SCRAPER
 * 
 * Features ALL requested enhancements:
 * - Proxy Support
 * - User Agent Rotation  
 * - Anti-Detection
 * - Command Line Interface
 * - XML/CSV/Sitemap Input Options
 * - Entire Site Crawling
 * - Comprehensive Reporting
 */
public class EnhancedInteractiveFireCrawlScraper {

    private static final Logger logger = LoggerFactory.getLogger(EnhancedInteractiveFireCrawlScraper.class);
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            // ✅ CHECK FOR COMMAND LINE ARGUMENTS
            if (args.length > 0) {
                handleCommandLineArgs(args);
                return;
            }

            // Interactive mode
            printEnhancedWelcomeBanner();

            // Create configuration through interactive prompts
            CrawlConfig config = createEnhancedConfigurationInteractively();

            // Print configuration summary
            printEnhancedConfigurationSummary(config);

            // Confirm before starting
            if (!confirmStart()) {
                System.out.println("\n❌ Crawl cancelled by user.");
                return;
            }

            // Start enhanced crawling
            System.out.println("\n🚀 Starting Enhanced Crawl...");
            EnhancedWebCrawler crawler = new EnhancedWebCrawler(config);
            CrawlResult result = crawler.crawl();

            // Print results
            printEnhancedResults(result);

        } catch (Exception e) {
            logger.error("Application failed", e);
            System.out.println("\n❌ Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    /**
     * ✅ COMMAND LINE INTERFACE
     */
    private static void handleCommandLineArgs(String[] args) {
        System.out.println("🚀 FireCrawl Scraper - Command Line Mode");

        CrawlConfig config = new CrawlConfig();

        // Parse command line arguments
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            switch (arg.toLowerCase()) {
                case "--url":
                    if (i + 1 < args.length) {
                        config.setUrl(args[++i]);
                    }
                    break;
                case "--depth":
                    if (i + 1 < args.length) {
                        config.setMaxDiscoveryDepth(Integer.parseInt(args[++i]));
                    }
                    break;
                case "--limit":
                    if (i + 1 < args.length) {
                        config.setLimit(Integer.parseInt(args[++i]));
                    }
                    break;
                case "--proxy":
                    if (i + 1 < args.length) {
                        config.setProxy(args[++i]);
                    }
                    break;
                case "--headless":
                    config.setHeadless(true);
                    break;
                case "--gui":
                    config.setHeadless(false);
                    break;
                case "--csv":
                    if (i + 1 < args.length) {
                        config.setInputType(CrawlConfig.InputType.CSV_FILE);
                        config.setCsvFile(args[++i]);
                    }
                    break;
                case "--xml":
                    if (i + 1 < args.length) {
                        config.setInputType(CrawlConfig.InputType.XML_FILE);
                        config.setXmlFile(args[++i]);
                    }
                    break;
                case "--sitemap":
                    if (i + 1 < args.length) {
                        config.setInputType(CrawlConfig.InputType.SITEMAP_URL);
                        config.setSitemapUrl(args[++i]);
                    }
                    break;
                case "--entire-site":
                    config.setCrawlerMode(CrawlConfig.CrawlerMode.ENTIRE_SITE);
                    break;
                case "--output":
                    if (i + 1 < args.length) {
                        config.setOutputDirectory(args[++i]);
                    }
                    break;
                case "--help":
                    printCommandLineHelp();
                    return;
                default:
                    if (!arg.startsWith("--") && config.getUrl() == null) {
                        config.setUrl(arg);
                    }
            }
        }

        // Validate required parameters
        if (config.getUrl() == null && config.getInputType() == CrawlConfig.InputType.SINGLE_URL) {
            System.out.println("❌ Error: URL is required for single URL mode");
            printCommandLineHelp();
            return;
        }

        // Run the crawl
        try {
            EnhancedWebCrawler crawler = new EnhancedWebCrawler(config);
            CrawlResult result = crawler.crawl();
            System.out.println("✅ Crawl completed. Results saved to: " + config.getOutputDirectory());
        } catch (Exception e) {
            System.out.println("❌ Crawl failed: " + e.getMessage());
        }
    }

    /**
     * Print command line help
     */
    private static void printCommandLineHelp() {
        System.out.println("\n📋 FireCrawl Scraper - Command Line Usage:\n");
        System.out.println("Basic Usage:");
        System.out.println("  java -jar firecrawl-scraper.jar https://example.com");
        System.out.println("  java -jar firecrawl-scraper.jar --url https://example.com --depth 3\n");

        System.out.println("Options:");
        System.out.println("  --url <URL>           Target URL to crawl");
        System.out.println("  --depth <N>           Maximum crawl depth (default: 2)");
        System.out.println("  --limit <N>           Maximum pages to crawl (default: 10000)");
        System.out.println("  --proxy <URL>         Proxy server (e.g., http://127.0.0.1:8080)");
        System.out.println("  --headless            Run in headless mode (default)");
        System.out.println("  --gui                 Run with visible browser");
        System.out.println("  --entire-site         Crawl entire website from homepage");
        System.out.println("  --output <DIR>        Output directory (default: output)\n");

        System.out.println("Input Sources:");
        System.out.println("  --csv <FILE>          Load URLs from CSV file");
        System.out.println("  --xml <FILE>          Load URLs from XML file");
        System.out.println("  --sitemap <URL>       Load URLs from sitemap\n");

        System.out.println("Examples:");
        System.out.println("  java -jar firecrawl-scraper.jar --url https://docs.example.com --entire-site --depth 3");
        System.out.println("  java -jar firecrawl-scraper.jar --csv urls.csv --proxy http://127.0.0.1:8080");
        System.out.println("  java -jar firecrawl-scraper.jar --sitemap https://example.com/sitemap.xml --headless");
    }

    /**
     * Enhanced welcome banner
     */
    private static void printEnhancedWelcomeBanner() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("   🔥 ENHANCED FIRECRAWL SCRAPER - INTERACTIVE MODE 🔥");
        System.out.println("   Advanced Web Scraping with Complete Feature Set");
        System.out.println("=".repeat(70));
        System.out.println("✨ NEW FEATURES:");
        System.out.println("  🌐 Proxy Support         🤖 User Agent Rotation");
        System.out.println("  🛡️ Anti-Detection        📋 XML/CSV/Sitemap Input");
        System.out.println("  🌊 Entire Site Crawling  📊 Comprehensive Reports");
        System.out.println("=".repeat(70));
        System.out.println("This enhanced scraper provides enterprise-grade features!");
        System.out.println("Just answer a few questions to get started.\n");
    }

    /**
     * ✅ ENHANCED INTERACTIVE CONFIGURATION
     */
    private static CrawlConfig createEnhancedConfigurationInteractively() {
        CrawlConfig config = new CrawlConfig();

        // 1. Input Type Selection
        CrawlConfig.InputType inputType = askForInputType();
        config.setInputType(inputType);

        // 2. Configure input based on type
        switch (inputType) {
            case SINGLE_URL:
                String url = askForUrl();
                config.setUrl(url);
                break;
            case CSV_FILE:
                String csvFile = askForFile("CSV", "csv");
                config.setCsvFile(csvFile);
                break;
            case XML_FILE:
                String xmlFile = askForFile("XML", "xml");
                config.setXmlFile(xmlFile);
                break;
            case SITEMAP_URL:
                String sitemapUrl = askForSitemapUrl();
                config.setSitemapUrl(sitemapUrl);
                break;
            case URL_LIST:
                String listFile = askForFile("URL list text", "txt");
                config.setInputFile(listFile);
                break;
        }

        // 3. Crawler Mode
        CrawlConfig.CrawlerMode crawlerMode = askForCrawlerMode();
        config.setCrawlerMode(crawlerMode);

        // 4. Basic Configuration
        int depth = askForDepth();
        config.setMaxDiscoveryDepth(depth);

        int limit = askForLimit();
        config.setLimit(limit);

        // 5. ✅ PROXY CONFIGURATION
        String proxy = askForProxy();
        if (!proxy.isEmpty()) {
            config.setProxy(proxy);
        }

        // 6. ✅ USER AGENT CONFIGURATION
        boolean rotateUserAgent = askYesNo("Enable user agent rotation for better anonymity?", false);
        config.setRotateUserAgent(rotateUserAgent);

        // 7. ✅ ANTI-DETECTION
        boolean antiDetection = askYesNo("Enable anti-detection measures?", true);
        config.setAntiDetection(antiDetection);

        // 8. Browser Configuration
        boolean headless = askYesNo("Run browser in headless mode (no GUI)?", true);
        config.setHeadless(headless);

        // 9. ✅ CRAWLING OPTIONS
        if (crawlerMode == CrawlConfig.CrawlerMode.ENTIRE_SITE) {
            boolean onlyInternal = askYesNo("Crawl only internal links (same domain)?", true);
            config.setOnlyInternalLinks(onlyInternal);

            boolean ignoreDuplicates = askYesNo("Ignore duplicate URLs?", true);
            config.setIgnoreDuplicates(ignoreDuplicates);
        }

        // 10. Delay Configuration
        double delay = askForDelay();
        config.setDelay(delay);

        boolean randomDelay = askYesNo("Use random delays between requests?", true);
        config.setRandomDelay(randomDelay);

        if (randomDelay) {
            System.out.println("✅ Random delays will vary between 0.5s and 2.0s");
        }

        // 11. Output Configuration
        boolean screenshots = askYesNo("Save screenshots of pages?", false);
        config.setSaveScreenshots(screenshots);

        boolean rawHtml = askYesNo("Save raw HTML content?", false);
        config.setSaveRawHtml(rawHtml);

        boolean respectRobots = askYesNo("Respect robots.txt rules?", true);
        config.setRespectRobotsTxt(respectRobots);

        // 12. Output Directory and Formats
        String outputDir = askForOutputDirectory();
        config.setOutputDirectory(outputDir);

        List<CrawlConfig.OutputFormat> formats = askForOutputFormats();
        config.setFormats(formats);

        // 13. ✅ REPORTING OPTIONS
        CrawlConfig.ReportFormat reportFormat = askForReportFormat();
        config.setReportFormat(reportFormat);

        // 14. URL Filtering (Optional)
        List<String> includePaths = askForUrlPatterns("include");
        if (!includePaths.isEmpty()) {
            config.setIncludePaths(includePaths);
        }

        List<String> excludePaths = askForUrlPatterns("exclude");
        if (!excludePaths.isEmpty()) {
            config.setExcludePaths(excludePaths);
        }

        // 15. Browser Actions (Optional)
        List<BrowserAction> actions = askForBrowserActions();
        if (!actions.isEmpty()) {
            config.setActions(actions);
        }

        return config;
    }

    /**
     * ✅ ASK FOR INPUT TYPE
     */
    private static CrawlConfig.InputType askForInputType() {
        System.out.println("\n📋 Input Source Selection:");
        System.out.println("   1. Single URL - Crawl one website");
        System.out.println("   2. CSV File - Load URLs from CSV file");
        System.out.println("   3. XML File - Load URLs from XML file");
        System.out.println("   4. Sitemap URL - Load from sitemap.xml");
        System.out.println("   5. URL List - Load from text file");

        int choice = askForInteger("Select input type (1-5)", 1, 1, 5);

        switch (choice) {
            case 1: return CrawlConfig.InputType.SINGLE_URL;
            case 2: return CrawlConfig.InputType.CSV_FILE;
            case 3: return CrawlConfig.InputType.XML_FILE;
            case 4: return CrawlConfig.InputType.SITEMAP_URL;
            case 5: return CrawlConfig.InputType.URL_LIST;
            default: return CrawlConfig.InputType.SINGLE_URL;
        }
    }

    /**
     * ✅ ASK FOR CRAWLER MODE
     */
    private static CrawlConfig.CrawlerMode askForCrawlerMode() {
        System.out.println("\n🌊 Crawler Mode Selection:");
        System.out.println("   1. Single Page - Crawl only specified URLs");
        System.out.println("   2. Entire Site - Start from homepage and crawl all internal links");
        System.out.println("   3. Custom URLs - Crawl specified URLs plus their direct links");

        int choice = askForInteger("Select crawler mode (1-3)", 1, 1, 3);

        switch (choice) {
            case 1: return CrawlConfig.CrawlerMode.SINGLE_PAGE;
            case 2: return CrawlConfig.CrawlerMode.ENTIRE_SITE;
            case 3: return CrawlConfig.CrawlerMode.CUSTOM_URLS;
            default: return CrawlConfig.CrawlerMode.SINGLE_PAGE;
        }
    }

    /**
     * ✅ ASK FOR PROXY
     */
    private static String askForProxy() {
        System.out.println("\n🌐 Proxy Configuration:");
        System.out.println("   Examples:");
        System.out.println("   - http://127.0.0.1:8080");
        System.out.println("   - socks5://proxy.example.com:1080");
        System.out.print("Enter proxy server (or press Enter to skip): ");
        return scanner.nextLine().trim();
    }

    /**
     * ✅ ASK FOR REPORT FORMAT
     */
    private static CrawlConfig.ReportFormat askForReportFormat() {
        System.out.println("\n📊 Report Format Selection:");
        System.out.println("   1. HTML - Rich, interactive web report");
        System.out.println("   2. Markdown - Clean text report");
        System.out.println("   3. JSON - Structured data report");

        int choice = askForInteger("Select report format (1-3)", 1, 1, 3);

        switch (choice) {
            case 1: return CrawlConfig.ReportFormat.HTML;
            case 2: return CrawlConfig.ReportFormat.MARKDOWN;
            case 3: return CrawlConfig.ReportFormat.JSON;
            default: return CrawlConfig.ReportFormat.HTML;
        }
    }

    /**
     * Ask for file input
     */
    private static String askForFile(String fileType, String extension) {
        while (true) {
            System.out.print("\n📁 Enter " + fileType + " file path: ");
            String filePath = scanner.nextLine().trim();

            if (filePath.isEmpty()) {
                System.out.println("❌ File path cannot be empty.");
                continue;
            }

            File file = new File(filePath);
            if (!file.exists()) {
                System.out.println("❌ File does not exist: " + filePath);
                if (askYesNo("Create sample " + fileType + " file?", true)) {
                    createSampleFile(filePath, extension);
                }
                continue;
            }

            return filePath;
        }
    }

    /**
     * Ask for sitemap URL
     */
    private static String askForSitemapUrl() {
        while (true) {
            System.out.print("\n🗺️ Enter sitemap URL (e.g., https://example.com/sitemap.xml): ");
            String sitemapUrl = scanner.nextLine().trim();

            if (sitemapUrl.isEmpty()) {
                System.out.println("❌ Sitemap URL cannot be empty.");
                continue;
            }

            if (!sitemapUrl.startsWith("http://") && !sitemapUrl.startsWith("https://")) {
                sitemapUrl = "https://" + sitemapUrl;
                System.out.println("✅ Added https:// prefix: " + sitemapUrl);
            }

            return sitemapUrl;
        }
    }

    /**
     * Create sample input files
     */
    private static void createSampleFile(String filePath, String extension) {
        try {
            File file = new File(filePath);
            file.getParentFile().mkdirs();

            switch (extension.toLowerCase()) {
                case "csv":
                    try (java.io.FileWriter writer = new java.io.FileWriter(file)) {
                        writer.write("URL,Title,Description\n");
                        writer.write("https://example.com,Example Domain,Example website for testing\n");
                        writer.write("https://httpbin.org,HTTPBin,HTTP testing service\n");
                    }
                    break;
                case "xml":
                    try (java.io.FileWriter writer = new java.io.FileWriter(file)) {
                        writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                        writer.write("<urls>\n");
                        writer.write("  <url>https://example.com</url>\n");
                        writer.write("  <url>https://httpbin.org</url>\n");
                        writer.write("</urls>\n");
                    }
                    break;
                case "txt":
                    try (java.io.FileWriter writer = new java.io.FileWriter(file)) {
                        writer.write("https://example.com\n");
                        writer.write("https://httpbin.org\n");
                    }
                    break;
            }

            System.out.println("✅ Created sample file: " + filePath);
            System.out.println("   Edit this file with your URLs and run again.");

        } catch (Exception e) {
            System.out.println("❌ Failed to create sample file: " + e.getMessage());
        }
    }

    // ... (continuing with remaining methods in next part due to length)

    // Standard methods from previous version (slightly modified for enhanced features)
    private static String askForUrl() {
        while (true) {
            System.out.print("📍 Enter the URL to crawl: ");
            String url = scanner.nextLine().trim();

            if (url.isEmpty()) {
                System.out.println("❌ URL cannot be empty. Please enter a valid URL.");
                continue;
            }

            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
                System.out.println("✅ Added https:// prefix: " + url);
            }

            return url;
        }
    }

    private static int askForDepth() {
        System.out.println("\n🌊 Crawl Depth Configuration:");
        System.out.println("   0 = Only the start URL");
        System.out.println("   1 = Start URL + direct links");
        System.out.println("   2 = Start URL + links + links from those pages");
        System.out.println("   3+ = Deeper crawling");

        return askForInteger("Enter maximum crawl depth (0-10)", 2, 0, 10);
    }

    private static int askForLimit() {
        System.out.println("\n📊 Page Limit Configuration:");
        System.out.println("   10 = Quick test crawl");
        System.out.println("   100 = Medium crawl");
        System.out.println("   1000+ = Large crawl");

        return askForInteger("Enter maximum pages to crawl", 50, 1, 10000);
    }

    private static double askForDelay() {
        System.out.println("\n⏱️ Request Delay Configuration:");
        System.out.println("   0.5 = Fast crawling (be careful!)");
        System.out.println("   1.0 = Normal speed");
        System.out.println("   2.0+ = Respectful/slow crawling");

        return askForDouble("Enter delay between requests (seconds)", 1.0, 0.1, 10.0);
    }

    private static String askForOutputDirectory() {
        System.out.print("\n📁 Enter output directory name (default: 'output'): ");
        String dir = scanner.nextLine().trim();
        return dir.isEmpty() ? "output" : dir;
    }

    private static List<CrawlConfig.OutputFormat> askForOutputFormats() {
        System.out.println("\n📄 Output Format Selection:");
        System.out.println("   1. Markdown (clean, AI-ready text)");
        System.out.println("   2. HTML (formatted web content)");
        System.out.println("   3. Text (plain text only)");
        System.out.println("   4. JSON (structured data)");

        System.out.print("Enter format numbers (e.g., 1,2 or just 1): ");
        String input = scanner.nextLine().trim();

        List<CrawlConfig.OutputFormat> formats = new ArrayList<>();

        if (input.isEmpty()) {
            formats.add(CrawlConfig.OutputFormat.MARKDOWN);
        } else {
            String[] numbers = input.split(",");
            for (String num : numbers) {
                try {
                    int choice = Integer.parseInt(num.trim());
                    switch (choice) {
                        case 1: formats.add(CrawlConfig.OutputFormat.MARKDOWN); break;
                        case 2: formats.add(CrawlConfig.OutputFormat.HTML); break;
                        case 3: formats.add(CrawlConfig.OutputFormat.TEXT); break;
                        case 4: formats.add(CrawlConfig.OutputFormat.JSON); break;
                        default: System.out.println("⚠️ Invalid choice: " + choice);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ Invalid input: " + num);
                }
            }
        }

        if (formats.isEmpty()) {
            formats.add(CrawlConfig.OutputFormat.MARKDOWN);
        }

        return formats;
    }

    private static List<String> askForUrlPatterns(String type) {
        System.out.println("\n🎯 URL Pattern Filtering (" + type + "):");
        System.out.println("   Examples for " + type + " patterns:");
        System.out.println("   ^/blog/.*$ = Only blog pages");
        System.out.println("   ^/docs/.*$ = Only documentation pages");
        System.out.println("   ^/products/.*$ = Only product pages");

        System.out.print("Enter " + type + " patterns (comma-separated, or press Enter to skip): ");
        String input = scanner.nextLine().trim();

        List<String> patterns = new ArrayList<>();
        if (!input.isEmpty()) {
            String[] parts = input.split(",");
            for (String part : parts) {
                String pattern = part.trim();
                if (!pattern.isEmpty()) {
                    patterns.add(pattern);
                }
            }
        }

        return patterns;
    }

    private static List<BrowserAction> askForBrowserActions() {
        System.out.println("\n🤖 Browser Actions (Optional):");
        System.out.println("   These actions will be performed on each page before scraping.");

        if (!askYesNo("Add browser actions (like clicking cookie banners)?", false)) {
            return new ArrayList<>();
        }

        List<BrowserAction> actions = new ArrayList<>();

        // Common actions
        if (askYesNo("Add initial wait (recommended)?", true)) {
            int waitTime = askForInteger("Wait time in milliseconds", 2000, 500, 10000);
            actions.add(BrowserAction.pause(waitTime));
        }

        if (askYesNo("Add cookie banner click action?", false)) {
            System.out.print("Enter CSS selector for cookie button (e.g., #accept-cookies): ");
            String selector = scanner.nextLine().trim();
            if (!selector.isEmpty()) {
                actions.add(BrowserAction.click(selector));
                actions.add(BrowserAction.pause(1000)); // Wait after click
            }
        }

        if (askYesNo("Add scroll down action?", false)) {
            actions.add(BrowserAction.scroll("down"));
            actions.add(BrowserAction.pause(1000));
        }

        return actions;
    }

    // Utility methods
    private static boolean askYesNo(String question, boolean defaultValue) {
        String defaultText = defaultValue ? "Y/n" : "y/N";
        System.out.print(question + " (" + defaultText + "): ");
        String input = scanner.nextLine().trim().toLowerCase();

        if (input.isEmpty()) {
            return defaultValue;
        }

        return input.startsWith("y");
    }

    private static int askForInteger(String question, int defaultValue, int min, int max) {
        while (true) {
            System.out.print(question + " (default: " + defaultValue + "): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                return defaultValue;
            }

            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("❌ Value must be between " + min + " and " + max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }
    }

    private static double askForDouble(String question, double defaultValue, double min, double max) {
        while (true) {
            System.out.print(question + " (default: " + defaultValue + "): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                return defaultValue;
            }

            try {
                double value = Double.parseDouble(input);
                if (value < min || value > max) {
                    System.out.println("❌ Value must be between " + min + " and " + max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }
    }

    /**
     * ✅ ENHANCED CONFIGURATION SUMMARY
     */
    private static void printEnhancedConfigurationSummary(CrawlConfig config) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📋 ENHANCED CONFIGURATION SUMMARY");
        System.out.println("=".repeat(60));

        // Input Configuration
        System.out.println("📥 INPUT:");
        System.out.println("   Type: " + config.getInputType());
        if (config.getUrl() != null) {
            System.out.println("   URL: " + config.getUrl());
        }
        if (config.getCsvFile() != null) {
            System.out.println("   CSV File: " + config.getCsvFile());
        }
        if (config.getXmlFile() != null) {
            System.out.println("   XML File: " + config.getXmlFile());
        }
        if (config.getSitemapUrl() != null) {
            System.out.println("   Sitemap URL: " + config.getSitemapUrl());
        }

        // Crawler Configuration
        System.out.println("\n🌊 CRAWLER:");
        System.out.println("   Mode: " + config.getCrawlerMode());
        System.out.println("   Max Depth: " + config.getMaxDiscoveryDepth());
        System.out.println("   Page Limit: " + config.getLimit());
        System.out.println("   Only Internal Links: " + config.isOnlyInternalLinks());
        System.out.println("   Ignore Duplicates: " + config.isIgnoreDuplicates());

        // Enhancement Configuration
        System.out.println("\n🔧 ENHANCEMENTS:");
        System.out.println("   Proxy: " + (config.getProxy() != null ? config.getProxy() : "None"));
        System.out.println("   User Agent Rotation: " + config.isRotateUserAgent());
        System.out.println("   Anti-Detection: " + config.isAntiDetection());
        System.out.println("   Random Delays: " + config.isRandomDelay());

        // Browser Configuration
        System.out.println("\n🌐 BROWSER:");
        System.out.println("   Headless: " + config.isHeadless());
        System.out.println("   Delay: " + config.getDelay() + "s");
        System.out.println("   Respect Robots.txt: " + config.isRespectRobotsTxt());

        // Output Configuration
        System.out.println("\n📁 OUTPUT:");
        System.out.println("   Directory: " + config.getOutputDirectory());
        System.out.println("   Formats: " + config.getFormats());
        System.out.println("   Report Format: " + config.getReportFormat());
        System.out.println("   Screenshots: " + config.isSaveScreenshots());
        System.out.println("   Raw HTML: " + config.isSaveRawHtml());

        if (!config.getIncludePaths().isEmpty()) {
            System.out.println("\n✅ Include Patterns: " + config.getIncludePaths());
        }
        if (!config.getExcludePaths().isEmpty()) {
            System.out.println("❌ Exclude Patterns: " + config.getExcludePaths());
        }
        if (!config.getActions().isEmpty()) {
            System.out.println("🤖 Browser Actions: " + config.getActions().size() + " actions configured");
        }

        System.out.println("=".repeat(60));
    }

    private static boolean confirmStart() {
        return askYesNo("\n🚀 Start crawling with this configuration?", true);
    }

    /**
     * ✅ ENHANCED RESULTS DISPLAY
     */
    private static void printEnhancedResults(CrawlResult result) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 ENHANCED CRAWL RESULTS");
        System.out.println("=".repeat(60));

        if (result.isSuccess()) {
            System.out.println("✅ Crawl completed successfully!");
            System.out.println("\n" + result.getContent());
        } else {
            System.out.println("❌ Crawl failed: " + result.getError());
        }

        System.out.println("\n📁 Check the output directory for detailed results:");
        System.out.println("   📊 crawl_results.csv (enhanced statistics)");
        System.out.println("   🗺️ sitemap.xml (discovered URLs)");
        System.out.println("   📋 crawl_report.html (comprehensive report)");
        System.out.println("   📄 page_*.md/txt/html/json (individual content)");
        System.out.println("   📸 screenshot_*.png (if enabled)");
        System.out.println("   💾 raw_html_*.html (if enabled)");
        System.out.println("=".repeat(60));
    }
}