package com.ltc.servicebclient.controller;

import com.ltc.servicebclient.dto.EstateView;
import com.ltc.servicebclient.service.EstateDiscoveryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customers/estates")
@RequiredArgsConstructor
@Tag(name = "Estate Discovery", description = "Fetches estates from ServiceAClient via Eureka discovery")
public class EstateDiscoveryController {

    private final EstateDiscoveryService estateDiscoveryService;

    @GetMapping
    @Operation(summary = "Get all estates from ServiceAClient (resolved through Eureka)")
    public List<EstateView> getEstatesFromServiceA() {
        return estateDiscoveryService.getEstatesFromServiceA();
    }
}
