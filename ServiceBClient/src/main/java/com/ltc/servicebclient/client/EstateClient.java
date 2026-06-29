package com.ltc.servicebclient.client;

import com.ltc.servicebclient.dto.EstateView;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;


@Component
public class EstateClient {

    private final DiscoveryClient discoveryClient;
    private final RestClient restClient = RestClient.create();

    public EstateClient(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

    public List<EstateView> getAllEstates() {
        ServiceInstance instance = discoveryClient.getInstances("SERVICEACLIENT").stream()
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "No SERVICEACLIENT instance found in Eureka registry"));

        String url = instance.getUri() + "/api/estates";
        return restClient.get()
                .uri(url)
                .retrieve()
                .body(new ParameterizedTypeReference<List<EstateView>>() {});
    }
}
