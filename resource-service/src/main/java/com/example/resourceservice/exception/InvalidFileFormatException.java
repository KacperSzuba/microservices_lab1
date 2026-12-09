package com.example.resourceservice.exception;

/**
 * Thrown when the uploaded request has an unsupported Content-Type or non-MP3 payload.
 */
public class InvalidFileFormatException extends RuntimeException {

    public InvalidFileFormatException(String message) {
        super(message);
    }
}
