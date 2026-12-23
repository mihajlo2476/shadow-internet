package com.shadowinternet.shadowinternet.dns;

import java.util.List;

public class DnsResult {
    private final String domain;
    private final List<String> addresses;
    private final List<String> nameServers;
    private final List<String> errors;

    public DnsResult(String domain, List<String> addresses, List<String> nameServers, List<String> errors) {
        this.domain = domain;
        this.addresses = addresses;
        this.nameServers = nameServers;
        this.errors = errors;
    }

    public String getDomain() {
        return domain;
    }

    public List<String> getAddresses() {
        return addresses;
    }
    public List<String> getNameServers() {
        return nameServers;
    }

    public List<String> getErrors() {
        return errors;
    }
}
