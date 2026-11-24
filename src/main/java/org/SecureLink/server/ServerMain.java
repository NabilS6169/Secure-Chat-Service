package org.SecureLink.server;

import org.SecureLink.config.Configuration;
import org.SecureLink.config.Cryptography;

import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLSocket;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Security;
import java.time.LocalTime;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServerMain {
    private static Configuration configuration;
    private static Cryptography cryptography;
    private static Server server;
    private ExecutorService pool;

    public void main(String[] args) throws IOException {
        // Load all required configurations
        cryptography = Cryptography.getInstance(".keystore.p12", "admin123");
        configuration = Configuration.getInstance(cryptography);

        //Set up server
        server = Server.getInstance(configuration);
        SSLServerSocket serverSocket = server.getServerSocket();
        System.out.println("Secure server socket has been initialised");
        System.out.printf("Listening on port: %d", serverSocket.getLocalPort());

        pool = Executors.newVirtualThreadPerTaskExecutor();

        while (true) {
            //Receive client connections
            SSLSocket client = (SSLSocket)serverSocket.accept();

            pool.execute(new ClientHandler(client));
            ClientManager.getInstance().getClients()
        }
    }
}
