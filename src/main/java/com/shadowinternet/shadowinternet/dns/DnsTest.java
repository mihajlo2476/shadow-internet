package com.shadowinternet.shadowinternet.dns;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class DnsTest {

    public static void main(String[] args) throws UnknownHostException {
        DnsResolver resolver = new DnsResolver();

        InetAddress[] addresses = resolver.resolve("github.com");

        for (InetAddress address : addresses) {
            System.out.println(address.getHostAddress());
        }
    }
}