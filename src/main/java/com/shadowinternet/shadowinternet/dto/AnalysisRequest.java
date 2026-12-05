package com.shadowinternet.shadowinternet.dto;

import jakarta.validation.constraints.NotBlank;

public class AnalysisRequest {
    @NotBlank(message = "domain cannot be empty")
    private String domain;

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }
}
