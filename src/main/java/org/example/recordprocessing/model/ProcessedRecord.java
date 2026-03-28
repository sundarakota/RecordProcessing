package org.example.recordprocessing.model;

import java.time.LocalDateTime;

/**
 * A record representing processed data.
 * Demonstrates records with LocalDateTime field.
 */
public record ProcessedRecord(
        Long id,
        String data,
        String status,
        LocalDateTime processedAt
) {
}

