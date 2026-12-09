package com.shadowinternet.shadowinternet.dns;

import org.springframework.stereotype.Component;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.TextParseException;
import org.xbill.DNS.Type;
import org.xbill.DNS.Record;
import org.xbill.DNS.NSRecord;

import java.net.UnknownHostException;
import java.util.Arrays;

import java.util.List;

@Component
public class DnsJavaResolver {

    public List<String> findNameServers(String domain) throws TextParseException, UnknownHostException, DnsResolutionException {
        Lookup lookup = new Lookup(domain, Type.NS);
        Record[] records = lookup.run();

        if(lookup.getResult() == Lookup.TYPE_NOT_FOUND){
            return List.of();
        }

        if(lookup.getResult() == Lookup.HOST_NOT_FOUND){
            throw new UnknownHostException(domain);
        }

        if(lookup.getResult() == Lookup.TRY_AGAIN){
            throw new DnsResolutionException("Temporary host failure for " + domain);
        }

        if (lookup.getResult() == Lookup.UNRECOVERABLE) {
            throw new DnsResolutionException(
                    "Unrecoverable DNS failure for " + domain + ": " + lookup.getErrorString()
            );
        }

        if (lookup.getResult() != Lookup.SUCCESSFUL) {
            throw new DnsResolutionException(
                    "DNS lookup failed for " + domain + ": " + lookup.getErrorString()
            );
        }

        if (records == null) {
            throw new DnsResolutionException(
                    "DNS lookup returned null records for " + domain
            );
        }

        return Arrays.stream(records).map(record -> ((NSRecord) record).getTarget().toString()).toList();
    }
}
