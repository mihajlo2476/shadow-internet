package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCatalog;
import com.shadowinternet.shadowinternet.provider.ProviderInfo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CmsDetector extends AbstractTechnologyDetector implements TechnologyDetector{

    private final ProviderCatalog providerCatalog;

    public CmsDetector(ProviderCatalog providerCatalog) {
        this.providerCatalog = providerCatalog;
    }

    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        HttpResult httpResult = context.getHttpResult();

        String linkHeader = getHeader(httpResult, "Link");

        if(linkHeader == null) {
            return detectedProviders;
        }

        ProviderInfo providerInfo = providerCatalog.findByIdentifierContaining("HTTP_LINK_HEADER", linkHeader);

        if(providerInfo == null) {
            return detectedProviders;
        }

        String evidence = "HTTP Link Header: " + linkHeader;

        addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(), evidence, providerInfo.confidence()));

        return detectedProviders;
    }
}
