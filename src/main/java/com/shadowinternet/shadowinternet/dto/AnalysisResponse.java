package com.shadowinternet.shadowinternet.dto;

import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.model.AnalysisStatus;
import com.shadowinternet.shadowinternet.tls.TlsResult;

import java.time.LocalDate;
import java.util.List;

public class AnalysisResponse {
    private Long id;
    private String domain;
    private AnalysisStatus status;
    private int dependencies;
    private LocalDate analyzedAt;
    private List<String> ipAddresses;
    private List<String> nameServers;
    private List<String> errors;

    private HttpResult httpResult;
    private TlsResult tlsResult;

    public AnalysisResponse(Long id, String domain, AnalysisStatus status, int dependencies, LocalDate analyzedAt, List<String> ipAddresses, List<String> nameServers, List<String> errors, HttpResult httpResult, TlsResult tlsResult) {
        this.id = id;
        this.domain = domain;
        this.status = status;
        this.dependencies = dependencies;
        this.analyzedAt = analyzedAt;
        this.ipAddresses = ipAddresses;
        this.nameServers = nameServers;
        this.errors = errors;
        this.httpResult = httpResult;
        this.tlsResult = tlsResult;
    }

    public Long getId() {
        return id;
    }

    public String getDomain() {
        return domain;
    }

    public AnalysisStatus getStatus() {
        return status;
    }

    public int getDependencies() {
        return dependencies;
    }

    public LocalDate getAnalyzedAt() {
        return analyzedAt;
    }

    public List<String> getIpAddresses() {
        return ipAddresses;
    }

    public List<String> getNameServers() {
        return nameServers;
    }

    public List<String> getErrors() {
        return errors;
    }

    public HttpResult getHttpResult() {
        return httpResult;
    }

    public TlsResult getTlsResult() {
        return tlsResult;
    }
}
