package com.example.resourceservice.dto;

/**
 * Standard simple error response.
 */
public record ErrorResponse(String errorMessage, String errorCode) {
}
