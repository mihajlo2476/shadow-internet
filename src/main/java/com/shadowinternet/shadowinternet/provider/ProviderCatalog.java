package com.shadowinternet.shadowinternet.provider;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ProviderCatalog {
    private final Map<String, ProviderInfo> providers;

    public ProviderCatalog(JsonMapper jsonMapper, ResourcePatternResolver resourcePatternResolver) throws IOException {
        Map<String, ProviderInfo>  loadedProviders = new HashMap<>();

        Resource[] resources = resourcePatternResolver.getResources("classpath*:data/*-providers.json");

        for (Resource resource : resources) {
            try (InputStream inputStream = resource.getInputStream()) {
                List<ProviderInfo> providerList = jsonMapper.readValue(inputStream, new TypeReference<List<ProviderInfo>>() {});

                for (ProviderInfo provider : providerList) {
                    String key = provider.identifierType() + ":" + provider.identifier();
                    if(loadedProviders.putIfAbsent(key, provider) != null) {
                        throw new IllegalStateException("Duplicate provider identifier: " + key);
                    }
                }
            }
        }
        this.providers = Map.copyOf(loadedProviders);
    }

    public ProviderInfo findByIdentifier(String identifierType, String identifier) {
        return providers.get(identifierType + ":" + identifier);
    }

    public ProviderInfo findBySuffix(String identifierType, String suffix) {
        return providers.values().stream().filter(provider -> provider.identifierType().equals(identifierType)).
                filter(provider -> suffix.endsWith(provider.identifier())).findFirst().orElse(null);
    }

    public ProviderInfo findByIdentifierContaining(String identifierType, String identifier) {
        return providers.values().stream().filter(provider -> provider.identifierType().equals(identifierType)).
                filter(provider -> identifier.contains(provider.identifier())).
                findFirst().orElse(null);
    }

    public ProviderInfo findByIdentifierTypeAndIdentifier(String identifierType, String identifier) {
        return providers.values().stream().filter(provider -> provider.identifierType().equals(identifierType)).
                filter(provider -> provider.identifier().equalsIgnoreCase(identifier)).findFirst().orElse(null);
    }

    public List<ProviderInfo> findAllByIdentifierType(String identifierType) {
        return providers.values().stream().filter(provider -> provider.identifierType().equals(identifierType)).toList();
    }

    public List<ProviderInfo> findAllByIdentifierTypeAndCategory(String identifierType, ProviderCategory category) {
        return providers.values().stream().filter(provider -> provider.identifierType().equals(identifierType)).
                filter(provider -> provider.category() == category).toList();
    }
}
