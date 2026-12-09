package com.example.resourceservice.dto;

/**
 * Payload sent to Song Service to store extracted MP3 metadata.
 */
public record SongMetadataRequest(
        Long id,
        String name,
        String artist,
        String album,
        String duration,
        String year
) {
}
