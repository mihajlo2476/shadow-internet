package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCategory;
import com.shadowinternet.shadowinternet.tls.TlsResult;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CertificateAuthorityDetector extends AbstractTechnologyDetector implements TechnologyDetector{
    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        TlsResult tlsResult = context.getTlsResult();

        if (tlsResult.getIssuer() != null && tlsResult.getIssuer().toLowerCase().contains("let's encrypt")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Let's Encrypt", ProviderCategory.CERTIFICATE_AUTHORITY,
                    "TLS Certificate issuer: " + tlsResult.getIssuer(), 0.99
            ));
        }

        if (tlsResult.getIssuer() != null && tlsResult.getIssuer().toLowerCase().contains("digicert")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "DigiCert", ProviderCategory.CERTIFICATE_AUTHORITY,
                    "TLS Certificate issuer: " + tlsResult.getIssuer(), 0.99
            ));
        }

        return detectedProviders;
    }
}
