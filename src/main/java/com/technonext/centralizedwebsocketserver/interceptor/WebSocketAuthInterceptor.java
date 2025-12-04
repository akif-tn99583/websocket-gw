package com.technonext.centralizedwebsocketserver.interceptor;

import com.technonext.centralizedwebsocketserver.model.enums.SessionStatus;
import com.technonext.centralizedwebsocketserver.model.enums.UserType;
import com.technonext.centralizedwebsocketserver.security.jwt.DriverUserDetails;
import com.technonext.centralizedwebsocketserver.security.jwt.JwtTokenProvider;
import com.technonext.centralizedwebsocketserver.security.util.TokenValidationUtil;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.List;

import static com.technonext.centralizedwebsocketserver.constant.AppConstants.DRIVER_KEY_PREFIX;
import static com.technonext.centralizedwebsocketserver.constant.AppConstants.USER_KEY_PREFIX;

/**
 * WebSocket Authentication Interceptor
 * Validates JWT tokens on STOMP CONNECT frames
 * Sets Spring Security principal for authenticated connections
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class WebSocketAuthInterceptor implements ChannelInterceptor {

    private final JwtTokenProvider jwtTokenProvider;
    private final TokenValidationUtil tokenValidationUtil;

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

        if (accessor != null && StompCommand.CONNECT.equals(accessor.getCommand())) {
            String token = extractToken(accessor);

            if (!StringUtils.hasText(token)) {
                log.warn("WebSocket CONNECT rejected: Missing JWT token in Authorization header");
                throw new IllegalArgumentException("Missing authentication token");
            }

            try {
                authenticateWebSocketConnection(token, accessor);
                log.info("WebSocket CONNECT authenticated: sessionId={}, user={}",
                        accessor.getSessionId(), accessor.getUser());
            } catch (ExpiredJwtException e) {
                log.warn("WebSocket CONNECT rejected: Token expired");
                throw new IllegalArgumentException("Token expired");
            } catch (JwtException e) {
                log.warn("WebSocket CONNECT rejected: Invalid token - {}", e.getMessage());
                throw new IllegalArgumentException("Invalid token");
            } catch (Exception e) {
                log.error("WebSocket CONNECT rejected: Authentication failed", e);
                throw new IllegalArgumentException("Authentication failed: " + e.getMessage());
            }
        }

        return message;
    }

    private void authenticateWebSocketConnection(String token, StompHeaderAccessor accessor) {
        // 1. Validate JWT signature and expiration
        if (!jwtTokenProvider.validateToken(token)) {
            throw new JwtException("Invalid token signature or expired");
        }

        // 2. Extract claims from token
        String subjectId = jwtTokenProvider.getSubjectIdFromToken(token);
        String subjectType = jwtTokenProvider.getSubjectTypeFromToken(token);
        String sessionId = jwtTokenProvider.getSessionIdFromToken(token);
        String deviceId = jwtTokenProvider.getDeviceIdFromToken(token);
        String jwtId = jwtTokenProvider.getJwtIdFromToken(token);
        Integer tokenVersion = jwtTokenProvider.getTokenVersionFromToken(token);
        List<SimpleGrantedAuthority> authorities = jwtTokenProvider.getAuthoritiesFromToken(token);

        log.debug("JWT claims extracted: subjectId={}, subjectType={}, sessionId={}, deviceId={}",
                subjectId, subjectType, sessionId, deviceId);

        // 3. ADMIN: Skip session/blacklist checks
        if (UserType.ADMIN.name().equalsIgnoreCase(subjectType)) {
            setAuthentication(accessor, subjectId, subjectType, deviceId, sessionId, jwtId, tokenVersion, authorities);
            log.info("Admin user authenticated: subjectId={}", subjectId);
            return;
        }

        // 4. Validate subject type and determine key prefix
        if (!StringUtils.hasText(subjectType)) {
            throw new JwtException("Missing subject type in token");
        }

        String keyPrefix = getKeyPrefix(subjectType);

        // 5. Check token blacklist
        if (tokenValidationUtil.isTokenBlacklisted(jwtId, keyPrefix)) {
            log.warn("Token blacklisted: jwtId={}, subjectType={}", jwtId, subjectType);
            throw new JwtException("Token has been revoked");
        }

        // 6. Validate active session
        SessionStatus sessionStatus = tokenValidationUtil.getSessionStatus(
                subjectId, sessionId, deviceId, tokenVersion, keyPrefix
        );

        switch (sessionStatus) {
            case EXPIRED -> {
                log.warn("Session expired: subjectId={}, sessionId={}", subjectId, sessionId);
                throw new JwtException("Session has expired");
            }
            case INVALID -> {
                log.warn("Session invalid: subjectId={}, sessionId={}", subjectId, sessionId);
                throw new JwtException("Session conflict detected");
            }
            case VALID -> {
                // Continue with authentication
            }
        }

        // 7. Set Spring Security authentication
        setAuthentication(accessor, subjectId, subjectType, deviceId, sessionId, jwtId, tokenVersion, authorities);

        // 8. Store userId in native header for downstream interceptors
        accessor.setNativeHeader("userId", subjectId);
        accessor.setNativeHeader("userType", subjectType);

        log.info("WebSocket connection authenticated: subjectId={}, subjectType={}, sessionId={}",
                subjectId, subjectType, sessionId);
    }

    private void setAuthentication(StompHeaderAccessor accessor,
                                   String subjectId,
                                   String subjectType,
                                   String deviceId,
                                   String sessionId,
                                   String jwtId,
                                   Integer tokenVersion,
                                   List<SimpleGrantedAuthority> authorities) {

        DriverUserDetails userDetails = new DriverUserDetails(
                subjectId,
                subjectType,
                deviceId,
                sessionId,
                jwtId,
                tokenVersion,
                authorities
        );

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(userDetails, null, authorities);

        accessor.setUser(authentication);

        log.debug("Spring Security principal set: user={}, authorities={}",
                subjectId, authorities);
    }

    private String extractToken(StompHeaderAccessor accessor) {
        String authHeader = accessor.getFirstNativeHeader("Authorization");

        if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }

        log.debug("No Bearer token found in Authorization header");
        return null;
    }

    private String getKeyPrefix(String subjectType) {
        return switch (subjectType.toUpperCase()) {
            case "USER" -> USER_KEY_PREFIX;
            case "DRIVER" -> DRIVER_KEY_PREFIX;
            default -> throw new JwtException("Unsupported subject type: " + subjectType);
        };
    }
}