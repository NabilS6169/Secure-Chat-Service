package org.SecureLink.config;

import org.SecureLink.config.crypto.Crypto;

import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;

public class Configuration {
    private static KeyManagerFactory keyManagerFactory;
    private static TrustManagerFactory trustManagerFactory;
    private static SecureRandom random;
    private static Crypto settings;

    public Configuration(Crypto crypto) {
        initKeyManagerFactory();
        initTrustManagerFactory();
        random = new SecureRandom();
        settings = crypto;
    }

    private static void initKeyManagerFactory() {
        try {
            keyManagerFactory = KeyManagerFactory.getInstance("PKIX");
            keyManagerFactory.init(settings.getKeyStore(), settings.getPassword());
        } catch (NoSuchAlgorithmException | KeyStoreException | UnrecoverableKeyException exception) {
            System.err.println("Failed to create key manager factory");
        }
    }

    private static void initTrustManagerFactory() {
        try {
            trustManagerFactory = TrustManagerFactory.getInstance("PKIX");
            trustManagerFactory.init(settings.getKeyStore());
        } catch (NoSuchAlgorithmException | KeyStoreException exception) {
            System.err.println("Failed to create trust manager factory");
        }
    }

    public KeyManager[] getKeyManagers() {
        return keyManagerFactory.getKeyManagers();
    }

    public TrustManager[] getTrustManagers() {
        return trustManagerFactory.getTrustManagers();
    }

    public SecureRandom getRandom() {
        return random;
    }
}
