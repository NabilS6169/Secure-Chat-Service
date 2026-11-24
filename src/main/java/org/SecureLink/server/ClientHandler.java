package org.SecureLink.server;

import javax.net.ssl.SSLSocket;
import java.io.*;
import java.time.LocalTime;

public class ClientHandler implements Runnable {
    private final SSLSocket socket;
    private PrintWriter out;
    private BufferedReader in;

    public ClientHandler (SSLSocket socket) throws IOException {
        this.socket = socket;

        this.socket.addHandshakeCompletedListener(event -> {
            System.out.println("[" + LocalTime.now() + "] " + "Finished handshaking with a client");
            ClientManager.getInstance().addClient(this);
        });

        this.socket.startHandshake();

        // Initialise socket input and output streams to send and receive messages
        in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    @Override
    public void run() {
        try {
            // Receive messages from client using the socket's input stream
            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                // Broadcast messages received from this socket to the rest of the clients
                ClientManager.getInstance().broadcastToClients(inputLine);
            }
        } catch (IOException e) {
            e.getMessage();
        } finally {
            // Close socket connection
            shutdown();
            ClientManager.getInstance().removeClient(this);
        }
    }

    /**
     * Sends the specified message to the client
     * @param message
     */
    public void sendMessage(String message) {
        out.write(message);
    }

    public void shutdown() {
        try {
            socket.close();
        } catch (IOException exception) {
            exception.getMessage();
        }
    }
}
