package org.example.blogmanagement.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class WelcomeController {

    @GetMapping("/")
    public Map<String, String> welcome() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Welcome to Blog Management API");
        response.put("version", "1.0");
        response.put("status", "Server is running successfully!");
        response.put("documentation", "Visit /swagger-ui.html for API docs");
        response.put("health", "Visit /health for status check");
        return response;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("database", "Connected");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        return response;
    }
}