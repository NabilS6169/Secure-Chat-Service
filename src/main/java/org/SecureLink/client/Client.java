package org.SecureLink.client;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import java.io.*;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.security.*;
import java.security.cert.CertificateException;

public class Client {
    private SSLContext context;
    private SSLSocket socket;
    private String username;
    private KeyStore ks;
    private String password;
    private String trustStoreName;
    private SecureRandom random;

    /**
     * @param trustStoreName - the name of the trust store resource file
     * @param password - the password of the trust store
     * @throws GeneralSecurityException
     * @throws IOException
     */
    public Client(String trustStoreName, String password) throws GeneralSecurityException, IOException {
        this.trustStoreName = trustStoreName;
        this.password = password;
        this.random = new SecureRandom();
        initContext();
        socket = (SSLSocket)context.getSocketFactory().createSocket(); // Creates an unbounded socket which will be automatically bounded when trying to connect
        socket.setEnabledProtocols(new String[]{"TLSv1.3"});
    }

    /**
     * Set's the client's username
     * @param username - a name
     * @throws IOException
     */
    public void setUsername(String username) throws IOException {
        this.username = username;
    }

    /**
     * Initialises the network protocol
     * @throws NoSuchAlgorithmException
     * @throws KeyManagementException
     * @throws CertificateException
     * @throws KeyStoreException
     * @throws IOException
     */
    public void initContext() throws NoSuchAlgorithmException, KeyManagementException, CertificateException, KeyStoreException, IOException {
        context = SSLContext.getInstance("TLSv1.3");
        context.init(null, getTrustManagers(), random);
    }

    /**
     * Loads the key store file to be accessed and read
     * @throws KeyStoreException
     * @throws IOException
     * @throws CertificateException
     * @throws NoSuchAlgorithmException
     */
    public KeyStore getKeyStore() throws KeyStoreException, IOException, CertificateException, NoSuchAlgorithmException {
        ks = KeyStore.getInstance("PKCS12");

        try(InputStream fis = getClass().getResourceAsStream(trustStoreName)) {
            ks.load(fis, password.toCharArray());
        }
        return ks;
    }

    /**
     * Returns a list of the client's trusted
     * @throws NoSuchAlgorithmException
     * @throws CertificateException
     * @throws KeyStoreException
     * @throws IOException
     */
    public TrustManager[] getTrustManagers() throws NoSuchAlgorithmException, CertificateException, KeyStoreException, IOException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX");
        trustManagerFactory.init(getKeyStore());
        return trustManagerFactory.getTrustManagers();
    }

    /**
     * Returns an InetSocketAddress object with the specified parameters
     * @param ipAddress - host address to connect with
     * @param portNumber - port number at which to connect
     * @throws UnknownHostException
     */
    public InetSocketAddress getInetAddress(String ipAddress, int portNumber) throws UnknownHostException {
        return new InetSocketAddress(InetAddress.getByName(ipAddress), portNumber);
    }

    /**
     * Connects to the specified socket address
     * @param address The socket address
     * @throws IOException
     */
    public void connect(InetSocketAddress address) throws IOException {
        socket.connect(address);
    }

    /**
     * Returns the client's socket
     */
    public SSLSocket getSocket() {
        return socket;
    }

    /**
     * Returns the username of the client
     */
    public String getUsername() {
        return username;
    }
}
