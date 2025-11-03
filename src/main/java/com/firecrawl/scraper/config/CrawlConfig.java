package com.firecrawl.scraper.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Enhanced Configuration with ALL requested features:
 * - Proxy Support
 * - User Agent Rotation
 * - XML/CSV Input Support
 * - Anti-Detection
 * - CLI Support
 */
public class CrawlConfig {

    // Basic crawl parameters
    @JsonProperty("url")
    private String url;

    @JsonProperty("maxDiscoveryDepth")
    private int maxDiscoveryDepth = 2;

    @JsonProperty("limit")
    private int limit = 10000;

    @JsonProperty("includePaths")
    private List<String> includePaths = new ArrayList<>();

    @JsonProperty("excludePaths")
    private List<String> excludePaths = new ArrayList<>();

    @JsonProperty("delay")
    private double delay = 1.0;

    @JsonProperty("concurrency")
    private int concurrency = 1;

    @JsonProperty("maxRetries")
    private int maxRetries = 3;

    @JsonProperty("timeout")
    private long timeout = 30000;

    // ✅ PROXY SUPPORT
    @JsonProperty("proxy")
    private String proxy;

    @JsonProperty("proxyType")
    private String proxyType = "HTTP"; // HTTP, SOCKS5

    @JsonProperty("proxyUsername")
    private String proxyUsername;

    @JsonProperty("proxyPassword")
    private String proxyPassword;

    // ✅ USER AGENT ROTATION
    @JsonProperty("userAgent")
    private String userAgent = "FireCrawl-Scraper/1.0";

    @JsonProperty("userAgents")
    private List<String> userAgents = new ArrayList<String>() {{
        add("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36");
        add("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36");
        add("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36");
        add("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/119.0");
        add("Mozilla/5.0 (Macintosh; Intel Mac OS X 10.15; rv:109.0) Gecko/20100101 Firefox/119.0");
    }};

    @JsonProperty("rotateUserAgent")
    private boolean rotateUserAgent = false;

    // ✅ ANTI-DETECTION
    @JsonProperty("antiDetection")
    private boolean antiDetection = true;

    @JsonProperty("randomDelay")
    private boolean randomDelay = true;

    @JsonProperty("minDelay")
    private double minDelay = 0.5;

    @JsonProperty("maxDelay")
    private double maxDelay = 2.0;

    // Browser configuration
    @JsonProperty("headless")
    private boolean headless = true;

    @JsonProperty("respectRobotsTxt")
    private boolean respectRobotsTxt = true;

    // ✅ INPUT OPTIONS - XML/CSV/Sitemap support
    @JsonProperty("inputType")
    private InputType inputType = InputType.SINGLE_URL;

    @JsonProperty("inputFile")
    private String inputFile;

    @JsonProperty("sitemapUrl")
    private String sitemapUrl;

    @JsonProperty("csvFile")
    private String csvFile;

    @JsonProperty("xmlFile")
    private String xmlFile;

    // ✅ CRAWLER OPTIONS
    @JsonProperty("crawlerMode")
    private CrawlerMode crawlerMode = CrawlerMode.SINGLE_PAGE;

    @JsonProperty("onlyInternalLinks")
    private boolean onlyInternalLinks = true;

    @JsonProperty("ignoreDuplicates")
    private boolean ignoreDuplicates = true;

    @JsonProperty("crawlEntireSite")
    private boolean crawlEntireSite = false;

    // Output configuration
    @JsonProperty("formats")
    private List<OutputFormat> formats = new ArrayList<OutputFormat>() {{
        add(OutputFormat.MARKDOWN);
    }};

    @JsonProperty("saveRawHtml")
    private boolean saveRawHtml = false;

    @JsonProperty("saveScreenshots")
    private boolean saveScreenshots = false;

    @JsonProperty("outputDirectory")
    private String outputDirectory = "output";

    @JsonProperty("exportCsv")
    private boolean exportCsv = true;

    @JsonProperty("exportSitemap")
    private boolean exportSitemap = true;

    @JsonProperty("actions")
    private List<BrowserAction> actions = new ArrayList<>();

    // ✅ REPORTING OPTIONS
    @JsonProperty("detailedReport")
    private boolean detailedReport = true;

    @JsonProperty("reportFormat")
    private ReportFormat reportFormat = ReportFormat.HTML;

    @JsonProperty("includeFailures")
    private boolean includeFailures = true;

    @JsonProperty("includeStatistics")
    private boolean includeStatistics = true;

    // Enums
    public enum InputType {
        @JsonProperty("single_url") SINGLE_URL,
        @JsonProperty("csv_file") CSV_FILE,
        @JsonProperty("xml_file") XML_FILE,
        @JsonProperty("sitemap_url") SITEMAP_URL,
        @JsonProperty("url_list") URL_LIST
    }

    public enum CrawlerMode {
        @JsonProperty("single_page") SINGLE_PAGE,
        @JsonProperty("entire_site") ENTIRE_SITE,
        @JsonProperty("custom_urls") CUSTOM_URLS
    }

    public enum OutputFormat {
        @JsonProperty("markdown") MARKDOWN,
        @JsonProperty("html") HTML,
        @JsonProperty("text") TEXT,
        @JsonProperty("json") JSON
    }

    public enum ReportFormat {
        @JsonProperty("html") HTML,
        @JsonProperty("markdown") MARKDOWN,
        @JsonProperty("json") JSON
    }

    // Default constructor
    public CrawlConfig() {}

    // Getters and Setters for ALL fields
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public int getMaxDiscoveryDepth() { return maxDiscoveryDepth; }
    public void setMaxDiscoveryDepth(int maxDiscoveryDepth) { this.maxDiscoveryDepth = maxDiscoveryDepth; }

    public int getLimit() { return limit; }
    public void setLimit(int limit) { this.limit = limit; }

    public List<String> getIncludePaths() { return includePaths; }
    public void setIncludePaths(List<String> includePaths) { this.includePaths = includePaths; }

    public List<String> getExcludePaths() { return excludePaths; }
    public void setExcludePaths(List<String> excludePaths) { this.excludePaths = excludePaths; }

    public double getDelay() { return delay; }
    public void setDelay(double delay) { this.delay = delay; }

    public int getConcurrency() { return concurrency; }
    public void setConcurrency(int concurrency) { this.concurrency = concurrency; }

    public int getMaxRetries() { return maxRetries; }
    public void setMaxRetries(int maxRetries) { this.maxRetries = maxRetries; }

    public long getTimeout() { return timeout; }
    public void setTimeout(long timeout) { this.timeout = timeout; }

    // ✅ Proxy getters/setters
    public String getProxy() { return proxy; }
    public void setProxy(String proxy) { this.proxy = proxy; }

    public String getProxyType() { return proxyType; }
    public void setProxyType(String proxyType) { this.proxyType = proxyType; }

    public String getProxyUsername() { return proxyUsername; }
    public void setProxyUsername(String proxyUsername) { this.proxyUsername = proxyUsername; }

    public String getProxyPassword() { return proxyPassword; }
    public void setProxyPassword(String proxyPassword) { this.proxyPassword = proxyPassword; }

    // ✅ User Agent getters/setters
    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }

    public List<String> getUserAgents() { return userAgents; }
    public void setUserAgents(List<String> userAgents) { this.userAgents = userAgents; }

    public boolean isRotateUserAgent() { return rotateUserAgent; }
    public void setRotateUserAgent(boolean rotateUserAgent) { this.rotateUserAgent = rotateUserAgent; }

    // ✅ Anti-detection getters/setters
    public boolean isAntiDetection() { return antiDetection; }
    public void setAntiDetection(boolean antiDetection) { this.antiDetection = antiDetection; }

    public boolean isRandomDelay() { return randomDelay; }
    public void setRandomDelay(boolean randomDelay) { this.randomDelay = randomDelay; }

    public double getMinDelay() { return minDelay; }
    public void setMinDelay(double minDelay) { this.minDelay = minDelay; }

    public double getMaxDelay() { return maxDelay; }
    public void setMaxDelay(double maxDelay) { this.maxDelay = maxDelay; }

    public boolean isHeadless() { return headless; }
    public void setHeadless(boolean headless) { this.headless = headless; }

    public boolean isRespectRobotsTxt() { return respectRobotsTxt; }
    public void setRespectRobotsTxt(boolean respectRobotsTxt) { this.respectRobotsTxt = respectRobotsTxt; }

    // ✅ Input options getters/setters
    public InputType getInputType() { return inputType; }
    public void setInputType(InputType inputType) { this.inputType = inputType; }

    public String getInputFile() { return inputFile; }
    public void setInputFile(String inputFile) { this.inputFile = inputFile; }

    public String getSitemapUrl() { return sitemapUrl; }
    public void setSitemapUrl(String sitemapUrl) { this.sitemapUrl = sitemapUrl; }

    public String getCsvFile() { return csvFile; }
    public void setCsvFile(String csvFile) { this.csvFile = csvFile; }

    public String getXmlFile() { return xmlFile; }
    public void setXmlFile(String xmlFile) { this.xmlFile = xmlFile; }

    // ✅ Crawler options getters/setters
    public CrawlerMode getCrawlerMode() { return crawlerMode; }
    public void setCrawlerMode(CrawlerMode crawlerMode) { this.crawlerMode = crawlerMode; }

    public boolean isOnlyInternalLinks() { return onlyInternalLinks; }
    public void setOnlyInternalLinks(boolean onlyInternalLinks) { this.onlyInternalLinks = onlyInternalLinks; }

    public boolean isIgnoreDuplicates() { return ignoreDuplicates; }
    public void setIgnoreDuplicates(boolean ignoreDuplicates) { this.ignoreDuplicates = ignoreDuplicates; }

    public boolean isCrawlEntireSite() { return crawlEntireSite; }
    public void setCrawlEntireSite(boolean crawlEntireSite) { this.crawlEntireSite = crawlEntireSite; }

    public List<OutputFormat> getFormats() { return formats; }
    public void setFormats(List<OutputFormat> formats) { this.formats = formats; }

    public boolean isSaveRawHtml() { return saveRawHtml; }
    public void setSaveRawHtml(boolean saveRawHtml) { this.saveRawHtml = saveRawHtml; }

    public boolean isSaveScreenshots() { return saveScreenshots; }
    public void setSaveScreenshots(boolean saveScreenshots) { this.saveScreenshots = saveScreenshots; }

    public String getOutputDirectory() { return outputDirectory; }
    public void setOutputDirectory(String outputDirectory) { this.outputDirectory = outputDirectory; }

    public boolean isExportCsv() { return exportCsv; }
    public void setExportCsv(boolean exportCsv) { this.exportCsv = exportCsv; }

    public boolean isExportSitemap() { return exportSitemap; }
    public void setExportSitemap(boolean exportSitemap) { this.exportSitemap = exportSitemap; }

    public List<BrowserAction> getActions() { return actions; }
    public void setActions(List<BrowserAction> actions) { this.actions = actions; }

    // ✅ Reporting getters/setters
    public boolean isDetailedReport() { return detailedReport; }
    public void setDetailedReport(boolean detailedReport) { this.detailedReport = detailedReport; }

    public ReportFormat getReportFormat() { return reportFormat; }
    public void setReportFormat(ReportFormat reportFormat) { this.reportFormat = reportFormat; }

    public boolean isIncludeFailures() { return includeFailures; }
    public void setIncludeFailures(boolean includeFailures) { this.includeFailures = includeFailures; }

    public boolean isIncludeStatistics() { return includeStatistics; }
    public void setIncludeStatistics(boolean includeStatistics) { this.includeStatistics = includeStatistics; }
}