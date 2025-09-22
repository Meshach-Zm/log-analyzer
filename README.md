# Java Command-Line Log Analyzer

A lightweight, dependency-free Java tool to parse and analyze web server access logs.

## Features

- Parses log files to extract IP, timestamp, request details, and status code.
- Calculates key metrics:
  - Total number of requests
  - Count of unique IP addresses
  - Top N most requested URLs
  - A distribution of status codes
- Gracefully handles malformed log entries.

## How to Build

This project uses Apache Maven.

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/Meshach-zm/log-analyzer.git](https://github.com/Meshach-zm/log-analyzer.git)
    cd log-analyzer
    ```

2.  **Build the executable JAR:**
    ```bash
    mvn clean package
    ```
    This will create an executable JAR file in the `target/` directory named `log-analyzer-1.0.0-jar-with-dependencies.jar`.

## How to Run

Run the application from your terminal, providing the path to a log file as an argument.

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

## How to Run Tests

To run the included unit tests:

```bash
mvn test
```