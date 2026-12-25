package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCatalog;
import com.shadowinternet.shadowinternet.provider.ProviderInfo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
public class DnsProviderDetector extends AbstractTechnologyDetector implements TechnologyDetector{
    private final ProviderCatalog providerCatalog;

    public DnsProviderDetector(ProviderCatalog providerCatalog) {
        this.providerCatalog = providerCatalog;
    }

    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        DnsResult dnsResult = context.getDnsResult();

        for(String nameServer : dnsResult.getNameServers()){
            if(nameServer == null || nameServer.isEmpty()){
                continue;
            }

            ProviderInfo providerInfo = providerCatalog.findBySuffix("NS_SUFFIX", normalizeNameServer(nameServer));

            if(providerInfo == null){
                continue;
            }

            String evidence = "DNS nameserver matched: " + normalizeNameServer(nameServer);

            addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(), evidence, providerInfo.confidence()));
        }

        return detectedProviders;
    }


    private String normalizeNameServer(String nameServer) {
        return nameServer.toLowerCase(Locale.ROOT).replaceAll("\\.$", "");
    }
}
