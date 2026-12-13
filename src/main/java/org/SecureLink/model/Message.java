package org.SecureLink.model;

import java.time.LocalTime;

public class Message {
    private String username;
    private String message;
    private String timestamp;

    public Message(String username, String message) {
        timestamp = LocalTime.now().toString();
        this.username = username;
        this.message = message;
    }

    /**
     * Formats the message to a string type to be used for PrintWriter
     */
    public String formatToString() {
        return "[" + timestamp + "]" + username + ": " + message;
    }
}
