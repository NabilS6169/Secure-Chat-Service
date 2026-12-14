package org.SecureLink.server;

import javax.net.ssl.SSLSocket;
import java.io.*;
import java.time.LocalTime;

public class ClientHandler implements Runnable {
    private final SSLSocket socket;
    private final PrintWriter out;
    private final RateLimiter rateLimiter = new RateLimiter();

    public ClientHandler (SSLSocket socket) throws IOException {
        this.socket = socket;

        // Logs when handshaking finishes
        this.socket.addHandshakeCompletedListener(event -> {
            System.out.println("[" + LocalTime.now() + "] " + "Connected established with a client and handshake completed");
            ClientManager.getInstance().addClient(this);
        });

        this.out = new PrintWriter(this.socket.getOutputStream(), true);

        // Begin handshake to mutually agree on protocol to secure communications with client
        this.socket.startHandshake();
    }

    @Override
    public void run() {
        try (
                // Initialise socket input to receive messages and close when there is no inputs
                BufferedReader in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
                ) {

            // Receive messages from client using the socket's input stream
            String inputLine;

            while ((inputLine = in.readLine()) != null) {

                // If client exceeds rate limit warn user and ignore the message
                if (!rateLimiter.isRateComplaint()) {
                    out.println("Please slow down you are exceeding the rate limit for messages");
                    continue;
                }

                // Broadcast messages received from this socket to the rest of the clients
                ClientManager.getInstance().broadcastToClients(inputLine);

                System.out.println(inputLine);
            }
        } catch (IOException e) {
            // Exceptions here are likely to be network related issues in this case the connection between the client has been lost
            e.getMessage();
        } finally {
            // Remove the disconnected client from the list of clients being managed
            ClientManager.getInstance().removeClient(this);
            System.out.println("Client disconnected from server");
        }
    }

    /**
     * Sends the specified message to the client
     * @param message
     */
    public synchronized void sendMessage(String message) {
        out.println(message);
    }

}
