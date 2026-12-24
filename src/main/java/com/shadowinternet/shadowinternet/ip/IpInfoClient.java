package com.shadowinternet.shadowinternet.ip;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class IpInfoClient {
    private final RestClient restClient;
    private final String apiToken;

    public IpInfoClient(RestClient.Builder restClientBuilder, @Value("${ipinfo.api.token}") String apiToken) {
        this.restClient = restClientBuilder.baseUrl("https://api.ipinfo.io/lite/").build();
        this.apiToken = apiToken;
    }

    public IpAsnResult lookup(String ipAddress) {
        return restClient.get().uri(uriBuilder -> uriBuilder.path(ipAddress)
                .queryParam("token", apiToken).build()).retrieve().body(IpAsnResult.class);
    }
}
