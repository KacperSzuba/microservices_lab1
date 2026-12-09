package com.example.resourceservice.exception;

/**
 * Thrown when a CSV query parameter exceeds length limits or contains invalid IDs.
 */
public class InvalidCsvException extends RuntimeException {

    public InvalidCsvException(String message) {
        super(message);
    }
}
