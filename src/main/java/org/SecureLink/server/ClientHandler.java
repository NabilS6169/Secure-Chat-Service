package org.SecureLink.server;

import javax.net.ssl.SSLSocket;
import java.io.*;
import java.time.LocalTime;

public class ClientHandler implements Runnable {
    private final SSLSocket socket;
    private final PrintWriter out;

    public ClientHandler (SSLSocket socket) throws IOException {
        this.socket = socket;

        //Logs when handshaking finishes
        this.socket.addHandshakeCompletedListener(event -> {
            System.out.println("[" + LocalTime.now() + "] " + "Finished handshaking with a client");
            ClientManager.getInstance().addClient(this);
        });

        this.out = new PrintWriter(this.socket.getOutputStream(), true);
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
                // Broadcast messages received from this socket to the rest of the clients
                ClientManager.getInstance().broadcastToClients(inputLine);
            }
        } catch (IOException e) {
            e.getMessage();
        } finally {
            ClientManager.getInstance().removeClient(this);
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
