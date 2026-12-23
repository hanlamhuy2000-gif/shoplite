package com.shoplite.health;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
public class HealthController {

    private final String appName;

    public HealthController(@Value("${spring.application.name}") String appName) {
        this.appName = appName;
    }

    @GetMapping("/api/health")
    public HealthResponse health() {
        return new HealthResponse(appName, "UP", OffsetDateTime.now());
    }


}
