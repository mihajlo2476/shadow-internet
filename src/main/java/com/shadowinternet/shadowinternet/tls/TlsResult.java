package com.shadowinternet.shadowinternet.tls;

import java.time.LocalDate;
import java.util.List;

public class TlsResult {
    private final String domain;
    private final int port;
    private final String protocol;
    private final String cipherSuite;
    private final String issuer;

    private final String subject;
    private final LocalDate validFrom;
    private final LocalDate validUntil;
    private final List<String> subjectAlternativeNames;
    private final List<String> errors;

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
