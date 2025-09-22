# Java Command-Line Log Analyzer

A lightweight, dependency-free Java tool for parsing and analyzing web server access logs.

## Features

- Parses log files to extract IP addresses, timestamps, request details, and status codes
- Calculates key metrics:
  - Total number of requests
  - Count of unique IP addresses
  - Top N most requested URLs
  - Status code distribution
- Gracefully handles malformed log entries

## Building the Project

This project uses Apache Maven for build management.

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Meshach-zm/log-analyzer.git
   cd log-analyzer
   ```

2. **Build the executable JAR:**
   ```bash
   mvn clean package
   ```
   This creates an executable JAR file at `target/log-analyzer-1.0.0-jar-with-dependencies.jar`.

## Usage

Run the application from your terminal with the path to a log file:

```bash
java -jar target/log-analyzer-1.0.0-jar-with-dependencies.jar src/main/resources/access.log
```

### Example Output

```
--- Log Analysis Report ---
Total Requests: 8
Unique IP Addresses: 4

Top 3 Most Requested URLs:
- /home (3 times)
- /products (1 times)
- /about (1 times)

Status Code Distribution:
- 404: 1 times
- 200: 7 times
-------------------------
```

## Running Tests

To run the unit tests:

```bash
mvn test
```