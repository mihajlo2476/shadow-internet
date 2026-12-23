package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;

import java.util.List;

public abstract class AbstractTechnologyDetector {
    protected void addProviderIfAbsent(List<DetectedProvider> detectedProviders, DetectedProvider newProvider) {
        DetectedProvider existingProvider = detectedProviders.stream().filter(provider ->
                        provider.getName().equalsIgnoreCase(newProvider.getName()) && provider.getCategory() == newProvider.getCategory())
                .findFirst().orElse(null);

        if (existingProvider != null) {
            newProvider.getEvidence().forEach(existingProvider::addEvidence);
            existingProvider.updateConfidence(newProvider.getConfidence());
        }else{
            detectedProviders.add(newProvider);
        }
    }

    protected String getHeader(HttpResult httpResult, String headerName) {
        return httpResult.getHeaders().entrySet().stream()
                .filter(entry -> entry.getKey().equalsIgnoreCase(headerName))
                .flatMap(entry -> entry.getValue().stream())
                .findFirst()
                .orElse(null);
    }
}
