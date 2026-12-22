package com.shadowinternet.shadowinternet.provider;

public class DetectedProvider {
    private String name;
    private ProviderCategory category;
    private String evidence;
    private double confidence;

    public DetectedProvider(String name, ProviderCategory category, String evidence, double confidence) {
        this.name = name;
        this.category = category;
        this.evidence = evidence;
        this.confidence = confidence;
    }

    public String getName() {
        return name;
    }

    public ProviderCategory getCategory() {
        return category;
    }

    public String getEvidence() {
        return evidence;
    }

    public double getConfidence() {
        return confidence;
    }
}
