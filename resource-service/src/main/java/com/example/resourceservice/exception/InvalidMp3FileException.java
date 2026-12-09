package com.example.resourceservice.exception;

/**
 * Thrown when an MP3 payload is empty, corrupted, or lacks valid audio metadata.
 */
public class InvalidMp3FileException extends RuntimeException {

    public InvalidMp3FileException(String message) {
        super(message);
    }
}
