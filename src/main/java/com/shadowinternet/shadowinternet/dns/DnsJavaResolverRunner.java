package com.shadowinternet.shadowinternet.dns;

public class DnsJavaResolverRunner {
    public static void main(String[] args) throws Exception {
        DnsJavaResolver resolver = new DnsJavaResolver();

        resolver.findNameServers("this-site-sure-sure-sureee-doesntexits.com")
                .forEach(System.out::println);
    }
}
