package com.aman.netdiag;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PingChecker {
    public static void ping(String host) {
        try {
            ProcessBuilder builder = new ProcessBuilder("ping", "-n", "4", host);
            builder.redirectErrorStream(true);
            Process process = builder.start();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }

            int result = process.waitFor();
            System.out.println(result == 0 ? "Result: got a reply" : "Result: ping failed");
        } catch (IOException e) {
            System.out.println("Could not run ping: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Ping was interrupted.");
        }
    }
}