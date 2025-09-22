package com.mzsystems;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LogParser {

    // Example log format: 127.0.0.1 - - [22/Sep/2025:10:15:45 +0200] "GET /home
    // HTTP/1.1" 200 1584
    private static final Pattern LOG_PATTERN = Pattern.compile(
            "^(\\S+) - - \\[(\\S+ \\S+)\\] \"(\\S+ \\S+ \\S+)\" (\\d{3}) (\\d+)$");

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MMM/yyyy:HH:mm:ss Z",
            Locale.ENGLISH);

    public List<LogEntry> parse(Path filePath) throws IOException {
        try (Stream<String> lines = Files.lines(filePath)) {
            return lines.map(this::parseLine)
                    .filter(java.util.Objects::nonNull)
                    .collect(Collectors.toList());
        }
    }

    private LogEntry parseLine(String line) {
        Matcher matcher = LOG_PATTERN.matcher(line);
        if (!matcher.matches()) {
            // Log a warning or handle malformed lines
            System.err.println("Skipping malformed line: " + line);
            return null;
        }

        try {
            String ipAddress = matcher.group(1);
            LocalDateTime timestamp = LocalDateTime.parse(matcher.group(2), DATE_TIME_FORMATTER);
            String request = matcher.group(3);
            int statusCode = Integer.parseInt(matcher.group(4));
            int size = Integer.parseInt(matcher.group(5));

            return new LogEntry(ipAddress, timestamp, request, statusCode, size);
        } catch (Exception e) {
            System.err.println("Error parsing line: " + line);
            return null;
        }
    }
}