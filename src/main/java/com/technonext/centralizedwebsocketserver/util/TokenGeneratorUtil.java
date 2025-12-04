package com.technonext.centralizedwebsocketserver.util;

import com.technonext.centralizedwebsocketserver.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Development utility to generate test JWT tokens
 * Remove or disable this in production!
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class TokenGeneratorUtil implements CommandLineRunner {

    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public void run(String... args) {
        generateTestTokens();
    }

    private void generateTestTokens() {
        log.info("=".repeat(80));
        log.info("DEVELOPMENT MODE: Generating Test JWT Tokens");
        log.info("=".repeat(80));

        // Generate USER token
        String userToken = jwtTokenProvider.createAccessToken(
                "user123",                          // subjectId
                "USER",                             // subjectType
                List.of("ROLE_USER"),               // roles
                "device-web-001",                   // deviceId
                "session-" + System.currentTimeMillis(), // sessionId
                1                                   // tokenVersion
        );

        // Generate DRIVER token
        String driverToken = jwtTokenProvider.createAccessToken(
                "driver456",
                "DRIVER",
                List.of("ROLE_DRIVER"),
                "device-mobile-001",
                "session-" + System.currentTimeMillis(),
                1
        );

        // Generate ADMIN token
        String adminToken = jwtTokenProvider.createAccessToken(
                "admin789",
                "ADMIN",
                List.of("ROLE_ADMIN"),
                "device-admin-001",
                "session-" + System.currentTimeMillis(),
                1
        );

        log.info("\n📱 USER Token (user123):\n{}\n", userToken);
        log.info("🚗 DRIVER Token (driver456):\n{}\n", driverToken);
        log.info("👑 ADMIN Token (admin789):\n{}\n", adminToken);
        log.info("=".repeat(80));
        log.info("Use these tokens in Authorization header: Bearer <token>");
        log.info("=".repeat(80));
    }
}