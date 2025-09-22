package com.mzsystems;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LogAnalyzer {
    private final List<LogEntry> logEntries;

    public LogAnalyzer(List<LogEntry> logEntries) {
        this.logEntries = logEntries;
    }

    public long getTotalRequests() {
        return logEntries.size();
    }

    public long getUniqueIpCount() {
        return logEntries.stream()
                .map(LogEntry::ipAddress)
                .distinct()
                .count();
    }

    public List<Map.Entry<String, Long>> getTopUrls(int limit) {
        return logEntries.stream()
                .map(entry -> entry.request().split(" ")[1]) // Extract URL from "GET /url HTTP/1.1"
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    public Map<Integer, Long> getStatusCodeCounts() {
        return logEntries.stream()
                .collect(Collectors.groupingBy(LogEntry::statusCode, Collectors.counting()));
    }
}