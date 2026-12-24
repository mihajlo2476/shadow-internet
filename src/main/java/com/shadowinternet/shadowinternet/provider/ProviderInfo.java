package com.shadowinternet.shadowinternet.provider;

public record ProviderInfo(String name,
                           ProviderCategory category,
                           String identifierType,
                           String identifier,
                           double confidence) {
}
