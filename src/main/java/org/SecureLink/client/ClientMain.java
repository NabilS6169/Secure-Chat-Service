package org.SecureLink.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.security.GeneralSecurityException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ClientMain {
    public static void main(String[] args) throws GeneralSecurityException, IOException, InterruptedException {
        Client client = new Client("truststore.p12", "admin123");
        InetSocketAddress address;
        boolean keepalive = true;

        // Input for connection address and client username
        try (BufferedReader in = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Please type in a username");
            String username = in.readLine();
            client.setUsername(username);
            System.out.println("Please enter the ip address to connect at");
            String ipAddress = in.readLine();
            System.out.println("Please enter the port you want to connect at");
            int port = Integer.parseInt(in.readLine());
            address = client.getInetAddress(ipAddress, port);
        }

        // Connect client socket to server socket
        client.connect(address);

        // Begin handshake to mutually agree on communication protocol
        client.getSocket().startHandshake();

        /*
        Do while running
        - Get server socket output stream to write to send messages to the server
        - Get server socket input stream to receive messages from the server
        - Get terminal inputs for text messages entered
         */

        // Start separate threads to allow simultaneous communication
        Thread receiver = new Thread(new RecieveThread(client.getSocket()));
        receiver.start();

        Thread send = new Thread(new SendThread(client.getSocket(), client.getUsername()));
        send.start();

        receiver.join();
    }
}
