package com.shadowinternet.shadowinternet.model;

import java.time.LocalDate;

public class Analysis {
    private Long id;
    private String domain;
    private String status;
    private int dependencies;
    private LocalDate analyzedAt;

    public Analysis(Long id, String domain, String status, int dependencies, LocalDate analyzedAt) {
        this.id = id;
        this.domain = domain;
        this.status = status;
        this.dependencies = dependencies;
        this.analyzedAt = analyzedAt;
    }

    public Long getId() {
        return id;
    }

    public String getDomain() {
        return domain;
    }

    public String getStatus() {
        return status;
    }

    public int getDependencies() {
        return dependencies;
    }

    public LocalDate getAnalyzedAt() {
        return analyzedAt;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDependencies(int dependencies) {
        this.dependencies = dependencies;
    }
}
