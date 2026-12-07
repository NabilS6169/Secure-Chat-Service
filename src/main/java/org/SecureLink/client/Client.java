package org.SecureLink.client;

import org.SecureLink.model.Message;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import java.io.*;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.*;
import java.security.cert.CertificateException;
import java.time.LocalTime;

public class Client {
    private SSLContext context;
    private SSLSocket socket;
    private String username;
    private KeyStore ks;
    private String password;
    private String keyStorePath;
    private SecureRandom random;

    public Client(String keyStorePath, String password) throws GeneralSecurityException, IOException {
        this.keyStorePath = keyStorePath;
        this.password = password;
        this.random = new SecureRandom();
        initContext();
        socket = (SSLSocket)context.getSocketFactory().createSocket();
    }

    public void setUsername(String username) throws IOException {
        this.username = username;
    }

    public void initContext() throws NoSuchAlgorithmException, KeyManagementException, CertificateException, KeyStoreException, IOException {
        context = SSLContext.getInstance("TLSv1.3");
        context.init(null, getTrustManagers(), random);
    }

    public KeyStore getKeyStore() throws KeyStoreException, IOException, CertificateException, NoSuchAlgorithmException {
        ks = KeyStore.getInstance("PKCS12");

        try(FileInputStream fis = (FileInputStream) getClass().getResourceAsStream(keyStorePath)) {
            ks.load(fis, password.toCharArray());
        }
        return ks;
    }

    public TrustManager[] getTrustManagers() throws NoSuchAlgorithmException, CertificateException, KeyStoreException, IOException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX");
        trustManagerFactory.init(getKeyStore());
        return trustManagerFactory.getTrustManagers();
    }

    public InetSocketAddress getInetAddress(String ipAddress, int portNumber) throws UnknownHostException {
        return new InetSocketAddress(InetAddress.getByName(ipAddress), portNumber);
    }

    public void connect(InetSocketAddress address) throws IOException {
        socket.connect(address);
    }

    public SSLSocket getSocket() {
        return socket;
    }

    public String sendMessage(String message) {
        return "[" + LocalTime.now() + "] " + username + ": " + message;
    }
}
