package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.ip.IpAsnResolver;
import com.shadowinternet.shadowinternet.ip.IpAsnResult;
import com.shadowinternet.shadowinternet.tls.TlsResult;

import java.util.List;

public class DetectionContext {
    private final DnsResult dnsResult;
    private final HttpResult httpResult;
    private final TlsResult tlsResult;
    private final List<IpAsnResult> ipAsnResults;

    public DetectionContext(DnsResult dnsResult, HttpResult httpResult, TlsResult tlsResult, List<IpAsnResult> ipAsnResults) {
        this.dnsResult = dnsResult;
        this.httpResult = httpResult;
        this.tlsResult = tlsResult;
        this.ipAsnResults = ipAsnResults;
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

    public List<IpAsnResult> getIpAsnResults() {
        return ipAsnResults;
    }
}
