package com.example.orderservice.controller;

import com.example.orderservice.exception.ApiResponseError;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.ResourceAccessException;

import java.util.List;

@RestController
public class DiscoveryController {

    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;

    public DiscoveryController(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
        this.restClient = RestClient.create();
    }

    @GetMapping("/api/orders/products")
    public ResponseEntity<?> getProducts() {

        // Tìm PRODUCT-SERVICE trên Eureka
        List<ServiceInstance> instances =
                discoveryClient.getInstances("PRODUCT-SERVICE");

        // Không tìm thấy instance
        if (instances.isEmpty()) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(new ApiResponseError(
                            503, "PRODUCT-SERVICE is unavailable"
                    ));
        }

        // Lấy instance đầu tiên
        ServiceInstance instance = instances.get(0);

        String url = instance.getUri() + "/api/products";

        try {
            // Gọi API bằng RestClient
            Object result = restClient.get()
                    .uri(url)
                    .retrieve()
                    .body(Object.class);

            return ResponseEntity.ok(result);

        } catch (ResourceAccessException e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(new ApiResponseError(
                            503, "Cannot connect to PRODUCT-SERVICE"
                    ));
        }
    }
}