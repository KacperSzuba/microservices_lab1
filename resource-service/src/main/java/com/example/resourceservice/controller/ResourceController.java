package com.example.resourceservice.controller;

import com.example.resourceservice.dto.DeletedIdsResponse;
import com.example.resourceservice.dto.IdResponse;
import com.example.resourceservice.service.ResourceService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing CRUD endpoints for MP3 resources.
 */
@RestController
@RequestMapping("/resources")
public class ResourceController {

    private static final MediaType AUDIO_MPEG = MediaType.valueOf("audio/mpeg");
    private final ResourceService resourceService;

    public ResourceController(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @PostMapping
    public ResponseEntity<IdResponse> uploadResource(
            @RequestHeader(value = HttpHeaders.CONTENT_TYPE, required = false) String contentType,
            @RequestBody(required = false) byte[] audioData
    ) {
        return ResponseEntity.ok(new IdResponse(resourceService.uploadResource(audioData, contentType)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getResource(@PathVariable String id) {
        byte[] data = resourceService.getResourceById(id);
        return ResponseEntity.ok()
                .contentType(AUDIO_MPEG)
                .contentLength(data.length)
                .body(data);
    }

    @DeleteMapping
    public ResponseEntity<DeletedIdsResponse> deleteResources(@RequestParam(name = "id", required = false) String id) {
        return ResponseEntity.ok(new DeletedIdsResponse(resourceService.deleteResources(id)));
    }
}
