package com.technonext.centralizedwebsocketserver.security.jwt;

import com.technonext.centralizedwebsocketserver.security.config.TokenProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.*;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtTokenProvider {

    private final TokenProperties tokenProperties;
    private SecretKey key;

    @PostConstruct
    public void init() {
        this.key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(tokenProperties.getSecretKey()));
        log.info("JWT Token Provider initialized");
    }

    public String createAccessToken(String userId, String userType, List<String> roles) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + tokenProperties.getAccessTokenExpiration());

        Map<String, Object> claims = new HashMap<>();
        claims.put("userType", userType);
        claims.put("roles", roles);

        return Jwts.builder()
                .id(UUID.randomUUID().toString())
                .subject(userId)
                .issuedAt(now)
                .expiration(expiry)
                .claims(claims)
                .signWith(key)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            log.warn("Invalid JWT: {}", e.getMessage());
            return false;
        }
    }

    public String getUserIdFromToken(String token) {
        return Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }
}