package com.nutritionhub.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
@AllArgsConstructor
public class ApiResponse<T> {

    private final boolean success;

    private final String message;

    private final T data;

    private final Instant timestamp;
}