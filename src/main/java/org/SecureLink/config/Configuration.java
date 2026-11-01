package org.SecureLink.config;

import org.SecureLink.config.Cryptography;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import java.security.*;

public final class Configuration {
    private static Configuration instance;
    private SSLContext context;
    private KeyManagerFactory keyManagerFactory;
    private TrustManagerFactory trustManagerFactory;
    private final SecureRandom random;
    private Cryptography crypto;

    private Configuration(Cryptography crypto) {
        this.crypto = crypto;
        initKeyManagerFactory();
        initTrustManagerFactory();
        random = new SecureRandom();

        try {
            context = SSLContext.getInstance("TLSv1.3");
            context.init(keyManagerFactory.getKeyManagers(), trustManagerFactory.getTrustManagers(), random);
        } catch (NullPointerException | NoSuchAlgorithmException | KeyManagementException exception) {
            System.err.println("Context failed to initialise" + exception.getMessage());
        }
    }

    private void initKeyManagerFactory() {
        try {
            keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            keyManagerFactory.init(crypto.getKeyStore(), crypto.getPassword().toCharArray());
        } catch (NoSuchAlgorithmException | KeyStoreException | UnrecoverableKeyException e) {
            e.printStackTrace();
        }
    }

    private void initTrustManagerFactory() {
        try {
            trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(crypto.getKeyStore());
        } catch (NoSuchAlgorithmException | KeyStoreException exception) {
            System.err.println("Failed to create trust manager factory");
        }
    }

    /**
     * Returns the instance for the object
     * @param crypto The cryptography object holding key store and its password
     * @return
     */
    public static Configuration getInstance(Cryptography crypto) {
        if (instance == null) {
            instance = new Configuration(crypto);
        }

        return instance;
    }

    /**
     * Returns the SSLContext to be used for communication configuration for both server and sockets
     * @return
     */
    public SSLContext getContext() {
        return context;
    }

}
