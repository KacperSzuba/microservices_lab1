package com.example.resourceservice.service;

import com.example.resourceservice.dto.SongMetadataRequest;
import com.example.resourceservice.exception.InvalidFileFormatException;
import com.example.resourceservice.exception.InvalidMp3FileException;
import java.io.IOException;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.metadata.XMPDM;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.mp3.Mp3Parser;
import org.apache.tika.sax.BodyContentHandler;
import org.springframework.stereotype.Component;
import org.xml.sax.SAXException;

/**
 * Validates MP3 binary payloads and extracts ID3 metadata using Apache Tika.
 */
@Component
public class Mp3MetadataExtractor {

    private static final String AUDIO_MPEG_MIME = "audio/mpeg";
    private final Tika tika = new Tika();

    public SongMetadataRequest extract(byte[] audioData, Long resourceId) {
        if (audioData == null || audioData.length == 0) {
            throw new InvalidMp3FileException("Invalid MP3 file: request body is empty");
        }

        String detectedType = tika.detect(audioData);
        if (!AUDIO_MPEG_MIME.equals(detectedType)) {
            throw new InvalidFileFormatException(
                    "Invalid file format: " + detectedType + ". Only MP3 files are allowed"
            );
        }

        Metadata metadata = new Metadata();
        Mp3Parser parser = new Mp3Parser();
        try (TikaInputStream stream = TikaInputStream.get(audioData)) {
            parser.parse(stream, new BodyContentHandler(), metadata, new ParseContext());
        } catch (IOException | SAXException | TikaException ex) {
            throw new InvalidMp3FileException("Invalid MP3 file: unable to parse audio data");
        }

        String durationRaw = metadata.get(XMPDM.DURATION);
        if (durationRaw == null) {
            throw new InvalidMp3FileException("Invalid MP3 file: missing audio duration");
        }

        String name = metadata.get(TikaCoreProperties.TITLE);
        String artist = firstNonNull(metadata.get(XMPDM.ARTIST), metadata.get(TikaCoreProperties.CREATOR));
        String album = metadata.get(XMPDM.ALBUM);
        String year = metadata.get(XMPDM.RELEASE_DATE);
        String duration = formatDuration(durationRaw);

        return new SongMetadataRequest(resourceId, name, artist, album, duration, year);
    }

    private String formatDuration(String durationSeconds) {
        try {
            double seconds = Double.parseDouble(durationSeconds);
            long totalSeconds = (long) seconds;
            long minutes = totalSeconds / 60;
            long remainingSeconds = totalSeconds % 60;
            return String.format("%02d:%02d", minutes, remainingSeconds);
        } catch (NumberFormatException ex) {
            throw new InvalidMp3FileException("Invalid MP3 file: invalid duration metadata");
        }
    }

    private String firstNonNull(String primary, String fallback) {
        return primary != null ? primary : fallback;
    }
}
