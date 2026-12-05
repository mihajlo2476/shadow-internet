package com.shadowinternet.shadowinternet.util;

import java.net.URI;

public class DomainUtils {

    public String normalizeDomain(String domain) {
        domain = domain.trim();
        if (!domain.matches("(?i)^https?://.*")) {
            domain = "https://" + domain;
        }

        URI uri;
        try {
            uri = URI.create(domain);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid domain or URL");
        }

        String host = uri.getHost();
        if(host == null) {
            throw new IllegalArgumentException("Invalid domain or URL");
        }
        return host.toLowerCase();
    }
}
