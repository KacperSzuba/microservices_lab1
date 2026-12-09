package com.example.songservice.repository;

import com.example.songservice.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for persisting and querying {@link Song} metadata records.
 */
public interface SongRepository extends JpaRepository<Song, Long> {
}
