package com.example.resourceservice.dto;

import java.util.List;

/**
 * Response payload containing the IDs of deleted resources.
 */
public record DeletedIdsResponse(List<Long> ids) {
}
