package org.SecureLink.config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

public final class Cryptography {
    private static Cryptography instance;
    private KeyStore ks;
    private final String keyStoreName;
    private String password;

    private Cryptography(String keyStoreName, String password) {
        this.keyStoreName = keyStoreName;
        this.password = password;

        try {
            ks = KeyStore.getInstance("PKCS12");
        } catch (KeyStoreException exception) {
            throw new RuntimeException(exception);
        }

        try (InputStream fis = getClass().getResourceAsStream("/".concat(keyStoreName))) {
            ks.load(fis, this.password.toCharArray());
        } catch (IOException | NoSuchAlgorithmException | CertificateException exception) {
            throw new RuntimeException(exception);
        }
    }

    /**
     * Returns the object instance with the specified paremeters
     *
     * @param keyStoreName name of the key store file
     * @param password     key store password
     * @return
     */
    public static Cryptography getInstance(String keyStoreName, String password) {
        if (instance == null) {
            instance = new Cryptography(keyStoreName, password);
        }

        return instance;
    }

    /**
     * Returns the keystore password
     *
     * @return password
     */
    public String getPassword() {
        return password;
    }

    public KeyStore getKeyStore() {
        return ks;
    }
}
