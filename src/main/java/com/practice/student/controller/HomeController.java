package com.practice.student.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @Value("${app.version}")
    private String version;

    @GetMapping("/")
    public Map<String, String> welcome() {
        return Map.of(
                "message", "Welcome to Student Management API",
                "version", version,
                "status", "RUNNING"
        );
    }

    @GetMapping("/api/version")
    public Map<String, String> version() {
        return Map.of("version", version);
    }
}
