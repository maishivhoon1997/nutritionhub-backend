package com.nutritionhub.common.validation;

public final class ValidationUtils {

    private ValidationUtils() {
        // Utility class
    }

    public static String requireText(String value, String fieldName) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or blank");
        }
        return value;
    }
}
