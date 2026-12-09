package com.example.songservice.controller;

import com.example.songservice.dto.DeletedIdsResponse;
import com.example.songservice.dto.IdResponse;
import com.example.songservice.dto.SongDto;
import com.example.songservice.service.SongService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing CRUD endpoints for song metadata.
 */
@RestController
@RequestMapping("/songs")
public class SongController {

    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    @PostMapping
    public ResponseEntity<IdResponse> createSong(@Valid @RequestBody SongDto songDto) {
        return ResponseEntity.ok(new IdResponse(songService.createSong(songDto)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SongDto> getSong(@PathVariable String id) {
        return ResponseEntity.ok(songService.getSongById(id));
    }

    @DeleteMapping
    public ResponseEntity<DeletedIdsResponse> deleteSongs(@RequestParam(name = "id", required = false) String id) {
        return ResponseEntity.ok(new DeletedIdsResponse(songService.deleteSongs(id)));
    }
}
