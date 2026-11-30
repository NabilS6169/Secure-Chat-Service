package org.SecureLink.server;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLSocket;
import java.io.IOException;
import java.security.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServerMain {
    private Server server;
    private ExecutorService pool;

    public void main(String[] args) throws IOException, UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException, KeyManagementException {

        /**
         * Initialise a server instance
         */
        server = Server.getInstance(".keystore.p12", "admin123");

        //Get server socket
        SSLServerSocket serverSocket = server.getServerSocket();

        System.out.println("Secure server socket has been initialised");
        System.out.printf("Listening on port: %d", serverSocket.getLocalPort(), "\n");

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
