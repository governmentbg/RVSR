package com.fsc.integration.smart.service.authentication.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenService {

    private static final String SERVICE_NAME = "SERVICE_NAME";

    private final JwtEncoder jwtEncoder;

    @Value("${smart.token.expiration.time}")
    private int expirationTime;

    public TokenService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public String[] generateToken(Authentication authentication) {
        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(SERVICE_NAME)
                .issuedAt(now)
                .expiresAt(now.plus(expirationTime, ChronoUnit.MINUTES))
                .subject(authentication.getName())
                .build();

        String token = this.jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        String expiresAt = claims.getExpiresAt().toString();

        String[] arr = new String[2];
        arr[0] = token;
        arr[1] = expiresAt;

        return arr;
    }
}
