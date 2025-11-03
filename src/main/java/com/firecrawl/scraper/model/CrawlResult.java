package com.firecrawl.scraper.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

/**
 * Enhanced CrawlResult with all required fields for comprehensive reporting
 */
public class CrawlResult {
    private String url;
    private int statusCode;
    private String title;
    private String metaDescription;
    private String content;
    private String htmlContent;
    private long responseTime;
    private LocalDateTime crawledAt;
    private List<String> links;
    private List<String> images;
    private String screenshotPath;
    private String pdfPath;
    private String error;
    private String failureReason;  // ✅ Detailed failure reason
    private boolean success;
    private int contentLength;     // ✅ Content length tracking
    private String extractedFrom;  // ✅ Source info (CSV, XML, sitemap, etc.)
    private boolean isDuplicate;   // ✅ Duplicate detection
    private String userAgent;     // ✅ User agent used
    private String proxyUsed;     // ✅ Proxy information

    public CrawlResult() {
        this.links = new ArrayList<>();
        this.images = new ArrayList<>();
        this.crawledAt = LocalDateTime.now();
        this.success = true;
        this.isDuplicate = false;
    }

    public CrawlResult(String url) {
        this();
        this.url = url;
    }

    // All getters and setters
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public int getStatusCode() { return statusCode; }
    public void setStatusCode(int statusCode) { this.statusCode = statusCode; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMetaDescription() { return metaDescription; }
    public void setMetaDescription(String metaDescription) { this.metaDescription = metaDescription; }

    public String getContent() { return content; }
    public void setContent(String content) { 
        this.content = content;
        this.contentLength = content != null ? content.length() : 0;
    }

    public String getHtmlContent() { return htmlContent; }
    public void setHtmlContent(String htmlContent) { this.htmlContent = htmlContent; }

    public long getResponseTime() { return responseTime; }
    public void setResponseTime(long responseTime) { this.responseTime = responseTime; }

    public LocalDateTime getCrawledAt() { return crawledAt; }
    public void setCrawledAt(LocalDateTime crawledAt) { this.crawledAt = crawledAt; }

    public List<String> getLinks() { return links; }
    public void setLinks(List<String> links) { this.links = links; }

    public List<String> getImages() { return images; }
    public void setImages(List<String> images) { this.images = images; }

    public String getScreenshotPath() { return screenshotPath; }
    public void setScreenshotPath(String screenshotPath) { this.screenshotPath = screenshotPath; }

    public String getPdfPath() { return pdfPath; }
    public void setPdfPath(String pdfPath) { this.pdfPath = pdfPath; }

    public String getError() { return error; }
    public void setError(String error) { 
        this.error = error;
        this.success = false;
    }

    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { 
        this.failureReason = failureReason;
        this.success = false;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public int getContentLength() { return contentLength; }
    public void setContentLength(int contentLength) { this.contentLength = contentLength; }

    public String getExtractedFrom() { return extractedFrom; }
    public void setExtractedFrom(String extractedFrom) { this.extractedFrom = extractedFrom; }

    public boolean isDuplicate() { return isDuplicate; }
    public void setDuplicate(boolean duplicate) { this.isDuplicate = duplicate; }

    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }

    public String getProxyUsed() { return proxyUsed; }
    public void setProxyUsed(String proxyUsed) { this.proxyUsed = proxyUsed; }

    @Override
    public String toString() {
        return String.format("CrawlResult{url='%s', statusCode=%d, title='%s', success=%s}", 
                           url, statusCode, title, success);
    }
}