package com.shadowinternet.shadowinternet.provider.detector;

import com.shadowinternet.shadowinternet.dns.DnsResult;
import com.shadowinternet.shadowinternet.provider.DetectedProvider;
import com.shadowinternet.shadowinternet.provider.ProviderCategory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
public class DnsProviderDetector extends AbstractTechnologyDetector implements TechnologyDetector{
    @Override
    public List<DetectedProvider> detect(DetectionContext context) {
        List<DetectedProvider> detectedProviders = new ArrayList<>();

        DnsResult dnsResult = context.getDnsResult();
        List<String> nameServers = dnsResult.getNameServers();

        if (hasNameServerSuffix(nameServers, ".ns.cloudflare.com",
                ".foundationdns.com",
                ".foundationdns.net",
                ".foundationdns.org")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Cloudflare", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        if (hasNameServerSuffix(nameServers, ".googledomains.com")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Google Cloud DNS", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        if (nameServers.stream().map(this::normalizeNameServer)
                .anyMatch(name -> name.startsWith("ns-") && name.contains(".awsdns-"))) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Amazon Route 53", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        if (hasNameServerSuffix(nameServers,
                ".azure-dns.com",
                ".azure-dns.net",
                ".azure-dns.org",
                ".azure-dns.info")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Microsoft Azure DNS", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        if (hasNameServerSuffix(nameServers, ".digitalocean.com")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "DigitalOcean DNS", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        if (hasNameServerSuffix(nameServers, ".domaincontrol.com")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "GoDaddy DNS", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        if (hasNameServerSuffix(nameServers, ".registrar-servers.com")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Namecheap DNS", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        if (hasNameServerSuffix(nameServers, ".dns-parking.com")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "Hostinger DNS", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        if (hasNameServerSuffix(nameServers, ".dnsimple-edge.com",
                ".dnsimple-edge.net",
                ".dnsimple-edge.io",
                ".dnsimple-edge.org",
                ".dnsimple.com")) {
            addProviderIfAbsent(detectedProviders, new DetectedProvider(
                    "DNSimple", ProviderCategory.DNS_PROVIDER,
                    "NS Records: " + String.join(", ", nameServers), 0.99
            ));
        }

        return detectedProviders;
    }

    private boolean hasNameServerSuffix(List<String> nameServers, String... suffixes) {
        return nameServers.stream().map(this::normalizeNameServer).anyMatch(name -> {
            for(String suffix : suffixes) {
                if (name.endsWith(suffix)) {
                    return true;
                }
            }
            return false;
        });
    }

    private String normalizeNameServer(String nameServer) {
        return nameServer.toLowerCase(Locale.ROOT).replaceAll("\\.$", "");
    }
}
