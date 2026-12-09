package com.example.resourceservice.client;

import com.example.resourceservice.dto.SongMetadataRequest;
import com.example.resourceservice.exception.InvalidMp3FileException;
import com.example.resourceservice.exception.SongServiceException;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

/**
 * HTTP client for synchronizing song metadata with Song Service.
 */
@Component
public class SongServiceClient {

    private final RestClient restClient;

    public SongServiceClient(RestClient songServiceRestClient) {
        this.restClient = songServiceRestClient;
    }

    public void saveSongMetadata(SongMetadataRequest metadata) {
        try {
            restClient.post()
                    .uri("/songs")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(metadata)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientResponseException ex) {
            if (ex.getStatusCode().is4xxClientError()) {
                throw new InvalidMp3FileException("Invalid MP3 metadata: rejected by Song Service");
            }
            throw new SongServiceException("Song Service error while saving metadata", ex);
        } catch (RestClientException ex) {
            throw new SongServiceException("Failed to communicate with Song Service", ex);
        }
    }

    public void deleteSongs(List<Long> ids) {
        String csv = ids.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        try {
            restClient.delete()
                    .uri(uriBuilder -> uriBuilder.path("/songs").queryParam("id", csv).build())
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException ex) {
            throw new SongServiceException("Failed to delete song metadata from Song Service", ex);
        }
    }
}
