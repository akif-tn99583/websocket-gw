package com.technonext.centralizedwebsocketserver.security.util;

import com.technonext.centralizedwebsocketserver.model.enums.SessionStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

import static com.technonext.centralizedwebsocketserver.constant.AppConstants.PREFIX_BLACKLIST;

/**
 * Token validation utility
 * NOTE: Redis operations will be enabled later when Redis is set up
 */
@Slf4j
@Component
public class TokenValidationUtil {

    private final StringRedisTemplate redisTemplate;
    private final boolean redisEnabled;

    public TokenValidationUtil(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.redisEnabled = checkRedisConnection();
    }

    private boolean checkRedisConnection() {
        try {
            if (redisTemplate != null) {
                redisTemplate.getConnectionFactory().getConnection().ping();
                log.info("Redis connection successful - session validation enabled");
                return true;
            }
        } catch (Exception e) {
            log.warn("Redis not available - session validation disabled (JWT signature check only)");
        }
        return false;
    }

    public boolean isTokenBlacklisted(String jwtId, String keyPrefix) {
        if (!redisEnabled) {
            log.debug("Redis disabled - skipping blacklist check for jwtId={}", jwtId);
            return false;
        }

        try {
            String key = keyPrefix + PREFIX_BLACKLIST + jwtId;
            boolean blacklisted = redisTemplate.hasKey(key);
            log.debug("Blacklist check: jwtId={}, blacklisted={}", jwtId, blacklisted);
            return blacklisted;
        } catch (Exception e) {
            log.error("Error checking blacklist for jwtId={}", jwtId, e);
            return false;
        }
    }

    public SessionStatus getSessionStatus(String subjectId, String sessionId,
                                          String deviceId, int tokenVersion,
                                          String keyPrefix) {
        if (!redisEnabled) {
            log.debug("Redis disabled - skipping session validation for subjectId={}", subjectId);
            return SessionStatus.VALID;
        }

        try {
            if (!areRequiredFieldsPresent(subjectId, sessionId, deviceId)) {
                return SessionStatus.INVALID;
            }

            String sessionHashKey = getSessionHashKey(subjectId, keyPrefix);
            String sessionValueKey = getSessionValueKey(sessionId);

            Map<Object, Object> sessionData = redisTemplate.opsForHash().entries(sessionHashKey);

            if (sessionData.isEmpty()) {
                log.warn("Session not found/expired for subjectId={}", subjectId);
                return SessionStatus.EXPIRED;
            }

            String storedSessionId = (String) sessionData.get("sessionId");
            String storedDeviceId = (String) sessionData.get("deviceId");
            Integer storedTokenVersion = parseTokenVersion((String) sessionData.get("tokenVersion"));

            if (storedSessionId == null || storedDeviceId == null || storedTokenVersion == null) {
                log.warn("Missing session fields for subjectId={}", subjectId);
                return SessionStatus.INVALID;
            }

            if (!storedSessionId.equals(sessionId) ||
                    !storedDeviceId.equals(deviceId) ||
                    !storedTokenVersion.equals(tokenVersion)) {
                log.warn("Session mismatch for subjectId={}", subjectId);
                return SessionStatus.INVALID;
            }

            String mappedSubject = redisTemplate.opsForValue().get(sessionValueKey);
            if (mappedSubject == null || !mappedSubject.equals(subjectId)) {
                log.warn("Reverse mapping failed for sessionId={}", sessionId);
                return SessionStatus.INVALID;
            }

            log.debug("Valid session: subjectId={}, sessionId={}", subjectId, sessionId);
            return SessionStatus.VALID;

        } catch (Exception e) {
            log.error("Error validating session for subjectId={}", subjectId, e);
            return SessionStatus.VALID;
        }
    }

    private boolean areRequiredFieldsPresent(String subjectId, String sessionId, String deviceId) {
        return subjectId != null && sessionId != null && deviceId != null;
    }

    private String getSessionHashKey(String subjectId, String keyPrefix) {
        return keyPrefix + ":" + subjectId + ":session";
    }

    private String getSessionValueKey(String sessionId) {
        return "session:id:" + sessionId;
    }

    private Integer parseTokenVersion(String str) {
        if (str == null) return null;
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}