package com.aman.netdiag;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class DnsChecker {
    public static void lookup(String host) {
        try {
            InetAddress[] addresses = InetAddress.getAllByName(host);
            System.out.println("IP addresses for " + host + ":");
            for (InetAddress address : addresses) {
                System.out.println("  " + address.getHostAddress());
            }
        } catch (UnknownHostException e) {
            System.out.println("Could not find " + host + ". Check the name or your internet.");
        }
    }
}