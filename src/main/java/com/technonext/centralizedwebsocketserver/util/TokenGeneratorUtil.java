package com.technonext.centralizedwebsocketserver.util;

import com.technonext.centralizedwebsocketserver.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class TokenGeneratorUtil implements CommandLineRunner {

    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public void run(String... args) {
        log.info("=".repeat(80));
        log.info("DEVELOPMENT MODE: Test JWT Tokens");
        log.info("=".repeat(80));

        String userToken = jwtTokenProvider.createAccessToken("user123", "USER", List.of("ROLE_USER"));
        String driverToken = jwtTokenProvider.createAccessToken("driver456", "DRIVER", List.of("ROLE_DRIVER"));

        log.info("\n📱 USER Token:\n{}\n", userToken);
        log.info("🚗 DRIVER Token:\n{}\n", driverToken);
        log.info("=".repeat(80));
    }
}