package org.SecureLink.server;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class ClientManager {
    private static ClientManager instance;
    private final Set<ClientHandler> clients; // Contains all the connected client

    private ClientManager() {
        clients = ConcurrentHashMap.newKeySet();
    }

    /**
     * Adds the specified client to the managing list
     * @param client
     */
    public void addClient(ClientHandler client) {
        clients.add(client);
    }

    /**
     * Removes the specified client from the managing list
     * @param client
     */
    public void removeClient(ClientHandler client) {
        clients.remove(client);
    }

    public Set<ClientHandler> getClients() {
        return clients;
    }

    public void broadcastToClients(String message) {
        for (ClientHandler client: clients) {
            client.sendMessage(message);
        }
    }
    /**
     * Return the class instance
     */
    public static ClientManager getInstance() {
        if (instance == null) {
            instance = new ClientManager();
        }

        return instance;
    }
}
