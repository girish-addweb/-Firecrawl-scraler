package com.firecrawl.scraper.service;

import com.firecrawl.scraper.config.CrawlConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * ✅ SERVICE FOR HANDLING MULTIPLE URL INPUT TYPES
 * - CSV files
 * - XML files  
 * - Sitemap URLs
 * - URL lists
 */
public class UrlInputService {

    private static final Logger logger = LoggerFactory.getLogger(UrlInputService.class);

    /**
     * Extract URLs based on configuration input type
     */
    public static List<String> extractUrls(CrawlConfig config) {
        List<String> urls = new ArrayList<>();

        try {
            switch (config.getInputType()) {
                case SINGLE_URL:
                    if (config.getUrl() != null) {
                        urls.add(config.getUrl());
                    }
                    break;

                case CSV_FILE:
                    urls = extractFromCsvFile(config.getCsvFile());
                    break;

                case XML_FILE:
                    urls = extractFromXmlFile(config.getXmlFile());
                    break;

                case SITEMAP_URL:
                    urls = extractFromSitemapUrl(config.getSitemapUrl());
                    break;

                case URL_LIST:
                    urls = extractFromInputFile(config.getInputFile());
                    break;

                default:
                    logger.warn("Unknown input type: {}", config.getInputType());
            }

            logger.info("Extracted {} URLs from {} input", urls.size(), config.getInputType());

        } catch (Exception e) {
            logger.error("Failed to extract URLs: {}", e.getMessage());
        }

        return urls;
    }

    /**
     * Extract URLs from CSV file
     * Expected format: URL,Title,Description (URL column required)
     */
    private static List<String> extractFromCsvFile(String csvFile) throws IOException {
        List<String> urls = new ArrayList<>();

        if (csvFile == null || csvFile.isEmpty()) {
            throw new IllegalArgumentException("CSV file path is required");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                // Skip header row
                if (isFirstLine && (line.toLowerCase().contains("url") || line.toLowerCase().contains("link"))) {
                    isFirstLine = false;
                    continue;
                }
                isFirstLine = false;

                // Split by comma and take first column as URL
                String[] parts = line.split(",");
                if (parts.length > 0) {
                    String url = parts[0].trim().replaceAll("^\"|\"$", ""); // Remove quotes
                    if (isValidUrl(url)) {
                        urls.add(url);
                    }
                }
            }
        }

        logger.info("Extracted {} URLs from CSV file: {}", urls.size(), csvFile);
        return urls;
    }

    /**
     * Extract URLs from XML file
     * Expected format: <urls><url>...</url></urls> or similar structure
     */
    private static List<String> extractFromXmlFile(String xmlFile) throws Exception {
        List<String> urls = new ArrayList<>();

        if (xmlFile == null || xmlFile.isEmpty()) {
            throw new IllegalArgumentException("XML file path is required");
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(new File(xmlFile));

        // Try different XML structures
        String[] possibleTags = {"url", "link", "href", "loc"};

        for (String tag : possibleTags) {
            NodeList nodeList = document.getElementsByTagName(tag);
            for (int i = 0; i < nodeList.getLength(); i++) {
                Element element = (Element) nodeList.item(i);
                String url = element.getTextContent().trim();
                if (isValidUrl(url)) {
                    urls.add(url);
                }
            }
            if (!urls.isEmpty()) break; // Found URLs with this tag
        }

        logger.info("Extracted {} URLs from XML file: {}", urls.size(), xmlFile);
        return urls;
    }

    /**
     * Extract URLs from sitemap URL
     * Handles both XML sitemaps and sitemap index files
     */
    private static List<String> extractFromSitemapUrl(String sitemapUrl) throws Exception {
        List<String> urls = new ArrayList<>();

        if (sitemapUrl == null || sitemapUrl.isEmpty()) {
            throw new IllegalArgumentException("Sitemap URL is required");
        }

        // Download sitemap content
        String xmlContent = downloadContent(sitemapUrl);

        // Parse XML content
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(new ByteArrayInputStream(xmlContent.getBytes()));

        // Check if it's a sitemap index or regular sitemap
        NodeList sitemapNodes = document.getElementsByTagName("sitemap");
        if (sitemapNodes.getLength() > 0) {
            // It's a sitemap index, extract individual sitemaps
            for (int i = 0; i < sitemapNodes.getLength(); i++) {
                Element sitemap = (Element) sitemapNodes.item(i);
                NodeList locNodes = sitemap.getElementsByTagName("loc");
                if (locNodes.getLength() > 0) {
                    String subSitemapUrl = locNodes.item(0).getTextContent().trim();
                    urls.addAll(extractFromSitemapUrl(subSitemapUrl)); // Recursive call
                }
            }
        } else {
            // Regular sitemap, extract URLs
            NodeList urlNodes = document.getElementsByTagName("url");
            for (int i = 0; i < urlNodes.getLength(); i++) {
                Element urlElement = (Element) urlNodes.item(i);
                NodeList locNodes = urlElement.getElementsByTagName("loc");
                if (locNodes.getLength() > 0) {
                    String url = locNodes.item(0).getTextContent().trim();
                    if (isValidUrl(url)) {
                        urls.add(url);
                    }
                }
            }
        }

        logger.info("Extracted {} URLs from sitemap: {}", urls.size(), sitemapUrl);
        return urls;
    }

    /**
     * Extract URLs from simple text file (one URL per line)
     */
    private static List<String> extractFromInputFile(String inputFile) throws IOException {
        List<String> urls = new ArrayList<>();

        if (inputFile == null || inputFile.isEmpty()) {
            throw new IllegalArgumentException("Input file path is required");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && isValidUrl(line)) {
                    urls.add(line);
                }
            }
        }

        logger.info("Extracted {} URLs from input file: {}", urls.size(), inputFile);
        return urls;
    }

    /**
     * Download content from URL
     */
    private static String downloadContent(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("User-Agent", "FireCrawl-Scraper/1.0");
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);

        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }

        return content.toString();
    }

    /**
     * Validate if string is a valid URL
     */
    private static boolean isValidUrl(String url) {
        if (url == null || url.trim().isEmpty()) {
            return false;
        }

        try {
            new URL(url);
            return url.startsWith("http://") || url.startsWith("https://");
        } catch (Exception e) {
            return false;
        }
    }
}