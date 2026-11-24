package org.SecureLink.client;

import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

public class ClientMain {
    public static void main(String[] args) {
        Client client = new Client();

        try (BufferedReader input = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Please enter a username");
            client.setUsername(input.readLine());
            System.out.println("Please enter the IP Address you want to connect to");
            String ipAddress = input.readLine();
            System.out.println("Please enter the port you want to connect to");
            int port = Integer.parseInt(input.readLine());

            client.connect(client.getConnectionEndpoint(ipAddress, port));
            client.getSocket().addHandshakeCompletedListener(event -> {
                System.out.println("Connected to server");
            });
            client.getSocket().startHandshake();
        } catch (IOException exception) {
            exception.getMessage();
        }

        while (client.getSocket().isConnected()) {
            try (BufferedReader in = client.getInputStream()) {
                String inputLine;
                while (inputLine = in.readLine() != null) {
                    System.out.println(inputLine);
                }
            } catch (IOException exception) {

            }
            String inputLine;

        }

    }
}
