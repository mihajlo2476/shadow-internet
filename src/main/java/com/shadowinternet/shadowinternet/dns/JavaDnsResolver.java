package com.shadowinternet.shadowinternet.dns;

import org.springframework.stereotype.Component;
import org.xbill.DNS.TextParseException;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JavaDnsResolver implements DnsResolver {
    private final DnsJavaResolver dnsJavaResolver;

    public JavaDnsResolver(DnsJavaResolver dnsJavaResolver) {
        this.dnsJavaResolver = dnsJavaResolver;
    }

    @Override
    public DnsResult resolve(String domain) {
        InetAddress[] addresses = new InetAddress[0];
        List<String> nameServers = List.of();
        List<String> errors = new ArrayList<>();

        try {
            addresses = InetAddress.getAllByName(domain);
        } catch (UnknownHostException e) {
            errors.add("IP resolution failed: " + e.getMessage());
        }

        try {
            nameServers = dnsJavaResolver.findNameServers(domain);
        } catch (TextParseException | UnknownHostException | DnsResolutionException e) {
            errors.add("NS resolution failed: " + e.getMessage());
        }

        List<String> ipAddresses = Arrays.stream(addresses).map(InetAddress::getHostAddress).toList();
        return new DnsResult(domain,ipAddresses,nameServers,errors);
    }
}
