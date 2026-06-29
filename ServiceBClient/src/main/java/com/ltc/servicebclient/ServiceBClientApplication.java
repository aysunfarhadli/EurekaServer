package com.ltc.servicebclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ServiceBClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceBClientApplication.class, args);
    }

}
