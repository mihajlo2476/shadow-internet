package com.shadowinternet.shadowinternet.ip;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class IpAsnResult {
    @JsonProperty("ip")
    private final String ipAddress;
    @JsonProperty("asn")
    private final String asn;
    @JsonProperty("as_name")
    private final String organization;
    @JsonProperty("country")
    private final String country;

    private final List<String> errors;

    @JsonCreator
    public IpAsnResult(@JsonProperty("ip") String ipAddress, @JsonProperty("asn") String asn, @JsonProperty("as_name") String organization, @JsonProperty("country") String country) {
        this.ipAddress = ipAddress;
        this.asn = asn;
        this.organization = organization;
        this.country = country;
        this.errors = List.of();
    }

    public IpAsnResult(String ipAddress, List<String> errors) {
        this.ipAddress = ipAddress;
        this.asn = null;
        this.organization = null;
        this.country = null;
        this.errors = errors;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getAsn() {
        return asn;
    }

    public String getOrganization() {
        return organization;
    }

    public String getCountry() {
        return country;
    }

    public List<String> getErrors() {
        return errors;
    }
}
