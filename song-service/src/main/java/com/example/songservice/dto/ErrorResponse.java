package com.example.songservice.dto;

/**
 * Standard simple error response without field details.
 */
public record ErrorResponse(String errorMessage, String errorCode) {
}
