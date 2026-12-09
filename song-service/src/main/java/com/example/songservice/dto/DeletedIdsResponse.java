package com.example.songservice.dto;

import java.util.List;

/**
 * Response payload containing the IDs of deleted records.
 */
public record DeletedIdsResponse(List<Long> ids) {
}
