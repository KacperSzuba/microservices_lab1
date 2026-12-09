package com.example.resourceservice.repository;

import com.example.resourceservice.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for persisting and retrieving MP3 {@link Resource} records.
 */
public interface ResourceRepository extends JpaRepository<Resource, Long> {
}
