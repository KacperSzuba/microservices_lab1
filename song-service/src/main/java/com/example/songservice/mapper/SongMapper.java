package com.example.songservice.mapper;

import com.example.songservice.dto.SongDto;
import com.example.songservice.entity.Song;
import org.springframework.stereotype.Component;

/**
 * Maps between {@link Song} entities and {@link SongDto} payloads.
 */
@Component
public class SongMapper {

    public Song toEntity(SongDto dto) {
        return new Song(
                dto.id(),
                dto.name(),
                dto.artist(),
                dto.album(),
                dto.duration(),
                dto.year()
        );
    }

    public SongDto toDto(Song song) {
        return new SongDto(
                song.getId(),
                song.getName(),
                song.getArtist(),
                song.getAlbum(),
                song.getDuration(),
                song.getYear()
        );
    }
}
