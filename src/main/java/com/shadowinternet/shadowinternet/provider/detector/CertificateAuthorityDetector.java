package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCatalog;
import com.shadowinternet.shadowinternet.provider.ProviderInfo;
import com.shadowinternet.shadowinternet.tls.TlsResult;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CertificateAuthorityDetector extends AbstractTechnologyDetector implements TechnologyDetector{
    private final ProviderCatalog providerCatalog;

    public CertificateAuthorityDetector(ProviderCatalog providerCatalog) {
        this.providerCatalog = providerCatalog;
    }

    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        TlsResult tlsResult = context.getTlsResult();

        if(tlsResult == null || tlsResult.getIssuer() == null) {
            return detectedProviders;
        }

        ProviderInfo providerInfo = providerCatalog.findByIdentifierContaining("TLS_ISSUER", tlsResult.getIssuer());

        if(providerInfo == null) {
            return detectedProviders;
        }

        String evidence = "TLS Certificate issuer: " + tlsResult.getIssuer();

        addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(), evidence, providerInfo.confidence()));

        return detectedProviders;
    }
}
