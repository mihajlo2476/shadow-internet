package com.shadowinternet.shadowinternet.ip;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Component
public class IpInfoAsnResolver implements IpAsnResolver{

    private final IpInfoClient ipInfoClient;

    public IpInfoAsnResolver(IpInfoClient ipInfoClient) {
        this.ipInfoClient = ipInfoClient;
    }


    @Override
    public IpAsnResult resolve(String ipAddress) {
        try{
            return ipInfoClient.lookup(ipAddress);
        }catch (RestClientException e){
            return new IpAsnResult(ipAddress, List.of(e.getMessage()));
        }
    }
}
