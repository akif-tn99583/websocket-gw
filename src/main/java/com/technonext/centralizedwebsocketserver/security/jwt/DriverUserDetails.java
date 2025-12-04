package com.technonext.centralizedwebsocketserver.security.jwt;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

/**
 * Custom UserDetails implementation for JWT-based authentication
 */
@Getter
public class DriverUserDetails implements UserDetails {

    private final String subjectId;       // User/Driver ID
    private final String subjectType;     // USER, DRIVER, ADMIN
    private final String deviceId;        // Device ID
    private final String sessionId;       // Session ID
    private final String jwtId;           // JWT unique ID
    private final Integer tokenVersion;   // Token version
    private final Collection<? extends GrantedAuthority> authorities;

    private static final String EMPTY_PASSWORD = "";

    public DriverUserDetails(
            String subjectId,
            String subjectType,
            String deviceId,
            String sessionId,
            String jwtId,
            Integer tokenVersion,
            Collection<? extends GrantedAuthority> authorities) {
        this.subjectId = subjectId;
        this.subjectType = subjectType;
        this.deviceId = deviceId;
        this.sessionId = sessionId;
        this.jwtId = jwtId;
        this.tokenVersion = tokenVersion;
        this.authorities = authorities;
    }

    @Override
    public String getUsername() {
        return subjectId;
    }

    @Override
    public String getPassword() {
        return EMPTY_PASSWORD;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public boolean hasRole(String role) {
        return authorities.stream()
                .anyMatch(auth -> auth.getAuthority().equals(role));
    }
}