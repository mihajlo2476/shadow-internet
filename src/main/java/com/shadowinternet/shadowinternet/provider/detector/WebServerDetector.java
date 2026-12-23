package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCategory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class WebServerDetector extends AbstractTechnologyDetector implements TechnologyDetector{
    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        HttpResult httpResult = context.getHttpResult();

        String serverHeader = getHeader(httpResult, "Server");

        if (serverHeader != null) {
            String server = serverHeader.toLowerCase();

            if (server.contains("litespeed")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "LiteSpeed", ProviderCategory.WEB_SERVER,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            } else if (server.contains("nginx")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "Nginx", ProviderCategory.WEB_SERVER,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            } else if (server.contains("apache")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "Apache", ProviderCategory.WEB_SERVER,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            } else if (server.contains("microsoft-iis")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "Microsoft IIS", ProviderCategory.WEB_SERVER,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            }
        }

        return detectedProviders;
    }
}
