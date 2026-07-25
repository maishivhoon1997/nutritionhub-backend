package com.nutritionhub.health.controller;

import com.nutritionhub.common.dto.ApiResponse;
import com.nutritionhub.health.dto.HealthStatusResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
public class HealthController {

    @GetMapping("/api/v1/health")
    public ApiResponse<HealthStatusResponse> health() {

        return ApiResponse.<HealthStatusResponse>builder()
                .success(true)
                .message("Health check successful")
                .data(new HealthStatusResponse("UP"))
                .timestamp(Instant.now())
                .build();


    }
}