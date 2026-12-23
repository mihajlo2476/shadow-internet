
package com.shadowinternet.shadowinternet.provider;

import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.http.HttpResult;
import com.shadowinternet.shadowinternet.tls.TlsResult;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JavaProviderDetector implements ProviderDetector {

    @Override
    public List<DetectedProvider> detect(DnsResult dnsResult, HttpResult httpResult, TlsResult tlsResult) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        String cfRayHeader = getHeader(httpResult, "CF-Ray");

        if (cfRayHeader != null) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Cloudflare", ProviderCategory.CDN,
                    "HTTP CF-Ray Header: " + cfRayHeader, 0.95
            ));
        }

        String viaHeader = getHeader(httpResult, "Via");

        if (viaHeader != null && viaHeader.toLowerCase().contains("cloudfront")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Amazon CloudFront", ProviderCategory.CDN,
                    "HTTP Via Header: " + viaHeader, 0.95
            ));
        }

        String cloudFrontId = getHeader(httpResult, "X-Amz-Cf-Id");

        if (cloudFrontId != null) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Amazon CloudFront", ProviderCategory.CDN,
                    "HTTP X-Amz-Cf-Id Header: " + cloudFrontId, 0.99
            ));
        }

        String servedByHeader = getHeader(httpResult, "X-Served-By");
        String timerHeader = getHeader(httpResult, "X-Timer");

        if (servedByHeader != null && timerHeader != null) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Fastly", ProviderCategory.CDN,
                    "HTTP X-Served-By: " + servedByHeader + ", X-Timer: " + timerHeader, 0.90
            ));
        }

        String akamaiGrnHeader = getHeader(httpResult, "Akamai-GRN");

        if (akamaiGrnHeader != null) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Akamai", ProviderCategory.CDN,
                    "HTTP Akamai-GRN Header: " + akamaiGrnHeader, 0.95
            ));
        }

        String serverHeader = getHeader(httpResult, "Server");

        if (serverHeader != null) {
            String server = serverHeader.toLowerCase();

            if (server.contains("cloudflare")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "Cloudflare", ProviderCategory.CDN,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            }

            if (server.contains("litespeed")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "LiteSpeed", ProviderCategory.WEB_SERVER,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            } else if (server.contains("nginx")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "Nginx", ProviderCategory.WEB_SERVER,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            } else if (server.contains("apache")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "Apache", ProviderCategory.WEB_SERVER,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            } else if (server.contains("microsoft-iis")) {
                addProviderIfAbsent(detectedProviders, new DetectedProvider(
                        "Microsoft IIS", ProviderCategory.WEB_SERVER,
                        "HTTP Server Header: " + serverHeader, 0.95
                ));
            }
        }

        detectDnsProviders(dnsResult, detectedProviders);
        detectTlsProviders(tlsResult, detectedProviders);
        detectCms(httpResult, detectedProviders);

        return detectedProviders;
    }

    private String getHeader(HttpResult httpResult, String headerName) {
        return httpResult.getHeaders().entrySet().stream()
                .filter(entry -> entry.getKey().equalsIgnoreCase(headerName))
                .flatMap(entry -> entry.getValue().stream())
                .findFirst()
                .orElse(null);
    }

    private void addProviderIfAbsent(List<DetectedProvider> detectedProviders, DetectedProvider newProvider) {
        DetectedProvider existingProvider = detectedProviders.stream().filter(provider ->
                provider.getName().equalsIgnoreCase(newProvider.getName()) && provider.getCategory() == newProvider.getCategory())
                .findFirst().orElse(null);

        if (existingProvider != null) {
            newProvider.getEvidence().forEach(existingProvider::addEvidence);
            existingProvider.updateConfidence(newProvider.getConfidence());
        }else{
            detectedProviders.add(newProvider);
        }
    }

    private void detectDnsProviders(DnsResult dnsResult, List<DetectedProvider> detectedProviders) {
        if (dnsResult.getNameServers().stream().anyMatch(nameServer ->
                nameServer.toLowerCase().replaceAll("\\.$", "").endsWith(".ns.cloudflare.com"))) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Cloudflare", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", dnsResult.getNameServers()), 0.99
            ));
        }

        if (dnsResult.getNameServers().stream().anyMatch(nameServer ->
                nameServer.toLowerCase().replaceAll("\\.$", "").endsWith(".googledomains.com"))) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Google Cloud DNS", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", dnsResult.getNameServers()), 0.99
            ));
        }

        if (dnsResult.getNameServers().stream().anyMatch(name -> {
            String normalizedName = name.toLowerCase().replaceAll("\\.$", "");
            return normalizedName.startsWith("ns-") && normalizedName.contains(".awsdns-");
        })) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Amazon Route 53", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", dnsResult.getNameServers()), 0.99
            ));
        }
    }

    private void detectTlsProviders(TlsResult tlsResult, List<DetectedProvider> detectedProviders) {
        if (tlsResult.getIssuer() != null && tlsResult.getIssuer().toLowerCase().contains("let's encrypt")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Let's Encrypt", ProviderCategory.CERTIFICATE_AUTHORITY,
                    "TLS Certificate issuer: " + tlsResult.getIssuer(), 0.99
            ));
        }

        if (tlsResult.getIssuer() != null && tlsResult.getIssuer().toLowerCase().contains("digicert")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "DigiCert", ProviderCategory.CERTIFICATE_AUTHORITY,
                    "TLS Certificate issuer: " + tlsResult.getIssuer(), 0.99
            ));
        }
    }

    private void detectCms(HttpResult httpResult, List<DetectedProvider> detectedProviders) {
        String linkHeader = getHeader(httpResult, "Link");

        if (linkHeader != null && linkHeader.toLowerCase().contains("wp-json")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "WordPress", ProviderCategory.CMS,
                    "HTTP Link Header: " + linkHeader, 0.95
            ));
        }
    }
}
