package com.firecrawl.scraper.config;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Browser actions with FIXED static methods
 */
public class BrowserAction {

    @JsonProperty("type")
    private ActionType type;

    @JsonProperty("selector")
    private String selector;

    @JsonProperty("text")
    private String text;

    @JsonProperty("key")
    private String key;

    @JsonProperty("direction")
    private String direction;

    @JsonProperty("milliseconds")
    private long milliseconds;

    @JsonProperty("script")
    private String script;

    public enum ActionType {
        @JsonProperty("wait") WAIT,
        @JsonProperty("click") CLICK,
        @JsonProperty("write") WRITE,
        @JsonProperty("press") PRESS,
        @JsonProperty("scroll") SCROLL,
        @JsonProperty("scrape") SCRAPE,
        @JsonProperty("executeJavascript") EXECUTE_JAVASCRIPT
    }

    // Default constructor
    public BrowserAction() {}

    // Constructor with type
    public BrowserAction(ActionType type) {
        this.type = type;
    }

    // ✅ FIXED Static factory methods
    public static BrowserAction pause(long milliseconds) {
        BrowserAction action = new BrowserAction(ActionType.WAIT);
        action.setMilliseconds(milliseconds);
        return action;
    }

    public static BrowserAction click(String selector) {
        BrowserAction action = new BrowserAction(ActionType.CLICK);
        action.setSelector(selector);
        return action;
    }

    public static BrowserAction write(String selector, String text) {
        BrowserAction action = new BrowserAction(ActionType.WRITE);
        action.setSelector(selector);
        action.setText(text);
        return action;
    }

    public static BrowserAction press(String key) {
        BrowserAction action = new BrowserAction(ActionType.PRESS);
        action.setKey(key);
        return action;
    }

    public static BrowserAction scroll(String direction) {
        BrowserAction action = new BrowserAction(ActionType.SCROLL);
        action.setDirection(direction);
        return action;
    }

    public static BrowserAction executeJavaScript(String script) {
        BrowserAction action = new BrowserAction(ActionType.EXECUTE_JAVASCRIPT);
        action.setScript(script);
        return action;
    }

    // Getters and Setters
    public ActionType getType() { return type; }
    public void setType(ActionType type) { this.type = type; }

    public String getSelector() { return selector; }
    public void setSelector(String selector) { this.selector = selector; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }

    public long getMilliseconds() { return milliseconds; }
    public void setMilliseconds(long milliseconds) { this.milliseconds = milliseconds; }

    public String getScript() { return script; }
    public void setScript(String script) { this.script = script; }

    @Override
    public String toString() {
        return "BrowserAction{type=" + type + ", selector='" + selector + "', milliseconds=" + milliseconds + "}";
    }
}