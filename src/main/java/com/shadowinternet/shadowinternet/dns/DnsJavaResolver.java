package com.shadowinternet.shadowinternet.dns;

import org.springframework.stereotype.Component;
import org.xbill.DNS.*;
import org.xbill.DNS.Record;

import java.net.UnknownHostException;
import java.util.Arrays;

import java.util.List;

@Component
public class DnsJavaResolver {

    public List<String> findNameServers(String domain) throws TextParseException, UnknownHostException, DnsResolutionException {
        String zone = findZone(domain);

        Lookup lookup = new Lookup(zone, Type.NS);
        Record[] records = lookup.run();
        if(lookup.getResult() == Lookup.TRY_AGAIN){
            throw new DnsResolutionException("Temporary host failure for " + zone);
        }

        if(lookup.getResult() == Lookup.TYPE_NOT_FOUND){
            return List.of();
        }

        if(lookup.getResult() == Lookup.HOST_NOT_FOUND){
            throw new UnknownHostException(zone);
        }

        if (lookup.getResult() == Lookup.UNRECOVERABLE) {
            throw new DnsResolutionException(
                    "Unrecoverable DNS failure for " + zone + ": " + lookup.getErrorString()
            );
        }

        if (lookup.getResult() != Lookup.SUCCESSFUL) {
            throw new DnsResolutionException(
                    "DNS lookup failed for " + zone + ": " + lookup.getErrorString()
            );
        }

        if (records == null) {
            throw new DnsResolutionException(
                    "DNS lookup returned null records for " + zone
            );
        }

        return Arrays.stream(records).map(record -> ((NSRecord) record).getTarget().toString()).toList();
    }

    public String findZone(String domain) throws TextParseException, DnsResolutionException {
        String currentDomain = domain;

        while (currentDomain.contains(".")) {
            Lookup lookup = new Lookup(currentDomain, Type.SOA);
            Record[] records = lookup.run();
            if(lookup.getResult() == Lookup.TRY_AGAIN){
                throw new DnsResolutionException("Temporary zone lookup failure for " + currentDomain);
            }

            if(lookup.getResult() == Lookup.UNRECOVERABLE){
                throw new DnsResolutionException("Unrecoverable SOA lookup failure for " + currentDomain + ": " + lookup.getErrorString());
            }

            if(lookup.getResult() == Lookup.SUCCESSFUL && records != null && records.length > 0){
                SOARecord record = (SOARecord) records[0];
                return record.getName().toString();
            }

            if(lookup.getResult() != Lookup.TYPE_NOT_FOUND && lookup.getResult() != Lookup.HOST_NOT_FOUND){
                throw new DnsResolutionException(
                        "Unexpected SOA lookup result for " + currentDomain + ": " + lookup.getErrorString()
                );
            }

            int firstDot = currentDomain.indexOf(".");
            currentDomain = currentDomain.substring(1 + firstDot);
        }

        throw new DnsResolutionException("Could not find DNS zone for " + domain);
    }
}
