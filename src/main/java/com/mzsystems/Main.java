package com.mzsystems;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java -jar log-analyzer.jar <path_to_log_file>");
            return;
        }

        try {
            Path logFile = Paths.get(args[0]);
            LogParser parser = new LogParser();
            List<LogEntry> entries = parser.parse(logFile);

            LogAnalyzer analyzer = new LogAnalyzer(entries);

            System.out.println("--- Log Analysis Report ---");
            System.out.println("Total Requests: " + analyzer.getTotalRequests());
            System.out.println("Unique IP Addresses: " + analyzer.getUniqueIpCount());

            System.out.println("\nTop 3 Most Requested URLs:");
            analyzer.getTopUrls(3)
                    .forEach(entry -> System.out.printf("- %s (%d times)%n", entry.getKey(), entry.getValue()));

            System.out.println("\nStatus Code Distribution:");
            analyzer.getStatusCodeCounts().forEach((code, count) -> System.out.printf("- %d: %d times%n", code, count));
            System.out.println("-------------------------");

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}