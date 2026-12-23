package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.tls.TlsResult;

public class DetectionContext {
    private final DnsResult dnsResult;
    private final HttpResult httpResult;
    private final TlsResult tlsResult;

    public DetectionContext(DnsResult dnsResult, HttpResult httpResult, TlsResult tlsResult) {
        this.dnsResult = dnsResult;
        this.httpResult = httpResult;
        this.tlsResult = tlsResult;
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
