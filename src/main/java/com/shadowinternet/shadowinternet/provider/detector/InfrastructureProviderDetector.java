package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.ip.IpAsnResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCatalog;
import com.shadowinternet.shadowinternet.provider.ProviderInfo;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;


@Component
public class InfrastructureProviderDetector extends AbstractTechnologyDetector implements TechnologyDetector{
    private final ProviderCatalog providerCatalog;

    public InfrastructureProviderDetector(ProviderCatalog providerCatalog) {
        this.providerCatalog = providerCatalog;
    }

    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        for(IpAsnResult result : context.getIpAsnResults()){
            if(!result.getErrors().isEmpty() || result.getAsn() == null){
                continue;
            }

            ProviderInfo providerInfo = providerCatalog.findByIdentifier("ASN", result.getAsn());

            if(providerInfo == null){
                continue;
            }

            String evidence = "IP: " + result.getIpAddress() + ", ASN: " + result.getAsn() +
                    ", ORGANIZATION: " + result.getOrganization();

            addProviderIfAbsent(detectedProviders, new DetectedProvider(providerInfo.name(), providerInfo.category(), evidence, providerInfo.confidence()));
        }
        return detectedProviders;
    }

    }

