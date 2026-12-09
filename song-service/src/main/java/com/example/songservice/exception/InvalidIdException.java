package com.example.songservice.exception;

/**
 * Thrown when a path ID is not a valid positive integer.
 */
public class InvalidIdException extends RuntimeException {

    public InvalidIdException(String message) {
        super(message);
    }
}
