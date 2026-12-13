package org.SecureLink.client;

import org.SecureLink.model.Message;

import javax.net.ssl.SSLSocket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class SendThread implements Runnable {
    private SSLSocket socket;
    String username;

    public SendThread(SSLSocket socket, String username) {
        this.socket = socket;
        this.username = username;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {

            String inputLine;
            inputLine = in.readLine();

            // Create message
            String message = new Message(username, inputLine).formatToString();

            // Send message
            out.println(message);

        } catch (IOException exception) {
            exception.getMessage();
        }
     }
}
