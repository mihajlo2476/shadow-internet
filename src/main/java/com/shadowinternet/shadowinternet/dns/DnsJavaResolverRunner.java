package com.shadowinternet.shadowinternet.dns;

public class DnsJavaResolverRunner {

    public static void main(String[] args) throws Exception {
        DnsJavaResolver resolver = new DnsJavaResolver();

        String zone = resolver.findZone("shadow-internet-test-20261215.invalid");

        System.out.println("Found DNS zone: " + zone);
        System.out.println("Name servers:");

        resolver.findNameServers(zone)
                .forEach(System.out::println);
    }
}