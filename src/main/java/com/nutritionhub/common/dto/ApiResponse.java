package com.nutritionhub.common.dto;

import java.time.Instant;

public class ApiResponse<T>
{

    private final boolean success;
    private final String message;
    private final T data;
    private final Instant timestamp;

    // Private constructor
    private ApiResponse(ApiResponseBuilder<T> builder) {
        this.success = builder.success;
        this.message = builder.message;
        this.data = builder.data;
        this.timestamp = builder.timestamp;
    }

    // Static builder method
    public static <T> ApiResponseBuilder<T> builder() {
        return new ApiResponseBuilder<>();
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    // Builder Class
    public static class ApiResponseBuilder<T>
    {

        private boolean success;
        private String message;
        private T data;
        private Instant timestamp;

        public ApiResponseBuilder<T> success(boolean success) {
            this.success = success;
            return this;
        }

        public ApiResponseBuilder<T> message(String message) {
            this.message = message;
            return this;
        }

        public ApiResponseBuilder<T> data(T data) {
            this.data = data;
            return this;
        }

        public ApiResponseBuilder<T> timestamp(Instant timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public ApiResponse<T> build() {

            if(this.timestamp == null){
                this.timestamp = Instant.now();
            }
            return new ApiResponse<>(this);
        }
    }
}

/*package com.nutritionhub.common.dto;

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
}*/