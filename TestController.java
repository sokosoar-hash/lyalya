package com.restaurant;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Restaurant API!";
    }

    @GetMapping("/api/status")
    public String getStatus() {
        return "{\"status\": \"OK\", \"message\": \"API is running\"}";
    }
}