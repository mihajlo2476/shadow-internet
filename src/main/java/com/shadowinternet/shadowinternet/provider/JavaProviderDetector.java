
package com.shadowinternet.shadowinternet.provider;

import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.ip.IpAsnResult;
import com.shadowinternet.shadowinternet.provider.detector.DetectionContext;
import com.shadowinternet.shadowinternet.provider.detector.TechnologyDetector;
import com.shadowinternet.shadowinternet.tls.TlsResult;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JavaProviderDetector implements ProviderDetector {

    private final List<TechnologyDetector> technologyDetectors;

    public JavaProviderDetector(List<TechnologyDetector> technologyDetectors) {
        this.technologyDetectors = technologyDetectors;
    }

    @Override
    public List<DetectedProvider> detect(DnsResult dnsResult, HttpResult httpResult, TlsResult tlsResult, List<IpAsnResult> ipAsnResults) {
        DetectionContext context = new DetectionContext(dnsResult, httpResult, tlsResult, ipAsnResults);

        List<DetectedProvider> detectedProviders = new ArrayList<>();

        for(TechnologyDetector technologyDetector : technologyDetectors) {
            detectedProviders.addAll(technologyDetector.detect(context));
        }

        return detectedProviders;
    }
}
