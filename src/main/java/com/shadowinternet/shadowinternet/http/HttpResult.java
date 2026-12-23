package com.shadowinternet.shadowinternet.http;

import java.util.List;
import java.util.Map;

public class HttpResult {
    private final String url;
    private final int statusCode;
    private final Map<String, List<String>> headers;
    private final long responseTimeMs;
    private final String finalUrl;
    private final List<String> errors;

    public HttpResult(String url, int statusCode, Map<String, List<String>> headers, long responseTimeMs, String finalUrl, List<String> errors) {
        this.url = url;
        this.statusCode = statusCode;
        this.headers = headers;
        this.responseTimeMs = responseTimeMs;
        this.finalUrl = finalUrl;
        this.errors = errors;
    }

    public String getUrl() {
        return url;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public Map<String, List<String>> getHeaders() {
        return headers;
    }

    public long getResponseTimeMs() {
        return responseTimeMs;
    }

    public String getFinalUrl() {
        return finalUrl;
    }

    public List<String> getErrors() {
        return errors;
    }
}
