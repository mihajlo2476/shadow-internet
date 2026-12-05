package com.shadowinternet.shadowinternet.dns;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class DnsResolver {
    public InetAddress[] resolve(String domain) throws UnknownHostException {
        return InetAddress.getAllByName(domain);
    }
}
