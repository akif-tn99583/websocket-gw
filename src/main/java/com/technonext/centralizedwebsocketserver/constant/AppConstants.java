package com.technonext.centralizedwebsocketserver.constant;

/**
 * Application-wide constants
 */
public final class AppConstants {

    // Redis key prefixes for session management
    public static final String USER_KEY_PREFIX = "user";
    public static final String DRIVER_KEY_PREFIX = "driver";
    public static final String PREFIX_BLACKLIST = ":blacklist:";

    // Prevent instantiation
    private AppConstants() {}
}