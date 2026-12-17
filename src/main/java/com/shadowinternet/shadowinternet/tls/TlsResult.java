package com.shadowinternet.shadowinternet.tls;

import java.time.LocalDate;
import java.util.List;

public class TlsResult {
    private String domain;
    private int port;
    private String protocol;
    private String cipherSuite;
    private String issuer;

    private String subject;
    private LocalDate validFrom;
    private LocalDate validUntil;
    private List<String> subjectAlternativeNames;
    private List<String> errors;

    public TlsResult(String domain, int port, String protocol, String cipherSuite, String issuer, String subject, LocalDate validFrom, LocalDate validUntil, List<String> subjectAlternativeNames, List<String> errors) {
        this.domain = domain;
        this.port = port;
        this.protocol = protocol;
        this.cipherSuite = cipherSuite;
        this.issuer = issuer;
        this.subject = subject;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.subjectAlternativeNames = subjectAlternativeNames;
        this.errors = errors;
    }

    public String getDomain() {
        return domain;
    }

    public int getPort() {
        return port;
    }

    public String getProtocol() {
        return protocol;
    }

    public String getCipherSuite() {
        return cipherSuite;
    }

    public String getIssuer() {
        return issuer;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public List<String> getSubjectAlternativeNames() {
        return subjectAlternativeNames;
    }

    public List<String> getErrors() {
        return errors;
    }
}
