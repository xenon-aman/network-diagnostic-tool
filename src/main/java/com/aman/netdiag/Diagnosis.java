
package com.aman.netdiag;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Diagnosis {
    public static void run(String host) {
        boolean dns = resolves(host);
        boolean internet = portOpen("1.1.1.1", 443); // a well-known public server
        boolean web = dns && (portOpen(host, 80) || portOpen(host, 443));
        String pingText = dns ? ping(host) : "";
        String average = find(pingText, "Average = (\\d+)ms");
        String loss = find(pingText, "(\\d+)% loss");
        boolean replied = !average.equals("N/A");

        String verdict;
        if (!dns) {
            verdict = internet ? "Likely a wrong name or a DNS problem."
                    : "Likely no internet connection.";
        } else if (web) {
            if (!replied) verdict = "Web port is open. Ping is probably blocked.";
            else if (!loss.equals("0")) verdict = "Reachable, but some ping packets were lost.";
            else verdict = "No problem found.";
        } else if (replied) {
            verdict = "Host replies to ping, but ports 80 and 443 did not connect.";
        } else {
            verdict = internet ? "Host may be down or blocking connections."
                    : "Check your internet connection.";
        }

        String report = "Network Diagnostic Report\n"
                + "Time: " + LocalDateTime.now() + "\n"
                + "Host: " + host + "\n"
                + "DNS: " + (dns ? "OK" : "FAILED") + "\n"
                + "Internet check: " + (internet ? "OK" : "FAILED") + "\n"
                + "Web ports (80/443): " + (web ? "OPEN" : "NOT CONNECTED") + "\n"
                + "Average ping (ms): " + average + "\n"
                + "Packet loss (%): " + loss + "\n"
                + "Diagnosis: " + verdict + "\n";

        System.out.println("\n" + report);

        try {
            Files.writeString(Path.of("report.txt"), report);
            System.out.println("Saved to report.txt");
        } catch (IOException e) {
            System.out.println("Could not save report: " + e.getMessage());
        }
    }

    private static boolean resolves(String host) {
        try {
            InetAddress.getByName(host);
            return true;
        } catch (UnknownHostException e) {
            return false;
        }
    }

    private static boolean portOpen(String host, int port) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), 2000);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private static String ping(String host) {
        try {
            Process process = new ProcessBuilder("ping", "-n", "4", host)
                    .redirectErrorStream(true)
                    .start();
            String output = new String(process.getInputStream().readAllBytes());
            process.waitFor();
            return output;
        } catch (IOException e) {
            return "";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "";
        }
    }

    private static String find(String text, String regex) {
        Matcher matcher = Pattern.compile(regex).matcher(text);
        return matcher.find() ? matcher.group(1) : "N/A";
    }
}