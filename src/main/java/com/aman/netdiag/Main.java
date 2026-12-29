package com.aman.netdiag;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Network Diagnostic Tool ===");
            System.out.println("1. DNS lookup");
            System.out.println("2. Check ports");
            System.out.println("3. Ping a host");
            System.out.println("4. Full diagnosis");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter a website name (like google.com): ");
                    String host = scanner.nextLine().trim();
                    if (host.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                    } else {
                        DnsChecker.lookup(host);
                    }
                }
                case "2" -> {
                    System.out.print("Enter a host name: ");
                    String host = scanner.nextLine().trim();
                    if (host.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                    } else {
                        PortChecker.check(host);
                    }
                }
                case "3" -> {
                    System.out.print("Enter a host name: ");
                    String host = scanner.nextLine().trim();
                    if (host.isEmpty() || host.startsWith("-")) {
                        System.out.println("Enter a valid name.");
                    } else {
                        PingChecker.ping(host);
                    }
                }
                case "4" -> {
                    System.out.print("Enter a host name: ");
                    String host = scanner.nextLine().trim();
                    if (host.isEmpty() || host.startsWith("-")) {
                        System.out.println("Enter a valid name.");
                    } else {
                        Diagnosis.run(host);
                    }
                }
                case "0" -> running = false;
                default -> System.out.println("Invalid choice, try again.");
            }
        }

        System.out.println("Goodbye!");
        scanner.close();
    }
}
