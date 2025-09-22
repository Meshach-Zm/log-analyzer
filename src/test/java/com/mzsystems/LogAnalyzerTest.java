package com.mzsystems;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LogAnalyzerTest {

    private LogAnalyzer analyzer;

    @BeforeEach
    void setUp() {
        List<LogEntry> testEntries = List.of(
                new LogEntry("1.1.1.1", LocalDateTime.now(), "GET /home HTTP/1.1", 200, 100),
                new LogEntry("2.2.2.2", LocalDateTime.now(), "GET /about HTTP/1.1", 200, 100),
                new LogEntry("1.1.1.1", LocalDateTime.now(), "GET /home HTTP/1.1", 200, 100),
                new LogEntry("3.3.3.3", LocalDateTime.now(), "GET /contact HTTP/1.1", 404, 100),
                new LogEntry("1.1.1.1", LocalDateTime.now(), "POST /contact HTTP/1.1", 200, 100));
        analyzer = new LogAnalyzer(testEntries);
    }

    @Test
    void testGetTotalRequests() {
        assertEquals(5, analyzer.getTotalRequests());
    }

    @Test
    void testGetUniqueIpCount() {
        assertEquals(3, analyzer.getUniqueIpCount());
    }

    @Test
    void testGetTopUrls() {
        var topUrls = analyzer.getTopUrls(2);
        assertEquals(2, topUrls.size());
        assertEquals("/home", topUrls.get(0).getKey());
        assertEquals(2L, topUrls.get(0).getValue());
    }
}