package com.mzsystems;

import java.time.LocalDateTime;

public record LogEntry(
        String ipAddress,
        LocalDateTime timestamp,
        String request,
        int statusCode,
        int size) {
}