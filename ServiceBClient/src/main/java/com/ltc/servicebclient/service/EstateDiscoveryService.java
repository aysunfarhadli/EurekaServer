package com.ltc.servicebclient.service;

import com.ltc.servicebclient.client.EstateClient;
import com.ltc.servicebclient.dto.EstateView;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer over the Eureka-discovered ServiceAClient call,
 * keeping the same Controller -> Service -> Client layering as the rest of the app.
 */
@Service
@RequiredArgsConstructor
public class EstateDiscoveryService {

    private final EstateClient estateClient;

    public List<EstateView> getEstatesFromServiceA() {
        return estateClient.getAllEstates();
    }
}
