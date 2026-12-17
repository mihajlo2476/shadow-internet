package com.shadowinternet.shadowinternet.dto;

import com.shadowinternet.shadowinternet.dns.DnsResult;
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

    private DnsResult dnsResult;
    private HttpResult httpResult;
    private TlsResult tlsResult;

    public AnalysisResponse(Long id, String domain, AnalysisStatus status, int dependencies, LocalDate analyzedAt, DnsResult dnsResult, HttpResult httpResult, TlsResult tlsResult) {
        this.id = id;
        this.domain = domain;
        this.status = status;
        this.dependencies = dependencies;
        this.analyzedAt = analyzedAt;
        this.dnsResult = dnsResult;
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

    public DnsResult getDnsResult() {
        return dnsResult;
    }

    public HttpResult getHttpResult() {
        return httpResult;
    }

    public TlsResult getTlsResult() {
        return tlsResult;
    }
}
