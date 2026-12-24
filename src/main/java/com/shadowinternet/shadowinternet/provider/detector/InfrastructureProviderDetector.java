package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.ip.IpAsnResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCategory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class InfrastructureProviderDetector extends AbstractTechnologyDetector implements TechnologyDetector{

    private static final Map<String, ProviderInfo> PROVIDERS = Map.ofEntries(
            Map.entry("AS16509", new ProviderInfo("Amazon Web Services", ProviderCategory.CLOUD_PROVIDER, 0.99)),
            Map.entry("AS14618", new ProviderInfo("Amazon Web Services", ProviderCategory.CLOUD_PROVIDER, 0.99)),
            Map.entry("AS15169", new ProviderInfo("Google Cloud", ProviderCategory.CLOUD_PROVIDER, 0.99)),
            Map.entry("AS8075", new ProviderInfo("Microsoft Azure", ProviderCategory.CLOUD_PROVIDER, 0.99)),
            Map.entry("AS31898", new ProviderInfo("Oracle Cloud", ProviderCategory.CLOUD_PROVIDER, 0.99)),
            Map.entry("AS24940", new ProviderInfo("Hetzner", ProviderCategory.HOSTING_PROVIDER, 0.99)),
            Map.entry("AS16276", new ProviderInfo("OVHcloud", ProviderCategory.HOSTING_PROVIDER, 0.99)),
            Map.entry("AS14061", new ProviderInfo("DigitalOcean", ProviderCategory.HOSTING_PROVIDER, 0.99)),
            Map.entry("AS63949", new ProviderInfo("Akamai Connected Cloud", ProviderCategory.CLOUD_PROVIDER, 0.99)),
            Map.entry("AS20473", new ProviderInfo("Vultr", ProviderCategory.HOSTING_PROVIDER, 0.99))
    );

    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        for(IpAsnResult result : context.getIpAsnResults()){
            if(!result.getErrors().isEmpty() || result.getAsn() == null){
                continue;
            }

            ProviderInfo providerInfo = PROVIDERS.get(result.getAsn());

            if(providerInfo == null){
                continue;
            }

            String evidence = "IP: " + result.getIpAddress() + ", ASN: " + result.getAsn() +
                    ", ORGANIZATION: " + result.getOrganization();

            addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(), evidence, providerInfo.confidence()));
        }
        return detectedProviders;
    }

    private record ProviderInfo(String name, ProviderCategory category, double confidence) {
    }
}
