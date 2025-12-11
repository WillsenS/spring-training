package com.bca.product.controller;

import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping
    public String hello(@RequestParam(defaultValue = "BCA") String name){
        return "Hello "+name +", Welcome to Spring Boot via GET";
    }

    @PostMapping
    public int helloPost(@RequestParam(defaultValue = "BCA") String name){
        return 1/0;
    }
    @PutMapping
    public String helloPut(@RequestParam(defaultValue = "BCA") String name){
        return "Hello "+name +", Welcome to Spring Boot via PUT";
    }

    @DeleteMapping
    public String helloDelete(@RequestParam(defaultValue = "BCA") String name){
        return "Hello "+name +", Welcome to Spring Boot via DELETE";
    }

}
