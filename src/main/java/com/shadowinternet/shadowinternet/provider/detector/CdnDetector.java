package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCatalog;
import com.shadowinternet.shadowinternet.provider.ProviderCategory;
import com.shadowinternet.shadowinternet.provider.ProviderInfo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CdnDetector extends AbstractTechnologyDetector implements TechnologyDetector {
    private final ProviderCatalog providerCatalog;

    public CdnDetector(ProviderCatalog providerCatalog) {
        this.providerCatalog = providerCatalog;
    }

    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        HttpResult httpResult = context.getHttpResult();

        if(httpResult == null) {
            return detectedProviders;
        }

        List<ProviderInfo> headerProviders = providerCatalog.findAllByIdentifierTypeAndCategory("HTTP_HEADER_NAME", ProviderCategory.CDN);

        for(ProviderInfo providerInfo : headerProviders) {
            String headerValue = getHeader(httpResult, providerInfo.identifier());
            if(headerValue != null) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(),
                        "HTTP " + providerInfo.identifier() + " Header: " + headerValue, providerInfo.confidence()
                ));
            }
        }

        List<ProviderInfo> viaProviders = providerCatalog.findAllByIdentifierTypeAndCategory("HTTP_VIA_HEADER", ProviderCategory.CDN);
        String viaHeader = getHeader(httpResult, "Via");

        for(ProviderInfo providerInfo : viaProviders) {
            if(viaHeader != null && viaHeader.toLowerCase().contains(providerInfo.identifier().toLowerCase())) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(),
                        "HTTP " + providerInfo.identifier() + " ViaHeader: " + viaHeader, providerInfo.confidence()
                ));
            }
        }

        List<ProviderInfo> serverProviders = providerCatalog.findAllByIdentifierTypeAndCategory("HTTP_SERVER_HEADER", ProviderCategory.CDN);
        String serverHeader = getHeader(httpResult, "server");

        for(ProviderInfo providerInfo : serverProviders) {
            if(serverHeader != null && serverHeader.toLowerCase().contains(providerInfo.identifier().toLowerCase())) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(),
                        "HTTP " + providerInfo.identifier() + " ServerHeader: " + serverHeader, providerInfo.confidence()
                ));
            }
        }

        List<ProviderInfo> servedProviders = providerCatalog.findAllByIdentifierTypeAndCategory("HTTP_SERVED_BY_HEADER", ProviderCategory.CDN);
        String servedHeader = getHeader(httpResult, "X-Served-By");

        for(ProviderInfo providerInfo : servedProviders) {
            if(servedHeader != null && servedHeader.toLowerCase().contains(providerInfo.identifier().toLowerCase())) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(),
                        "HTTP X-Served-By Header: " + servedHeader, providerInfo.confidence()
                ));
            }
        }

        return detectedProviders;
    }
}
