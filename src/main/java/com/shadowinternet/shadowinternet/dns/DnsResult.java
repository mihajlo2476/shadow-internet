package com.shadowinternet.shadowinternet.dns;

import java.net.InetAddress;
import java.util.List;

public class DnsResult {
    private String domain;
    private InetAddress[] addresses;
    private List<String> nameServers;
    private List<String> errors;

    public DnsResult(String domain, InetAddress[] addresses, List<String> nameServers, List<String> errors) {
        this.domain = domain;
        this.addresses = addresses;
        this.nameServers = nameServers;
        this.errors = errors;
    }

    public String getDomain() {
        return domain;
    }

    public InetAddress[] getAddresses() {
        return addresses;
    }
    public List<String> getNameServers() {
        return nameServers;
    }

    public List<String> getErrors() {
        return errors;
    }
}
