package org.SecureLink.server;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLSocket;
import java.io.IOException;
import java.security.*;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static java.lang.Integer.parseInt;

public class ServerMain {
    private Server server;
    private ExecutorService pool;

    public void main(String[] args) throws IOException, UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException, KeyManagementException {

        /**
         * Initialise a server instance
         */

        // Change the parameters here
        server = Server.getInstance("/keystore.p12", "admin123");

        //Get server socket
        SSLServerSocket serverSocket = server.getServerSocket();

        System.out.println("Secure server socket has been initialised");
        System.out.println("Listening on port: " + Integer.toString(serverSocket.getLocalPort()));

        //Start thread pool for handling multiple socket connections from clients
        pool = Executors.newVirtualThreadPerTaskExecutor();

        // Keep listening
        while (true) {
            //Receive client connections
            SSLSocket client = (SSLSocket)serverSocket.accept();

            //Create new thead for incoming connection
            pool.execute(new ClientHandler(client));
        }
    }
}
