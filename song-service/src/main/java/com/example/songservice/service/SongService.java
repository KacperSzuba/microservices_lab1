package com.example.songservice.service;

import com.example.songservice.dto.SongDto;
import com.example.songservice.entity.Song;
import com.example.songservice.exception.SongAlreadyExistsException;
import com.example.songservice.exception.SongNotFoundException;
import com.example.songservice.mapper.SongMapper;
import com.example.songservice.repository.SongRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Business logic for creating, retrieving, and deleting song metadata.
 */
@Service
public class SongService {

    private final SongRepository songRepository;
    private final SongMapper songMapper;
    private final IdValidator idValidator;

    public SongService(SongRepository songRepository, SongMapper songMapper, IdValidator idValidator) {
        this.songRepository = songRepository;
        this.songMapper = songMapper;
        this.idValidator = idValidator;
    }

    @Transactional
    public Long createSong(SongDto songDto) {
        if (songRepository.existsById(songDto.id())) {
            throw new SongAlreadyExistsException("Metadata for resource ID=" + songDto.id() + " already exists");
        }
        Song saved = songRepository.save(songMapper.toEntity(songDto));
        return saved.getId();
    }

    @Transactional(readOnly = true)
    public SongDto getSongById(String rawId) {
        Long id = idValidator.parsePositiveId(rawId);
        return songRepository.findById(id)
                .map(songMapper::toDto)
                .orElseThrow(() -> new SongNotFoundException("Song metadata for ID=" + id + " not found"));
    }

    @Transactional
    public List<Long> deleteSongs(String csv) {
        List<Long> requestedIds = idValidator.parseCsvIds(csv);
        List<Long> existingIds = songRepository.findAllById(requestedIds).stream()
                .map(Song::getId)
                .toList();
        if (!existingIds.isEmpty()) {
            songRepository.deleteAllByIdInBatch(existingIds);
        }
        return existingIds;
    }
}
