package com.example.songservice.exception;

/**
 * Thrown when attempting to create song metadata for an ID that already exists.
 */
public class SongAlreadyExistsException extends RuntimeException {

    public SongAlreadyExistsException(String message) {
        super(message);
    }
}
