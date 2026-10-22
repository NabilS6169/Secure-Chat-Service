package org.SecureLink.server;

import java.io.IOException;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;

public class Server {
    private static final int port = 51287;
    private static SSLServerSocket serverSocket;

    public Server() throws IOException {    // Creates a secure server socket with TLS implementation
        SSLServerSocketFactory serverFactory = (SSLServerSocketFactory)SSLServerSocketFactory.getDefault();
        serverSocket = (SSLServerSocket)serverFactory.createServerSocket(port);
    }
}