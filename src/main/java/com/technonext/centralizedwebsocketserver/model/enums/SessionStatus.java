package com.technonext.centralizedwebsocketserver.model.enums;

/**
 * Session validation status
 */
public enum SessionStatus {
    VALID,    // Session is active and matches
    EXPIRED,  // Session has expired
    INVALID   // Session conflict (different device/version)
}