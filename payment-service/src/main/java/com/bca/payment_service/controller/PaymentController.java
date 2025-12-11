package com.bca.payment_service.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @Value("${environment}")
    private String env;

    @GetMapping("/hello")
    public String hello() {
        return "Hello, I'm Payment Service, running on environment: " + env;
    }
}
