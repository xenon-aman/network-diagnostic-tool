
package com.aman.netdiag;

import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

public class PortChecker {
    public static void check(String host) {
        int[] ports = {22, 80, 443, 3306};

        for (int port : ports) {
            long start = System.currentTimeMillis();

            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(host, port), 2000);
                long time = System.currentTimeMillis() - start;
                System.out.println("Port " + port + ": OPEN (" + time + " ms)");
            } catch (SocketTimeoutException e) {
                System.out.println("Port " + port + ": TIMEOUT");
            } catch (ConnectException e) {
                System.out.println("Port " + port + ": CLOSED or unreachable");
            } catch (UnknownHostException e) {
                System.out.println("Could not find " + host);
                return;
            } catch (IOException e) {
                System.out.println("Port " + port + ": ERROR - " + e.getMessage());
            }
        }
    }
}