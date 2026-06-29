package com.ltc.serviceaclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ServiceAClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceAClientApplication.class, args);
    }

}
