package com.shadowinternet.shadowinternet.provider;

import java.util.ArrayList;
import java.util.List;

public class DetectedProvider {
    private final String name;
    private final ProviderCategory category;
    private final List<String> evidence;
    private double confidence;

    public DetectedProvider(String name, ProviderCategory category, String evidence, double confidence) {
        this.name = name;
        this.category = category;
        this.evidence = new ArrayList<String>();
        this.evidence.add(evidence);
        this.confidence = confidence;
    }

    public String getName() {
        return name;
    }

    public ProviderCategory getCategory() {
        return category;
    }

    public List<String> getEvidence() {
        return evidence;
    }

    public double getConfidence() {
        return confidence;
    }

    public void updateConfidence(double confidence) {
        if(confidence > this.confidence) {
            this.confidence = confidence;
        }
    }

    public void addEvidence(String evidence) {
        if(!this.evidence.contains(evidence)) {
            this.evidence.add(evidence);
        }
    }
}
