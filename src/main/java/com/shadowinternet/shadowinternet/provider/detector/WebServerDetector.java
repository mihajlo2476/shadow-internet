package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCatalog;
import com.shadowinternet.shadowinternet.provider.ProviderInfo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class WebServerDetector extends AbstractTechnologyDetector implements TechnologyDetector{

    private final ProviderCatalog providerCatalog;

    public WebServerDetector(ProviderCatalog providerCatalog) {
        this.providerCatalog = providerCatalog;
    }

    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        HttpResult httpResult = context.getHttpResult();

        String serverHeader = getHeader(httpResult, "Server");

        ProviderInfo providerInfo = providerCatalog.findByIdentifierContaining("HTTP_SERVER_HEADER", serverHeader);

        if(providerInfo == null) {
            return detectedProviders;
        }

        String evidence = "HTTP header: " + serverHeader;

        addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(), evidence, providerInfo.confidence()));

        return detectedProviders;
    }
}
