package com.firecrawl.scraper.service;

import com.firecrawl.scraper.config.CrawlConfig;
import com.firecrawl.scraper.model.CrawlResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ✅ COMPREHENSIVE REPORT GENERATION SERVICE
 * Creates detailed reports showing:
 * - Completed tasks
 * - Failed tasks with reasons
 * - Statistics and summaries
 */
public class ReportService {

    private static final Logger logger = LoggerFactory.getLogger(ReportService.class);

    /**
     * Generate comprehensive crawl report
     */
    public static void generateReport(List<CrawlResult> results, CrawlConfig config, String outputDirectory) {
        try {
            switch (config.getReportFormat()) {
                case HTML:
                    generateHtmlReport(results, config, outputDirectory);
                    break;
                case MARKDOWN:
                    generateMarkdownReport(results, config, outputDirectory);
                    break;
                case JSON:
                    generateJsonReport(results, config, outputDirectory);
                    break;
                default:
                    generateHtmlReport(results, config, outputDirectory);
            }
        } catch (Exception e) {
            logger.error("Failed to generate report: {}", e.getMessage());
        }
    }

    /**
     * Generate HTML report with detailed statistics
     */
    private static void generateHtmlReport(List<CrawlResult> results, CrawlConfig config, String outputDirectory) throws IOException {
        File reportFile = new File(outputDirectory, "crawl_report.html");

        try (FileWriter writer = new FileWriter(reportFile)) {
            writer.write(generateHtmlReportContent(results, config));
        }

        logger.info("HTML report generated: {}", reportFile.getAbsolutePath());
        System.out.println("✅ Detailed HTML report: " + reportFile.getName());
    }

    /**
     * Generate HTML report content
     */
    private static String generateHtmlReportContent(List<CrawlResult> results, CrawlConfig config) {
        StringBuilder html = new StringBuilder();

        // Calculate statistics
        int totalPages = results.size();
        int successfulPages = (int) results.stream().mapToInt(r -> r.isSuccess() ? 1 : 0).sum();
        int failedPages = totalPages - successfulPages;
        int duplicatePages = (int) results.stream().mapToInt(r -> r.isDuplicate() ? 1 : 0).sum();
        double avgResponseTime = results.stream().mapToLong(CrawlResult::getResponseTime).average().orElse(0.0);
        long totalContentLength = results.stream().mapToLong(r -> r.getContentLength()).sum();

        html.append("<!DOCTYPE html>\n<html lang=\"en\">\n<head>\n");
        html.append("<meta charset=\"UTF-8\">\n");
        html.append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("<title>FireCrawl Scraper Report</title>\n");
        html.append("<style>\n");
        html.append("body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }\n");
        html.append(".container { max-width: 1200px; margin: 0 auto; background: white; padding: 20px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }\n");
        html.append(".header { text-align: center; color: #333; border-bottom: 2px solid #007bff; padding-bottom: 20px; margin-bottom: 30px; }\n");
        html.append(".stats { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 20px; margin-bottom: 30px; }\n");
        html.append(".stat-card { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 20px; border-radius: 10px; text-align: center; }\n");
        html.append(".stat-card.success { background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%); }\n");
        html.append(".stat-card.failed { background: linear-gradient(135deg, #fc466b 0%, #3f5efb 100%); }\n");
        html.append(".stat-card.duplicate { background: linear-gradient(135deg, #fdbb2d 0%, #22c1c3 100%); }\n");
        html.append(".stat-number { font-size: 2em; font-weight: bold; }\n");
        html.append(".stat-label { font-size: 0.9em; opacity: 0.9; }\n");
        html.append(".section { margin-bottom: 30px; }\n");
        html.append(".section h2 { color: #333; border-left: 4px solid #007bff; padding-left: 15px; }\n");
        html.append("table { width: 100%; border-collapse: collapse; margin-top: 10px; }\n");
        html.append("th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }\n");
        html.append("th { background-color: #007bff; color: white; }\n");
        html.append("tr:hover { background-color: #f5f5f5; }\n");
        html.append(".success-row { background-color: #d4edda; }\n");
        html.append(".failed-row { background-color: #f8d7da; }\n");
        html.append(".duplicate-row { background-color: #fff3cd; }\n");
        html.append(".url-cell { max-width: 300px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }\n");
        html.append(".status-badge { padding: 4px 8px; border-radius: 4px; font-size: 0.8em; font-weight: bold; }\n");
        html.append(".status-success { background-color: #28a745; color: white; }\n");
        html.append(".status-failed { background-color: #dc3545; color: white; }\n");
        html.append(".status-duplicate { background-color: #ffc107; color: black; }\n");
        html.append("</style>\n");
        html.append("</head>\n<body>\n");

        html.append("<div class=\"container\">\n");
        html.append("<div class=\"header\">\n");
        html.append("<h1>🔥 FireCrawl Scraper Report</h1>\n");
        html.append("<p>Generated on " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "</p>\n");
        html.append("<p><strong>Base URL:</strong> " + config.getUrl() + "</p>\n");
        html.append("</div>\n");

        // Statistics cards
        html.append("<div class=\"stats\">\n");
        html.append("<div class=\"stat-card\">\n");
        html.append("<div class=\"stat-number\">" + totalPages + "</div>\n");
        html.append("<div class=\"stat-label\">Total Pages</div>\n");
        html.append("</div>\n");

        html.append("<div class=\"stat-card success\">\n");
        html.append("<div class=\"stat-number\">" + successfulPages + "</div>\n");
        html.append("<div class=\"stat-label\">Successful</div>\n");
        html.append("</div>\n");

        html.append("<div class=\"stat-card failed\">\n");
        html.append("<div class=\"stat-number\">" + failedPages + "</div>\n");
        html.append("<div class=\"stat-label\">Failed</div>\n");
        html.append("</div>\n");

        html.append("<div class=\"stat-card duplicate\">\n");
        html.append("<div class=\"stat-number\">" + duplicatePages + "</div>\n");
        html.append("<div class=\"stat-label\">Duplicates</div>\n");
        html.append("</div>\n");
        html.append("</div>\n");

        // Performance metrics
        html.append("<div class=\"section\">\n");
        html.append("<h2>📊 Performance Metrics</h2>\n");
        html.append("<ul>\n");
        html.append("<li><strong>Success Rate:</strong> " + String.format("%.1f%%", (double)successfulPages/totalPages*100) + "</li>\n");
        html.append("<li><strong>Average Response Time:</strong> " + String.format("%.0f ms", avgResponseTime) + "</li>\n");
        html.append("<li><strong>Total Content Extracted:</strong> " + String.format("%.2f KB", totalContentLength/1024.0) + "</li>\n");
        html.append("<li><strong>Crawler Mode:</strong> " + config.getCrawlerMode() + "</li>\n");
        html.append("<li><strong>Input Type:</strong> " + config.getInputType() + "</li>\n");
        if (config.getProxy() != null) {
            html.append("<li><strong>Proxy Used:</strong> " + config.getProxy() + "</li>\n");
        }
        html.append("</ul>\n");
        html.append("</div>\n");

        // Successful pages table
        List<CrawlResult> successfulResults = results.stream().filter(CrawlResult::isSuccess).collect(Collectors.toList());
        if (!successfulResults.isEmpty()) {
            html.append("<div class=\"section\">\n");
            html.append("<h2>✅ Successfully Crawled Pages (" + successfulResults.size() + ")</h2>\n");
            html.append("<table>\n");
            html.append("<tr><th>URL</th><th>Title</th><th>Content Length</th><th>Response Time</th><th>Links</th><th>Status</th></tr>\n");

            for (CrawlResult result : successfulResults) {
                html.append("<tr class=\"success-row\">\n");
                html.append("<td class=\"url-cell\"><a href=\"" + result.getUrl() + "\" target=\"_blank\">" + result.getUrl() + "</a></td>\n");
                html.append("<td>" + escapeHtml(result.getTitle()) + "</td>\n");
                html.append("<td>" + result.getContentLength() + " chars</td>\n");
                html.append("<td>" + result.getResponseTime() + " ms</td>\n");
                html.append("<td>" + (result.getLinks() != null ? result.getLinks().size() : 0) + "</td>\n");
                html.append("<td><span class=\"status-badge status-success\">SUCCESS</span></td>\n");
                html.append("</tr>\n");
            }
            html.append("</table>\n");
            html.append("</div>\n");
        }

        // Failed pages table
        List<CrawlResult> failedResults = results.stream().filter(r -> !r.isSuccess()).collect(Collectors.toList());
        if (!failedResults.isEmpty()) {
            html.append("<div class=\"section\">\n");
            html.append("<h2>❌ Failed Pages (" + failedResults.size() + ")</h2>\n");
            html.append("<table>\n");
            html.append("<tr><th>URL</th><th>Status Code</th><th>Error Reason</th><th>Response Time</th><th>Status</th></tr>\n");

            for (CrawlResult result : failedResults) {
                html.append("<tr class=\"failed-row\">\n");
                html.append("<td class=\"url-cell\">" + result.getUrl() + "</td>\n");
                html.append("<td>" + result.getStatusCode() + "</td>\n");
                html.append("<td>" + escapeHtml(result.getFailureReason() != null ? result.getFailureReason() : result.getError()) + "</td>\n");
                html.append("<td>" + result.getResponseTime() + " ms</td>\n");
                html.append("<td><span class=\"status-badge status-failed\">FAILED</span></td>\n");
                html.append("</tr>\n");
            }
            html.append("</table>\n");
            html.append("</div>\n");
        }

        // Configuration details
        html.append("<div class=\"section\">\n");
        html.append("<h2>⚙️ Configuration Details</h2>\n");
        html.append("<table>\n");
        html.append("<tr><th>Setting</th><th>Value</th></tr>\n");
        html.append("<tr><td>Max Depth</td><td>" + config.getMaxDiscoveryDepth() + "</td></tr>\n");
        html.append("<tr><td>Page Limit</td><td>" + config.getLimit() + "</td></tr>\n");
        html.append("<tr><td>Delay</td><td>" + config.getDelay() + "s</td></tr>\n");
        html.append("<tr><td>Headless Mode</td><td>" + config.isHeadless() + "</td></tr>\n");
        html.append("<tr><td>Anti-Detection</td><td>" + config.isAntiDetection() + "</td></tr>\n");
        html.append("<tr><td>User Agent Rotation</td><td>" + config.isRotateUserAgent() + "</td></tr>\n");
        html.append("<tr><td>Only Internal Links</td><td>" + config.isOnlyInternalLinks() + "</td></tr>\n");
        html.append("<tr><td>Ignore Duplicates</td><td>" + config.isIgnoreDuplicates() + "</td></tr>\n");
        html.append("<tr><td>Output Formats</td><td>" + config.getFormats() + "</td></tr>\n");
        html.append("</table>\n");
        html.append("</div>\n");

        html.append("</div>\n");
        html.append("</body>\n</html>");

        return html.toString();
    }

    /**
     * Generate Markdown report
     */
    private static void generateMarkdownReport(List<CrawlResult> results, CrawlConfig config, String outputDirectory) throws IOException {
        File reportFile = new File(outputDirectory, "crawl_report.md");

        try (FileWriter writer = new FileWriter(reportFile)) {
            writer.write(generateMarkdownReportContent(results, config));
        }

        logger.info("Markdown report generated: {}", reportFile.getAbsolutePath());
        System.out.println("✅ Detailed Markdown report: " + reportFile.getName());
    }

    /**
     * Generate Markdown report content
     */
    private static String generateMarkdownReportContent(List<CrawlResult> results, CrawlConfig config) {
        StringBuilder md = new StringBuilder();

        // Calculate statistics
        int totalPages = results.size();
        int successfulPages = (int) results.stream().mapToInt(r -> r.isSuccess() ? 1 : 0).sum();
        int failedPages = totalPages - successfulPages;
        double avgResponseTime = results.stream().mapToLong(CrawlResult::getResponseTime).average().orElse(0.0);

        md.append("# 🔥 FireCrawl Scraper Report\n\n");
        md.append("**Generated:** ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("\n");
        md.append("**Base URL:** ").append(config.getUrl()).append("\n\n");

        md.append("## 📊 Summary Statistics\n\n");
        md.append("| Metric | Value |\n");
        md.append("|--------|-------|\n");
        md.append("| Total Pages | ").append(totalPages).append(" |\n");
        md.append("| Successful | ").append(successfulPages).append(" |\n");
        md.append("| Failed | ").append(failedPages).append(" |\n");
        md.append("| Success Rate | ").append(String.format("%.1f%%", (double)successfulPages/totalPages*100)).append(" |\n");
        md.append("| Avg Response Time | ").append(String.format("%.0f ms", avgResponseTime)).append(" |\n\n");

        // Successful pages
        List<CrawlResult> successfulResults = results.stream().filter(CrawlResult::isSuccess).collect(Collectors.toList());
        if (!successfulResults.isEmpty()) {
            md.append("## ✅ Successfully Crawled Pages (").append(successfulResults.size()).append(")\n\n");
            md.append("| URL | Title | Content Length | Response Time |\n");
            md.append("|-----|-------|----------------|---------------|\n");

            for (CrawlResult result : successfulResults) {
                md.append("| ").append(result.getUrl()).append(" | ");
                md.append(escapeMarkdown(result.getTitle())).append(" | ");
                md.append(result.getContentLength()).append(" chars | ");
                md.append(result.getResponseTime()).append(" ms |\n");
            }
            md.append("\n");
        }

        // Failed pages
        List<CrawlResult> failedResults = results.stream().filter(r -> !r.isSuccess()).collect(Collectors.toList());
        if (!failedResults.isEmpty()) {
            md.append("## ❌ Failed Pages (").append(failedResults.size()).append(")\n\n");
            md.append("| URL | Status Code | Error Reason |\n");
            md.append("|-----|-------------|--------------|\n");

            for (CrawlResult result : failedResults) {
                md.append("| ").append(result.getUrl()).append(" | ");
                md.append(result.getStatusCode()).append(" | ");
                md.append(escapeMarkdown(result.getFailureReason() != null ? result.getFailureReason() : result.getError())).append(" |\n");
            }
            md.append("\n");
        }

        return md.toString();
    }

    /**
     * Generate JSON report
     */
    private static void generateJsonReport(List<CrawlResult> results, CrawlConfig config, String outputDirectory) throws IOException {
        File reportFile = new File(outputDirectory, "crawl_report.json");

        try (FileWriter writer = new FileWriter(reportFile)) {
            writer.write(generateJsonReportContent(results, config));
        }

        logger.info("JSON report generated: {}", reportFile.getAbsolutePath());
        System.out.println("✅ Detailed JSON report: " + reportFile.getName());
    }

    /**
     * Generate JSON report content
     */
    private static String generateJsonReportContent(List<CrawlResult> results, CrawlConfig config) {
        StringBuilder json = new StringBuilder();

        int totalPages = results.size();
        int successfulPages = (int) results.stream().mapToInt(r -> r.isSuccess() ? 1 : 0).sum();
        int failedPages = totalPages - successfulPages;
        double avgResponseTime = results.stream().mapToLong(CrawlResult::getResponseTime).average().orElse(0.0);

        json.append("{\n");
        json.append("  \"reportGenerated\": \"").append(LocalDateTime.now()).append("\",\n");
        json.append("  \"baseUrl\": \"").append(escapeJson(config.getUrl())).append("\",\n");
        json.append("  \"statistics\": {\n");
        json.append("    \"totalPages\": ").append(totalPages).append(",\n");
        json.append("    \"successfulPages\": ").append(successfulPages).append(",\n");
        json.append("    \"failedPages\": ").append(failedPages).append(",\n");
        json.append("    \"successRate\": ").append(String.format("%.1f", (double)successfulPages/totalPages*100)).append(",\n");
        json.append("    \"averageResponseTime\": ").append(String.format("%.0f", avgResponseTime)).append("\n");
        json.append("  },\n");
        json.append("  \"results\": [\n");

        for (int i = 0; i < results.size(); i++) {
            CrawlResult result = results.get(i);
            if (i > 0) json.append(",\n");

            json.append("    {\n");
            json.append("      \"url\": \"").append(escapeJson(result.getUrl())).append("\",\n");
            json.append("      \"success\": ").append(result.isSuccess()).append(",\n");
            json.append("      \"statusCode\": ").append(result.getStatusCode()).append(",\n");
            json.append("      \"title\": \"").append(escapeJson(result.getTitle())).append("\",\n");
            json.append("      \"contentLength\": ").append(result.getContentLength()).append(",\n");
            json.append("      \"responseTime\": ").append(result.getResponseTime()).append(",\n");
            json.append("      \"error\": \"").append(escapeJson(result.getError())).append("\"\n");
            json.append("    }");
        }

        json.append("\n  ]\n");
        json.append("}");

        return json.toString();
    }

    // Utility methods
    private static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    private static String escapeMarkdown(String text) {
        if (text == null) return "";
        return text.replace("|", "\\|").replace("\n", " ");
    }

    private static String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
    }
}