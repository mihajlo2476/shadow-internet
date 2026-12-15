package com.shadowinternet.shadowinternet.http;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class JavaHttpAnalyzer implements HttpAnalyzer {
    private final HttpClient httpClient;

    public JavaHttpAnalyzer() {
        this.httpClient = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(10)).build();
    }

    @Override
    public HttpResult analyze(String domain) {
        List<String> errors = new ArrayList<>();
        String url = domain.startsWith("http://") || domain.startsWith("https://") ? domain : "https://" + domain;

        HttpResponse<Void> response = null;
        long startTime = System.nanoTime();
        try {
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofSeconds(15)).GET().build();
            response = httpClient.send(request, HttpResponse.BodyHandlers.discarding());
        } catch (IOException e) {
            errors.add("Http Request failed: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            errors.add("Http Request interrupted");
        } catch (IllegalArgumentException e){
            errors.add("Invalid URL: " + e.getMessage());
        }

        int statusCode = response != null ? response.statusCode() : 0;

        Map<String, List<String>> headers = response != null ? response.headers().map() : Map.of();

        String finalUrl = response != null ? response.uri().toString() : url;

        long responseTimeMs = (System.nanoTime() - startTime) / 1_000_000;

        return new HttpResult(url, statusCode, headers, responseTimeMs, finalUrl, errors);
    }
}
