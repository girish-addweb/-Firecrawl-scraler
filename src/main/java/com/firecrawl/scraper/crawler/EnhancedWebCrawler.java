package com.firecrawl.scraper.crawler;

import com.firecrawl.scraper.config.CrawlConfig;
import com.firecrawl.scraper.config.BrowserAction;
import com.firecrawl.scraper.model.CrawlResult;
import com.firecrawl.scraper.service.UrlInputService;
import com.firecrawl.scraper.service.ReportService;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

/**
 * ✅ ENHANCED WEBCRAWLER WITH ALL FEATURES:
 * - Proxy Support
 * - User Agent Rotation
 * - Anti-Detection
 * - XML/CSV/Sitemap Input
 * - Entire Site Crawling
 * - Duplicate Detection
 * - Comprehensive Reporting
 */
public class EnhancedWebCrawler {

    private static final Logger logger = LoggerFactory.getLogger(EnhancedWebCrawler.class);

    private final CrawlConfig config;
    private final Set<String> visitedUrls = ConcurrentHashMap.newKeySet();
    private final Set<String> queuedUrls = ConcurrentHashMap.newKeySet();
    private final List<CrawlResult> results = Collections.synchronizedList(new ArrayList<>());
    private final Random random = new Random();
    private int pageCounter = 0;
    private String currentUserAgent;
    private String baseDomain;

    public EnhancedWebCrawler(CrawlConfig config) {
        this.config = config;
        this.baseDomain = extractDomain(config.getUrl());
    }

    /**
     * Main crawl method
     */
    public CrawlResult crawl() {
        logger.info("🚀 Starting enhanced crawl with mode: {}", config.getCrawlerMode());
        System.out.println("\n🔥 Starting Enhanced FireCrawl Scraper");
        System.out.println("📋 Mode: " + config.getCrawlerMode());
        System.out.println("📄 Input Type: " + config.getInputType());

        WebDriver driver = null;
        try {
            // Create output directory
            createOutputDirectory();

            // Setup WebDriver with all enhancements
            driver = setupEnhancedWebDriver();

            // Get URLs to crawl based on input type
            List<String> urlsToCrawl = getUrlsToCrawl();

            if (urlsToCrawl.isEmpty()) {
                throw new RuntimeException("No valid URLs found to crawl");
            }

            System.out.println("📊 Found " + urlsToCrawl.size() + " URLs to process");

            // Start crawling
            switch (config.getCrawlerMode()) {
                case ENTIRE_SITE:
                    crawlEntireSite(urlsToCrawl.get(0), driver);
                    break;
                case CUSTOM_URLS:
                    crawlCustomUrls(urlsToCrawl, driver);
                    break;
                case SINGLE_PAGE:
                default:
                    crawlSinglePages(urlsToCrawl, driver);
                    break;
            }

            // Generate all outputs
            generateAllOutputs();

            // Create summary result
            return createSummaryResult();

        } catch (Exception e) {
            logger.error("Crawl failed", e);
            System.out.println("❌ Crawl failed: " + e.getMessage());
            CrawlResult errorResult = new CrawlResult(config.getUrl() != null ? config.getUrl() : "unknown");
            errorResult.setError("Crawl failed: " + e.getMessage());
            return errorResult;
        } finally {
            if (driver != null) {
                try {
                    driver.quit();
                } catch (Exception e) {
                    logger.warn("Error closing driver: {}", e.getMessage());
                }
            }
        }
    }

    /**
     * ✅ SETUP ENHANCED WEBDRIVER WITH ALL FEATURES
     */
    private WebDriver setupEnhancedWebDriver() {
        try {
            // Setup ChromeDriver automatically
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            // ✅ PROXY SUPPORT
            if (config.getProxy() != null && !config.getProxy().isEmpty()) {
                options.addArguments("--proxy-server=" + config.getProxy());
                System.out.println("🌐 Using proxy: " + config.getProxy());
                logger.info("Configured proxy: {}", config.getProxy());
            }

            // ✅ USER AGENT ROTATION
            currentUserAgent = selectUserAgent();
            options.addArguments("--user-agent=" + currentUserAgent);
            System.out.println("🤖 User Agent: " + currentUserAgent.substring(0, Math.min(50, currentUserAgent.length())) + "...");

            // Headless mode
            if (config.isHeadless()) {
                options.addArguments("--headless=new");
                System.out.println("👻 Running in headless mode");
            }

            // ✅ ANTI-DETECTION MEASURES
            if (config.isAntiDetection()) {
                options.addArguments(
                    "--no-sandbox",
                    "--disable-dev-shm-usage",
                    "--disable-blink-features=AutomationControlled",
                    "--disable-extensions",
                    "--disable-plugins",
                    "--disable-default-apps",
                    "--disable-background-timer-throttling",
                    "--disable-renderer-backgrounding",
                    "--disable-backgrounding-occluded-windows",
                    "--disable-client-side-phishing-detection",
                    "--disable-hang-monitor",
                    "--disable-popup-blocking",
                    "--disable-prompt-on-repost",
                    "--disable-sync",
                    "--disable-translate",
                    "--disable-web-security",
                    "--metrics-recording-only",
                    "--no-first-run",
                    "--safebrowsing-disable-auto-update",
                    "--enable-automation",
                    "--password-store=basic",
                    "--use-mock-keychain"
                );
                System.out.println("🛡️ Anti-detection measures enabled");
                logger.info("Anti-detection measures applied");
            }

            // Window size for consistent behavior
            options.addArguments("--window-size=1920,1080");

            WebDriver driver = new ChromeDriver(options);

            // Configure timeouts
            driver.manage().timeouts()
                  .pageLoadTimeout(Duration.ofMillis(config.getTimeout()))
                  .implicitlyWait(Duration.ofSeconds(10))
                  .scriptTimeout(Duration.ofSeconds(30));

            // ✅ ADDITIONAL ANTI-DETECTION JAVASCRIPT
            if (config.isAntiDetection()) {
                applyAntiDetectionScripts(driver);
            }

            logger.info("✅ Enhanced WebDriver setup completed");
            System.out.println("✅ Browser configured with all enhancements");

            return driver;

        } catch (Exception e) {
            throw new RuntimeException("Failed to setup WebDriver: " + e.getMessage(), e);
        }
    }

    /**
     * ✅ SELECT USER AGENT (rotation support)
     */
    private String selectUserAgent() {
        if (config.isRotateUserAgent() && !config.getUserAgents().isEmpty()) {
            return config.getUserAgents().get(random.nextInt(config.getUserAgents().size()));
        } else if (config.getUserAgent() != null) {
            return config.getUserAgent();
        } else {
            return "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36";
        }
    }

    /**
     * ✅ APPLY ANTI-DETECTION JAVASCRIPT
     */
    private void applyAntiDetectionScripts(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;

            // Hide webdriver property
            js.executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => false});");

            // Mock chrome runtime
            js.executeScript("window.chrome = {runtime: {}};");

            // Mock permissions
            js.executeScript("navigator.permissions.query = Navigator.prototype.permissions.query.bind(navigator);");

            // Mock plugins
            js.executeScript(
                "Object.defineProperty(navigator, 'plugins', {" +
                "  get: () => [1, 2, 3, 4, 5]" +
                "});"
            );

            // Mock languages
            js.executeScript(
                "Object.defineProperty(navigator, 'languages', {" +
                "  get: () => ['en-US', 'en']" +
                "});"
            );

            logger.debug("Anti-detection scripts applied");

        } catch (Exception e) {
            logger.warn("Failed to apply anti-detection scripts: {}", e.getMessage());
        }
    }

    /**
     * ✅ GET URLS TO CRAWL BASED ON INPUT TYPE
     */
    private List<String> getUrlsToCrawl() {
        try {
            return UrlInputService.extractUrls(config);
        } catch (Exception e) {
            logger.error("Failed to extract URLs: {}", e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * ✅ CRAWL ENTIRE SITE from homepage
     */
    private void crawlEntireSite(String startUrl, WebDriver driver) {
        System.out.println("🌐 Crawling entire site from: " + startUrl);

        Queue<String> urlQueue = new LinkedList<>();
        urlQueue.offer(startUrl);

        while (!urlQueue.isEmpty() && results.size() < config.getLimit()) {
            String currentUrl = urlQueue.poll();

            // Skip if already visited or queued
            if (visitedUrls.contains(currentUrl)) {
                continue;
            }

            // Crawl the page
            CrawlResult result = crawlSingleUrl(currentUrl, driver);

            // Extract links for further crawling if successful
            if (result.isSuccess() && result.getLinks() != null) {
                for (String link : result.getLinks()) {
                    if (shouldCrawlUrl(link) && !visitedUrls.contains(link) && !queuedUrls.contains(link)) {
                        urlQueue.offer(link);
                        queuedUrls.add(link);
                    }
                }
            }

            // Random delay between requests
            applyRandomDelay();
        }

        System.out.println("✅ Entire site crawl completed: " + results.size() + " pages");
    }

    /**
     * ✅ CRAWL CUSTOM URLS from input sources
     */
    private void crawlCustomUrls(List<String> urls, WebDriver driver) {
        System.out.println("📋 Crawling " + urls.size() + " custom URLs");

        for (String url : urls) {
            if (results.size() >= config.getLimit()) {
                break;
            }

            crawlSingleUrl(url, driver);
            applyRandomDelay();
        }

        System.out.println("✅ Custom URLs crawl completed: " + results.size() + " pages");
    }

    /**
     * ✅ CRAWL SINGLE PAGES (no link following)
     */
    private void crawlSinglePages(List<String> urls, WebDriver driver) {
        System.out.println("📄 Crawling " + urls.size() + " individual pages");

        for (String url : urls) {
            if (results.size() >= config.getLimit()) {
                break;
            }

            crawlSingleUrl(url, driver);
            applyRandomDelay();
        }

        System.out.println("✅ Single pages crawl completed: " + results.size() + " pages");
    }

    /**
     * ✅ CRAWL SINGLE URL with comprehensive error handling
     */
    private CrawlResult crawlSingleUrl(String url, WebDriver driver) {
        // Check for duplicates
        if (config.isIgnoreDuplicates() && visitedUrls.contains(url)) {
            CrawlResult duplicateResult = new CrawlResult(url);
            duplicateResult.setDuplicate(true);
            duplicateResult.setFailureReason("Duplicate URL - already crawled");
            return duplicateResult;
        }

        visitedUrls.add(url);
        pageCounter++;

        System.out.println(String.format("🌐 [%d/%d] Crawling: %s", 
                          pageCounter, config.getLimit(), url));

        long startTime = System.currentTimeMillis();
        CrawlResult result = new CrawlResult(url);
        result.setUserAgent(currentUserAgent);
        result.setProxyUsed(config.getProxy());

        try {
            // Navigate to page
            driver.get(url);

            // Execute browser actions
            executeBrowserActions(driver);

            // Get page information
            result.setTitle(driver.getTitle());
            result.setStatusCode(200); // Assume success if no exception

            // Get page source and extract content
            String pageSource = driver.getPageSource();
            String fullContent = extractFullPageContent(pageSource, url);
            result.setContent(fullContent);

            // Extract metadata
            result.setMetaDescription(extractMetaDescription(pageSource));

            // Extract links and images
            result.setLinks(extractLinks(driver, url));
            result.setImages(extractImages(driver));

            // Save individual files
            saveIndividualPageContent(result, pageCounter);

            // Save screenshot if requested
            if (config.isSaveScreenshots()) {
                String screenshotPath = saveScreenshot(driver, url, pageCounter);
                result.setScreenshotPath(screenshotPath);
            }

            // Save raw HTML if requested
            if (config.isSaveRawHtml()) {
                saveRawHtml(pageSource, url, pageCounter);
            }

            long responseTime = System.currentTimeMillis() - startTime;
            result.setResponseTime(responseTime);

            results.add(result);

            System.out.println(String.format("   ✅ Success: %s (%dms, %d chars)", 
                              result.getTitle(), responseTime, fullContent.length()));

        } catch (Exception e) {
            long responseTime = System.currentTimeMillis() - startTime;
            String errorMessage = e.getMessage();

            result.setError(errorMessage);
            result.setFailureReason(categorizeError(e));
            result.setResponseTime(responseTime);
            results.add(result);

            System.out.println(String.format("   ❌ Failed: %s - %s", url, errorMessage));
            logger.error("Failed to crawl {}: {}", url, errorMessage);
        }

        return result;
    }

    /**
     * ✅ CATEGORIZE ERROR for better reporting
     */
    private String categorizeError(Exception e) {
        String message = e.getMessage().toLowerCase();

        if (message.contains("timeout")) {
            return "TIMEOUT - Page took too long to load";
        } else if (message.contains("no such element")) {
            return "ELEMENT_NOT_FOUND - Required page element missing";
        } else if (message.contains("connection refused")) {
            return "CONNECTION_REFUSED - Server rejected connection";
        } else if (message.contains("404")) {
            return "NOT_FOUND - Page does not exist (404)";
        } else if (message.contains("403")) {
            return "FORBIDDEN - Access denied (403)";
        } else if (message.contains("500")) {
            return "SERVER_ERROR - Internal server error (500)";
        } else if (message.contains("ssl") || message.contains("certificate")) {
            return "SSL_ERROR - SSL certificate issue";
        } else if (message.contains("proxy")) {
            return "PROXY_ERROR - Proxy connection failed";
        } else {
            return "UNKNOWN_ERROR - " + e.getClass().getSimpleName();
        }
    }

    /**
     * ✅ SHOULD CRAWL URL (internal links only if configured)
     */
    private boolean shouldCrawlUrl(String url) {
        if (url == null || url.isEmpty()) return false;

        // Check if URL is valid
        try {
            new URL(url);
        } catch (Exception e) {
            return false;
        }

        // Skip non-HTTP(S) URLs
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return false;
        }

        // Check internal links only
        if (config.isOnlyInternalLinks() && baseDomain != null) {
            String urlDomain = extractDomain(url);
            if (!baseDomain.equals(urlDomain)) {
                return false;
            }
        }

        // Check include patterns
        if (!config.getIncludePaths().isEmpty()) {
            boolean matches = config.getIncludePaths().stream()
                .anyMatch(pattern -> url.matches(".*" + pattern + ".*"));
            if (!matches) return false;
        }

        // Check exclude patterns
        if (!config.getExcludePaths().isEmpty()) {
            boolean matches = config.getExcludePaths().stream()
                .anyMatch(pattern -> url.matches(".*" + pattern + ".*"));
            if (matches) return false;
        }

        return true;
    }

    /**
     * ✅ APPLY RANDOM DELAY between requests
     */
    private void applyRandomDelay() {
        try {
            double delay;
            if (config.isRandomDelay()) {
                delay = ThreadLocalRandom.current().nextDouble(config.getMinDelay(), config.getMaxDelay());
            } else {
                delay = config.getDelay();
            }

            if (delay > 0) {
                Thread.sleep((long) (delay * 1000));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Execute browser actions
     */
    private void executeBrowserActions(WebDriver driver) {
        for (BrowserAction action : config.getActions()) {
            try {
                switch (action.getType()) {
                    case WAIT:
                        Thread.sleep(action.getMilliseconds());
                        break;
                    case CLICK:
                        try {
                            WebElement element = driver.findElement(By.cssSelector(action.getSelector()));
                            element.click();
                            Thread.sleep(500);
                        } catch (NoSuchElementException e) {
                            // Element not found, continue
                        }
                        break;
                    case SCROLL:
                        String script = "down".equals(action.getDirection()) ? 
                            "window.scrollBy(0, 500);" : "window.scrollBy(0, -500);";
                        ((JavascriptExecutor) driver).executeScript(script);
                        Thread.sleep(1000);
                        break;
                    case EXECUTE_JAVASCRIPT:
                        ((JavascriptExecutor) driver).executeScript(action.getScript());
                        break;
                    default:
                        logger.debug("Action type {} not implemented", action.getType());
                }
            } catch (Exception e) {
                logger.warn("Failed to execute action {}: {}", action.getType(), e.getMessage());
            }
        }
    }

    /**
     * Extract full page content using Jsoup
     */
    private String extractFullPageContent(String html, String url) {
        try {
            Document doc = Jsoup.parse(html, url);

            // Remove unwanted elements
            doc.select("script, style, nav, header, footer, aside, .sidebar, #sidebar").remove();
            doc.select(".advertisement, .ads, .social-share, .comments").remove();

            // Extract main content
            Element mainContent = null;
            String[] mainSelectors = {
                "main", "[role=main]", "#main", ".main", "#content", ".content", 
                "#main-content", ".main-content", "article", ".post", ".entry"
            };

            for (String selector : mainSelectors) {
                Element element = doc.selectFirst(selector);
                if (element != null && element.text().length() > 100) {
                    mainContent = element;
                    break;
                }
            }

            if (mainContent == null) {
                mainContent = doc.body();
            }

            if (mainContent == null) {
                return "No content found";
            }

            // Build content string
            StringBuilder content = new StringBuilder();

            // Add title
            String title = doc.title();
            if (title != null && !title.isEmpty()) {
                content.append("# ").append(title).append("\n\n");
            }

            // Add meta description
            Element metaDesc = doc.selectFirst("meta[name=description]");
            if (metaDesc != null) {
                String desc = metaDesc.attr("content");
                if (!desc.isEmpty()) {
                    content.append("**Description:** ").append(desc).append("\n\n");
                }
            }

            // Extract structured content
            Set<String> processedText = new HashSet<>();

            // Add headings
            Elements headings = mainContent.select("h1, h2, h3, h4, h5, h6");
            for (Element heading : headings) {
                String text = heading.text().trim();
                if (!text.isEmpty() && !processedText.contains(text)) {
                    String level = "#".repeat(Integer.parseInt(heading.tagName().substring(1)));
                    content.append(level).append(" ").append(text).append("\n\n");
                    processedText.add(text);
                }
            }

            // Add paragraphs
            Elements paragraphs = mainContent.select("p");
            for (Element para : paragraphs) {
                String text = para.text().trim();
                if (!text.isEmpty() && text.length() > 10 && !processedText.contains(text)) {
                    content.append(text).append("\n\n");
                    processedText.add(text);
                }
            }

            // Add list items
            Elements lists = mainContent.select("ul, ol");
            for (Element list : lists) {
                Elements items = list.select("li");
                for (Element item : items) {
                    String text = item.text().trim();
                    if (!text.isEmpty() && !processedText.contains(text)) {
                        content.append("- ").append(text).append("\n");
                        processedText.add(text);
                    }
                }
                content.append("\n");
            }

            return content.toString().trim();

        } catch (Exception e) {
            logger.warn("Failed to extract content from {}: {}", url, e.getMessage());
            return html.replaceAll("<script[^>]*>.*?</script>", "")
                      .replaceAll("<style[^>]*>.*?</style>", "")
                      .replaceAll("<[^>]+>", " ")
                      .replaceAll("\\s+", " ")
                      .trim();
        }
    }

    /**
     * Extract meta description
     */
    private String extractMetaDescription(String html) {
        try {
            Document doc = Jsoup.parse(html);
            Element metaDesc = doc.selectFirst("meta[name=description]");
            if (metaDesc != null) {
                return metaDesc.attr("content");
            }

            Element ogDesc = doc.selectFirst("meta[property=og:description]");
            if (ogDesc != null) {
                return ogDesc.attr("content");
            }
        } catch (Exception e) {
            logger.debug("Failed to extract meta description: {}", e.getMessage());
        }
        return "";
    }

    /**
     * Extract links from page
     */
    private List<String> extractLinks(WebDriver driver, String baseUrl) {
        List<String> links = new ArrayList<>();
        try {
            List<WebElement> linkElements = driver.findElements(By.tagName("a"));
            for (WebElement link : linkElements) {
                String href = link.getAttribute("href");
                if (href != null && !href.isEmpty() && 
                    !href.startsWith("javascript:") && !href.startsWith("mailto:") &&
                    !href.startsWith("tel:") && !href.startsWith("#")) {

                    // Resolve relative URLs
                    if (href.startsWith("/")) {
                        try {
                            URL base = new URL(baseUrl);
                            href = base.getProtocol() + "://" + base.getHost() + href;
                        } catch (Exception e) {
                            continue;
                        }
                    }

                    links.add(href);
                }
            }
        } catch (Exception e) {
            logger.warn("Failed to extract links from {}: {}", baseUrl, e.getMessage());
        }
        return links.stream().distinct().collect(java.util.stream.Collectors.toList());
    }

    /**
     * Extract images from page
     */
    private List<String> extractImages(WebDriver driver) {
        List<String> images = new ArrayList<>();
        try {
            List<WebElement> imgElements = driver.findElements(By.tagName("img"));
            for (WebElement img : imgElements) {
                String src = img.getAttribute("src");
                if (src != null && !src.isEmpty()) {
                    images.add(src);
                }
            }
        } catch (Exception e) {
            logger.warn("Failed to extract images: {}", e.getMessage());
        }
        return images.stream().distinct().collect(java.util.stream.Collectors.toList());
    }

    /**
     * Save individual page content
     */
    private void saveIndividualPageContent(CrawlResult result, int pageNumber) {
        try {
            String baseName = String.format("page_%03d_%s", pageNumber, sanitizeFilename(result.getUrl()));

            for (CrawlConfig.OutputFormat format : config.getFormats()) {
                String extension;
                String content = result.getContent();

                switch (format) {
                    case MARKDOWN:
                        extension = "md";
                        break;
                    case HTML:
                        extension = "html";
                        content = convertToHtml(result);
                        break;
                    case TEXT:
                        extension = "txt";
                        content = convertToPlainText(result.getContent());
                        break;
                    case JSON:
                        extension = "json";
                        content = convertToJson(result);
                        break;
                    default:
                        extension = "txt";
                }

                String filename = baseName + "." + extension;
                File outputFile = new File(config.getOutputDirectory(), filename);

                try (FileWriter writer = new FileWriter(outputFile)) {
                    writer.write(content);
                }
            }

        } catch (Exception e) {
            logger.warn("Failed to save individual page content for {}: {}", result.getUrl(), e.getMessage());
        }
    }

    /**
     * Save screenshot
     */
    private String saveScreenshot(WebDriver driver, String url, int pageNumber) {
        if (driver instanceof TakesScreenshot) {
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                String filename = String.format("screenshot_%03d_%s.png", pageNumber, sanitizeFilename(url));
                File outputFile = new File(config.getOutputDirectory(), filename);

                java.nio.file.Files.write(outputFile.toPath(), screenshot);

                return filename;
            } catch (Exception e) {
                logger.warn("Failed to save screenshot for {}: {}", url, e.getMessage());
            }
        }
        return null;
    }

    /**
     * Save raw HTML
     */
    private void saveRawHtml(String html, String url, int pageNumber) {
        try {
            String filename = String.format("raw_html_%03d_%s.html", pageNumber, sanitizeFilename(url));
            File outputFile = new File(config.getOutputDirectory(), filename);

            try (FileWriter writer = new FileWriter(outputFile)) {
                writer.write(html);
            }

        } catch (Exception e) {
            logger.warn("Failed to save raw HTML for {}: {}", url, e.getMessage());
        }
    }

    /**
     * Generate all output files
     */
    private void generateAllOutputs() {
        System.out.println("\n📄 Generating output files...");

        // Generate CSV report
        saveCsvReport();

        // Generate sitemap
        generateSitemap();

        // Generate comprehensive report
        ReportService.generateReport(results, config, config.getOutputDirectory());

        System.out.println("✅ All output files generated successfully!");
    }

    /**
     * Save CSV report
     */
    private void saveCsvReport() {
        try {
            File csvFile = new File(config.getOutputDirectory(), "crawl_results.csv");
            try (FileWriter writer = new FileWriter(csvFile)) {
                writer.write("URL,Status Code,Title,Meta Description,Content Length,Response Time (ms),Links Count,Images Count,Crawled At,User Agent,Proxy Used,Is Duplicate,Has Error,Error Reason\n");

                for (CrawlResult result : results) {
                    writer.write(String.format(
                        "\"%s\",\"%d\",\"%s\",\"%s\",\"%d\",\"%d\",\"%d\",\"%d\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\"\n",
                        escapeCSV(result.getUrl()),
                        result.getStatusCode(),
                        escapeCSV(result.getTitle()),
                        escapeCSV(result.getMetaDescription()),
                        result.getContentLength(),
                        result.getResponseTime(),
                        result.getLinks() != null ? result.getLinks().size() : 0,
                        result.getImages() != null ? result.getImages().size() : 0,
                        result.getCrawledAt().toString(),
                        escapeCSV(result.getUserAgent()),
                        escapeCSV(result.getProxyUsed()),
                        result.isDuplicate() ? "Yes" : "No",
                        result.getError() != null ? "Yes" : "No",
                        escapeCSV(result.getFailureReason())
                    ));
                }
            }

            System.out.println("✅ Generated: crawl_results.csv (" + results.size() + " entries)");

        } catch (IOException e) {
            logger.error("Failed to save CSV report: {}", e.getMessage());
        }
    }

    /**
     * Generate sitemap
     */
    private void generateSitemap() {
        try {
            File sitemapFile = new File(config.getOutputDirectory(), "sitemap.xml");
            try (FileWriter writer = new FileWriter(sitemapFile)) {
                writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                writer.write("<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\n");

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                for (CrawlResult result : results) {
                    if (result.isSuccess()) {
                        writer.write("  <url>\n");
                        writer.write("    <loc>" + escapeXml(result.getUrl()) + "</loc>\n");
                        writer.write("    <lastmod>" + result.getCrawledAt().format(formatter) + "</lastmod>\n");
                        writer.write("    <changefreq>weekly</changefreq>\n");
                        writer.write("    <priority>0.8</priority>\n");
                        writer.write("  </url>\n");
                    }
                }

                writer.write("</urlset>\n");
            }

            int successfulPages = (int) results.stream().mapToInt(r -> r.isSuccess() ? 1 : 0).sum();
            System.out.println("✅ Generated: sitemap.xml (" + successfulPages + " URLs)");

        } catch (IOException e) {
            logger.error("Failed to save sitemap: {}", e.getMessage());
        }
    }

    // Utility methods
    private String extractDomain(String url) {
        try {
            return new URL(url).getHost().toLowerCase();
        } catch (Exception e) {
            return null;
        }
    }

    private String sanitizeFilename(String url) {
        return url.replaceAll("[^a-zA-Z0-9.-]", "_").substring(0, Math.min(50, url.length()));
    }

    private void createOutputDirectory() {
        File dir = new File(config.getOutputDirectory());
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (created) {
                System.out.println("📁 Created output directory: " + config.getOutputDirectory());
            }
        }
    }

    private String convertToHtml(CrawlResult result) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n<html>\n<head>\n");
        html.append("<title>").append(escapeHtml(result.getTitle())).append("</title>\n");
        html.append("<meta charset=\"UTF-8\">\n");
        html.append("</head>\n<body>\n");
        html.append("<h1>").append(escapeHtml(result.getTitle())).append("</h1>\n");
        html.append("<div>").append(result.getContent().replace("\n", "<br>\n")).append("</div>\n");
        html.append("</body>\n</html>");
        return html.toString();
    }

    private String convertToPlainText(String content) {
        if (content == null) return "";
        return content.replaceAll("#+ ", "").replaceAll("\\*\\*([^\\*]+)\\*\\*", "$1");
    }

    private String convertToJson(CrawlResult result) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"url\": \"").append(escapeJson(result.getUrl())).append("\",\n");
        json.append("  \"title\": \"").append(escapeJson(result.getTitle())).append("\",\n");
        json.append("  \"content\": \"").append(escapeJson(result.getContent())).append("\",\n");
        json.append("  \"statusCode\": ").append(result.getStatusCode()).append(",\n");
        json.append("  \"responseTime\": ").append(result.getResponseTime()).append("\n");
        json.append("}");
        return json.toString();
    }

    private CrawlResult createSummaryResult() {
        CrawlResult summary = new CrawlResult(config.getUrl() != null ? config.getUrl() : "Multiple URLs");
        summary.setTitle("Enhanced Crawl Summary");

        int successful = (int) results.stream().mapToInt(r -> r.isSuccess() ? 1 : 0).sum();
        int failed = results.size() - successful;
        int duplicates = (int) results.stream().mapToInt(r -> r.isDuplicate() ? 1 : 0).sum();

        StringBuilder content = new StringBuilder();
        content.append("🎉 Enhanced Crawl Completed!\n\n");
        content.append("📊 Final Statistics:\n");
        content.append("- Total pages processed: ").append(results.size()).append("\n");
        content.append("- Successful pages: ").append(successful).append("\n");
        content.append("- Failed pages: ").append(failed).append("\n");
        content.append("- Duplicate pages: ").append(duplicates).append("\n");
        content.append("- Success rate: ").append(successful > 0 ? String.format("%.1f%%", (double)successful/results.size()*100) : "0%").append("\n");
        content.append("- Crawler mode: ").append(config.getCrawlerMode()).append("\n");
        content.append("- Input type: ").append(config.getInputType()).append("\n");
        content.append("- Output directory: ").append(config.getOutputDirectory()).append("\n\n");

        content.append("📁 Generated Files:\n");
        content.append("- crawl_results.csv (detailed statistics)\n");
        content.append("- sitemap.xml (discovered URLs)\n");
        content.append("- crawl_report.html (comprehensive report)\n");
        content.append("- page_*.md/txt/html/json (individual content)\n");

        if (config.isSaveScreenshots()) {
            content.append("- screenshot_*.png (page screenshots)\n");
        }
        if (config.isSaveRawHtml()) {
            content.append("- raw_html_*.html (raw HTML content)\n");
        }

        summary.setContent(content.toString());
        return summary;
    }

    // Escape methods
    private String escapeCSV(String value) {
        if (value == null) return "";
        return value.replace("\"", "\"\"").replace("\n", " ").replace("\r", " ");
    }

    private String escapeXml(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private String escapeHtml(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private String escapeJson(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }
}