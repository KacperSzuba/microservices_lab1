package com.example.resourceservice.service;

import com.example.resourceservice.client.SongServiceClient;
import com.example.resourceservice.dto.SongMetadataRequest;
import com.example.resourceservice.entity.Resource;
import com.example.resourceservice.exception.InvalidFileFormatException;
import com.example.resourceservice.exception.ResourceNotFoundException;
import com.example.resourceservice.repository.ResourceRepository;
import java.util.List;
import org.springframework.http.InvalidMediaTypeException;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Business logic for storing, retrieving, and deleting MP3 resources.
 */
@Service
public class ResourceService {

    private static final MediaType AUDIO_MPEG = MediaType.valueOf("audio/mpeg");

    private final ResourceRepository resourceRepository;
    private final Mp3MetadataExtractor metadataExtractor;
    private final SongServiceClient songServiceClient;
    private final IdValidator idValidator;

    public ResourceService(
            ResourceRepository resourceRepository,
            Mp3MetadataExtractor metadataExtractor,
            SongServiceClient songServiceClient,
            IdValidator idValidator
    ) {
        this.resourceRepository = resourceRepository;
        this.metadataExtractor = metadataExtractor;
        this.songServiceClient = songServiceClient;
        this.idValidator = idValidator;
    }

    @Transactional
    public Long uploadResource(byte[] audioData, String contentType) {
        validateContentType(contentType);
        SongMetadataRequest extractedMetadata = metadataExtractor.extract(audioData, null);

        Resource saved = resourceRepository.save(new Resource(audioData));
        SongMetadataRequest metadataWithId = new SongMetadataRequest(
                saved.getId(),
                extractedMetadata.name(),
                extractedMetadata.artist(),
                extractedMetadata.album(),
                extractedMetadata.duration(),
                extractedMetadata.year()
        );
        songServiceClient.saveSongMetadata(metadataWithId);
        return saved.getId();
    }

    @Transactional(readOnly = true)
    public byte[] getResourceById(String rawId) {
        Long id = idValidator.parsePositiveId(rawId);
        return resourceRepository.findById(id)
                .map(Resource::getData)
                .orElseThrow(() -> new ResourceNotFoundException("Resource with ID=" + id + " not found"));
    }

    @Transactional
    public List<Long> deleteResources(String csv) {
        List<Long> requestedIds = idValidator.parseCsvIds(csv);
        List<Long> existingIds = resourceRepository.findAllById(requestedIds).stream()
                .map(Resource::getId)
                .toList();
        if (!existingIds.isEmpty()) {
            resourceRepository.deleteAllByIdInBatch(existingIds);
            songServiceClient.deleteSongs(existingIds);
        }
        return existingIds;
    }

    private void validateContentType(String contentType) {
        if (contentType == null || contentType.isBlank()) {
            throw new InvalidFileFormatException(
                    "Invalid file format: missing Content-Type. Only MP3 files are allowed"
            );
        }
        try {
            MediaType mediaType = MediaType.parseMediaType(contentType);
            if (!AUDIO_MPEG.includes(mediaType)) {
                throw new InvalidFileFormatException(
                        "Invalid file format: " + contentType + ". Only MP3 files are allowed"
                );
            }
        } catch (InvalidMediaTypeException ex) {
            throw new InvalidFileFormatException(
                    "Invalid file format: " + contentType + ". Only MP3 files are allowed"
            );
        }
    }
}
