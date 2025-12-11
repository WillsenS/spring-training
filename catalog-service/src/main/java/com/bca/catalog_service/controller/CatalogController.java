package com.bca.catalog_service.controller;

import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/v1/catalogs")
public class CatalogController {
    private int attemptCount = 0;
    private Random random = new Random();

    @GetMapping("/hello")
    private String getHello(){
        return "Hello from Catalog-Service";
    }

    @GetMapping("/product/{id}")
    @Retry(name = "catalogRetry", fallbackMethod = "getProductFallback")
    public Map<String, Object> getProduct(@PathVariable String id) {
        attemptCount++;
        System.out.println("Attempt #" + attemptCount + " at " + LocalDateTime.now());
        // Simulate random failure (70% fail rate for testing)
        if (random.nextInt(10) < 7) {
            throw new RuntimeException("Service temporarily unavailable");
        }
        // Success response
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("name", "Product " + id);
        response.put("price", 99.99);
        response.put("attempt", attemptCount);
        response.put("status", "SUCCESS");
        attemptCount = 0; // Reset on success
        return response;
    }

    // Fallback method - MUST have same signature + Throwable
    public Map<String, Object> getProductFallback(String id, Throwable throwable) {
        System.out.println("Fallback triggered after " + attemptCount + " attempts");
        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("name", "Cached Product " + id);
        response.put("price", 0.0);
        response.put("status", "FALLBACK");
        response.put("error", throwable.getMessage());
        response.put("totalAttempts", attemptCount);
        attemptCount = 0; // Reset
        return response;
    }
}
