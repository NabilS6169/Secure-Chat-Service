package org.SecureLink.config;

import javax.net.ssl.SSLContext;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

public final class Context {
    private static Context instance;
    private static SSLContext context;
    private final Configuration config;

    private Context(Configuration cfg) {
        config = cfg;
        try {
            context = SSLContext.getInstance("TLSv1.3");
            context.init(config.getKeyManagers(), config.getTrustManagers(), config.getRandom());
        } catch (NullPointerException | NoSuchAlgorithmException | KeyManagementException exception) {
            System.err.println("Context failed to initialise" + exception.getMessage());
        }
    }

    /**
     * Returns a context object instance to use for socket communication
     *
     * @param cfg the configuration object
     * @return context
     */
    public static Context getInstance(Configuration cfg) {
        if (instance == null) {
            instance = new Context(cfg);
        }
        return instance;
    }
}
