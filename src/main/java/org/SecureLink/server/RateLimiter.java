package org.SecureLink.server;

// Utility class for server
public class RateLimiter {

    // Max number of allowed messages per timer count
    private static final int max_msg = 10;
    private static final long timer = 500000000; // Convert to nanoseconds for consistent comparison
    private int currentMsgCount;
    private long elapsedTime;

    public RateLimiter() {
        currentMsgCount = 0;
        elapsedTime = System.nanoTime();
    }

    /**
     * Determines weather to accept message for rate limiting purposes
     */
    public synchronized boolean isRateComplaint() {
        //Increment message count
        currentMsgCount++;

        // Capture the current time
        long timeNow = System.nanoTime();

        // Check if message has been sent too frequently in the span of time allowed
        if (elapsedTime - timeNow > timer) {

            // Timer between messages was valid so counter is reset
            currentMsgCount = 0;

            // Start time counter from the last recorded message
            elapsedTime = timeNow;
        }

        // If number of messages exceed the allowed maximum count the message will be rejected
        if (currentMsgCount >= max_msg) {
            return false;
        }

        return true;
    }
}
