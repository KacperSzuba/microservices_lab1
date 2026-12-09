package com.example.resourceservice.exception;

/**
 * Thrown when communication with Song Service fails unexpectedly.
 */
public class SongServiceException extends RuntimeException {

    public SongServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
