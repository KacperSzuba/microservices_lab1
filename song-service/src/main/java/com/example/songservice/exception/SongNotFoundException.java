package com.example.songservice.exception;

/**
 * Thrown when song metadata with the requested ID does not exist.
 */
public class SongNotFoundException extends RuntimeException {

    public SongNotFoundException(String message) {
        super(message);
    }
}
