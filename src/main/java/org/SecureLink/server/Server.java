package org.SecureLink.server;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.*;
import java.security.cert.CertificateException;
import javax.net.ssl.*;

public final class Server {
    private static Server instance;
    private final int port = 51287;
    private SSLServerSocket serverSocket;
    private SSLContext context;
    private SecureRandom random;
    private String keyStoreName;
    private String password;
    private KeyStore ks;

    private Server(String keyStoreName, String password) throws UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException, KeyManagementException, IOException {
        random = new SecureRandom();
        this.keyStoreName = keyStoreName;
        this.password = password;
        initContext();
        serverSocket = (SSLServerSocket)context.getServerSocketFactory().createServerSocket(port);
        serverSocket.setEnabledProtocols(new String[]{"TLSv1.3"});
    }

    public KeyStore getKeyStore() throws KeyStoreException {
        ks = KeyStore.getInstance("PKCS12");

        try (InputStream fis = getClass().getResourceAsStream(keyStoreName)) {
            ks.load(fis, password.toCharArray());
        } catch (IOException | CertificateException | NoSuchAlgorithmException exception) {
            exception.getMessage();
        }
        return ks;
    }

    public KeyManager[] getKeyMangers() throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableKeyException {
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance("PKIX");

        keyManagerFactory.init(getKeyStore(), password.toCharArray());

        return keyManagerFactory.getKeyManagers();
    }

    /**
     * Initialises the network protocol
     */
    public void initContext() throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException, KeyManagementException {
        context = SSLContext.getInstance("TLSv1.3");
        /**
         * Server only needs to provide its credentials through public keys for authentication
         */
        context.init(getKeyMangers(), null, random);
    }

    /**
     * Returns the class instance for a Server
     * @param keyStoreName - the name of the key store file
     * @param password - the key store password
     * @return
     */
    public static Server getInstance(String keyStoreName, String password) throws UnrecoverableKeyException, NoSuchAlgorithmException, KeyStoreException, KeyManagementException, IOException {
        if (instance == null) {
            instance = new Server(keyStoreName, password);
        }

        return instance;
    }

    /**
     * Retrieves the server socket
     */
    public SSLServerSocket getServerSocket() {
        return serverSocket;
    }
}
