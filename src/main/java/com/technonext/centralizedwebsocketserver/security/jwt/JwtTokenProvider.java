package com.technonext.centralizedwebsocketserver.security.jwt;

import com.technonext.centralizedwebsocketserver.security.config.TokenProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.*;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtTokenProvider {

    // Claim keys
    private static final String CLAIM_SUBJECT_TYPE = "sub_type";
    private static final String CLAIM_DEVICE_ID = "device_id";
    private static final String CLAIM_SESSION_ID = "sid";
    private static final String CLAIM_TOKEN_VERSION = "token_ver";
    private static final String CLAIM_ROLES = "roles";

    private final TokenProperties tokenProperties;
    private SecretKey key;

    @PostConstruct
    public void init() {
        this.key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(tokenProperties.getSecretKey()));
        log.info("JWT Token Provider initialized");
    }

    public String createAccessToken(String subjectId,
                                    String subjectType,
                                    List<String> roles,
                                    String deviceId,
                                    String sessionId,
                                    int tokenVersion) {

        Date now = new Date();
        Date expiry = new Date(now.getTime() + tokenProperties.getAccessTokenExpiration());

        Map<String, Object> claims = new HashMap<>();
        claims.put(CLAIM_SUBJECT_TYPE, subjectType);
        claims.put(CLAIM_DEVICE_ID, deviceId);
        claims.put(CLAIM_SESSION_ID, sessionId);
        claims.put(CLAIM_ROLES, roles);
        claims.put(CLAIM_TOKEN_VERSION, tokenVersion);

        return Jwts.builder()
                .id(UUID.randomUUID().toString())
                .subject(subjectId)
                .issuedAt(now)
                .expiration(expiry)
                .claims(claims)
                .signWith(key)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            log.warn("Invalid JWT: {}", e.getMessage());
            return false;
        }
    }

    private Claims getAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getSubjectIdFromToken(String token) {
        return getAllClaims(token).getSubject();
    }

    public String getSubjectTypeFromToken(String token) {
        return getAllClaims(token).get(CLAIM_SUBJECT_TYPE, String.class);
    }

    public String getDeviceIdFromToken(String token) {
        return getAllClaims(token).get(CLAIM_DEVICE_ID, String.class);
    }

    public String getSessionIdFromToken(String token) {
        return getAllClaims(token).get(CLAIM_SESSION_ID, String.class);
    }

    public String getJwtIdFromToken(String token) {
        return getAllClaims(token).getId();
    }

    public Integer getTokenVersionFromToken(String token) {
        return getAllClaims(token).get(CLAIM_TOKEN_VERSION, Integer.class);
    }

    @SuppressWarnings("unchecked")
    public List<SimpleGrantedAuthority> getAuthoritiesFromToken(String token) {
        List<String> roles = getAllClaims(token).get(CLAIM_ROLES, List.class);
        if (roles == null || roles.isEmpty()) return Collections.emptyList();

        return roles.stream()
                .map(SimpleGrantedAuthority::new)
                .toList();
    }

    public Date getExpirationFromToken(String token) {
        return getAllClaims(token).getExpiration();
    }
}