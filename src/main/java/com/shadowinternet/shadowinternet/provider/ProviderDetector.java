package com.shadowinternet.shadowinternet.provider;

import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.ip.IpAsnResult;
import com.shadowinternet.shadowinternet.tls.TlsResult;

import java.util.List;

public interface ProviderDetector {
    List<DetectedProvider> detect(DnsResult dnsResult, HttpResult httpResult, TlsResult tlsResult, List<IpAsnResult> ipAsnResults);
}
