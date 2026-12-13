package org.SecureLink.client;

import javax.net.ssl.SSLSocket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RecieveThread implements Runnable {
    private SSLSocket socket;

    public RecieveThread(SSLSocket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())))
        {
                String inputLine;

                // Get message sent by the server
                while (!socket.isClosed() && (inputLine = in.readLine()) != null) {

                    // Display the message
                    System.out.println(inputLine);
                }
        } catch (IOException exception) {
            exception.getMessage();
        }
    }
}
