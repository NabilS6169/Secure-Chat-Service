package org.SecureLink.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws IOException {

        int portNumber = 43221;
        String hostName = "localhost";

        try (
            Socket socket = new Socket(hostName, portNumber);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            BufferedReader userInput = new BufferedReader(
                new InputStreamReader(System.in))
        ) {
            String message;

            while ((message = userInput.readLine()) != null) {
                out.println(message);
                System.out.println("Server: " + in.readLine());
            }
        }
    }
}
