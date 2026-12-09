package com.example.productservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ProductController {

    @GetMapping("/api/products")
    public Map<String, Object> getProducts() {
        return Map.of(
                "message", "Lay danh sach san pham thanh cong",
                "service", "PRODUCT-SERVICE"
        );
    }
}
