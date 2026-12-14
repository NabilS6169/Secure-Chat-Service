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
    BufferedReader in;

    public SendThread(SSLSocket socket, String username, BufferedReader in) {
        this.socket = socket;
        this.username = username;
        this.in = in;
    }

    @Override
    public void run() {
        try (
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        ) {
            String inputLine;

            while((inputLine = in.readLine()) != null) {

                // Ignore messages that are blank from pressing the "Enter" key
                if (inputLine.isBlank()) continue;

                // Create message
                String message = new Message(username, inputLine).formatToString();

                // Send message
                out.println(message);
            }

        } catch (IOException exception) {
            exception.getMessage();
        }
     }
}
