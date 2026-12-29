# Network Diagnostic Tool

A Java console tool that checks common network problems.

## Features
- DNS lookup
- Port check (22, 80, 443, 3306)
- Ping, with response time and packet loss
- Full diagnosis, saved to report.txt

## Tech
Java, Sockets, ProcessBuilder, Maven

## How to run
Open in IntelliJ IDEA and run Main.java.

## Limitations
- Ping parsing expects English-language Windows
- Only TCP ports are checked
- The diagnosis is a likely cause, not a guaranteed one