package com.example.resourceservice.exception;

/**
 * Thrown when a resource with the requested ID does not exist.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
