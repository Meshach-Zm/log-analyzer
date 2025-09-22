package com.mzsystems;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LogParserTest {

    @Test
    void testParseValidLogFile() throws IOException {
        // Create a temporary log file for testing
        Path tempFile = Files.createTempFile("testlog", ".log");
        Files.writeString(tempFile,
                "127.0.0.1 - - [22/Sep/2025:10:15:45 +0200] \"GET /home HTTP/1.1\" 200 1584\n" +
                        "192.168.1.1 - - [22/Sep/2025:10:16:01 +0200] \"POST /api/data HTTP/1.1\" 404 121");

        LogParser parser = new LogParser();
        List<LogEntry> entries = parser.parse(tempFile);

        assertEquals(2, entries.size());
        assertEquals("127.0.0.1", entries.get(0).ipAddress());
        assertEquals(404, entries.get(1).statusCode());

        Files.delete(tempFile);
    }
}