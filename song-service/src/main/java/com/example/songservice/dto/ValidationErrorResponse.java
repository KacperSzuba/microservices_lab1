package com.example.songservice.dto;

import java.util.Map;

/**
 * Error response used when request DTO validation fails.
 */
public record ValidationErrorResponse(
        String errorMessage,
        Map<String, String> details,
        String errorCode
) {
}
