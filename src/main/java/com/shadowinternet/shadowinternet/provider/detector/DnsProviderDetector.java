package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCategory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DnsProviderDetector extends AbstractTechnologyDetector implements TechnologyDetector{
    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        DnsResult dnsResult = context.getDnsResult();

        if (dnsResult.getNameServers().stream().anyMatch(nameServer ->
                nameServer.toLowerCase().replaceAll("\\.$", "").endsWith(".ns.cloudflare.com"))) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Cloudflare", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", dnsResult.getNameServers()), 0.99
            ));
        }

        if (dnsResult.getNameServers().stream().anyMatch(nameServer ->
                nameServer.toLowerCase().replaceAll("\\.$", "").endsWith(".googledomains.com"))) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Google Cloud DNS", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", dnsResult.getNameServers()), 0.99
            ));
        }

        if (dnsResult.getNameServers().stream().anyMatch(name -> {
            String normalizedName = name.toLowerCase().replaceAll("\\.$", "");
            return normalizedName.startsWith("ns-") && normalizedName.contains(".awsdns-");
        })) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Amazon Route 53", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", dnsResult.getNameServers()), 0.99
            ));
        }

        return detectedProviders;
    }
}
