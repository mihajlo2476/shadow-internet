package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCategory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CdnDetector extends AbstractTechnologyDetector implements TechnologyDetector {
    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        HttpResult httpResult = context.getHttpResult();

        String cfRayHeader = getHeader(httpResult, "CF-Ray");

        if (cfRayHeader != null) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Cloudflare", ProviderCategory.CDN,
                    "HTTP CF-Ray Header: " + cfRayHeader, 0.95
            ));
        }

        String viaHeader = getHeader(httpResult, "Via");

        if (viaHeader != null && viaHeader.toLowerCase().contains("cloudfront")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Amazon CloudFront", ProviderCategory.CDN,
                    "HTTP Via Header: " + viaHeader, 0.95
            ));
        }

        String cloudFrontId = getHeader(httpResult, "X-Amz-Cf-Id");

        if (cloudFrontId != null) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Amazon CloudFront", ProviderCategory.CDN,
                    "HTTP X-Amz-Cf-Id Header: " + cloudFrontId, 0.99
            ));
        }

        String servedByHeader = getHeader(httpResult, "X-Served-By");
        String timerHeader = getHeader(httpResult, "X-Timer");

        if (servedByHeader != null && timerHeader != null) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Fastly", ProviderCategory.CDN,
                    "HTTP X-Served-By: " + servedByHeader + ", X-Timer: " + timerHeader, 0.90
            ));
        }

        String akamaiGrnHeader = getHeader(httpResult, "Akamai-GRN");

        if (akamaiGrnHeader != null) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Akamai", ProviderCategory.CDN,
                    "HTTP Akamai-GRN Header: " + akamaiGrnHeader, 0.95
            ));
        }

        String serverHeader = getHeader(httpResult, "Server");

        if (serverHeader != null && serverHeader.toLowerCase().contains("cloudflare")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Cloudflare", ProviderCategory.CDN,
                    "HTTP Server Header: " + serverHeader, 0.95
            ));
        }

        return detectedProviders;
    }
}
