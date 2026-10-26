package org.SecureLink.server;

import java.io.IOException;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;

/* Singleton class to ensure only one instance of the object is used */

public final class Server {
    private static Server instance;
    private static final int port = 51287;
    private static SSLServerSocket serverSocket;

    private Server() {    // Creates a secure server socket with TLS implementation
        try {
            SSLServerSocketFactory serverFactory = (SSLServerSocketFactory)SSLServerSocketFactory.getDefault();
            serverSocket = (SSLServerSocket)serverFactory.createServerSocket(port);
        } catch (IOException exception) {
            System.err.println("Invalid port number");
        }
    }

    /**
     * Retrieves a class instance to operate on
     *
     * @return Server
     */
    public static Server getInstance() {
        if (instance == null) {
            instance = new Server();
        }

        return instance;
    }

    /**
     * Retrieves the server socket
     *
     * @return SSLServerSocket
     */
    public SSLServerSocket getServerSocket() {
        return serverSocket;
    }
}
