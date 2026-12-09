package com.example.resourceservice.service;

import com.example.resourceservice.exception.InvalidCsvException;
import com.example.resourceservice.exception.InvalidIdException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Component;

/**
 * Validates and parses positive integer IDs and CSV ID lists.
 */
@Component
public class IdValidator {

    private static final int MAX_CSV_LENGTH = 200;

    public Long parsePositiveId(String rawId) {
        Long parsed = tryParsePositiveLong(rawId);
        if (parsed == null) {
            throw new InvalidIdException("Invalid value '" + rawId + "' for ID. Must be a positive integer");
        }
        return parsed;
    }

    public List<Long> parseCsvIds(String csv) {
        if (csv == null || csv.isEmpty()) {
            throw new InvalidCsvException("CSV string must not be empty");
        }
        if (csv.length() > MAX_CSV_LENGTH) {
            throw new InvalidCsvException(
                    "CSV string is too long: received " + csv.length()
                            + " characters, maximum allowed is " + MAX_CSV_LENGTH
            );
        }
        String[] tokens = csv.split(",", -1);
        Set<Long> uniqueIds = new LinkedHashSet<>();
        for (String token : tokens) {
            Long parsed = tryParsePositiveLong(token);
            if (parsed == null) {
                throw new InvalidCsvException(
                        "Invalid ID format: '" + token + "'. Only positive integers are allowed"
                );
            }
            uniqueIds.add(parsed);
        }
        return new ArrayList<>(uniqueIds);
    }

    private Long tryParsePositiveLong(String value) {
        if (value == null || !value.matches("\\d+")) {
            return null;
        }
        try {
            long parsed = Long.parseLong(value);
            return parsed > 0 ? parsed : null;
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
