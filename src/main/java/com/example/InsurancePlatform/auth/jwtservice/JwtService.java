package com.example.InsurancePlatform.auth.jwtservice;

import com.example.InsurancePlatform.user.model.Role;
import com.example.InsurancePlatform.auth.config.JwtConfig;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${spring.jwt.secret}")
    private String secret;

    private final JwtConfig jwtConfig;
    private static final Logger logger = LoggerFactory.getLogger(JwtService.class);


    // Helper method to generate the signing key safely
    private Key getSignKey() {
        // Assuming your secret is Base64 encoded in application.properties
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private String createToken(String email, Role role, long expirationMs) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role.name());

        return Jwts.builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(getSignKey())
                .compact();
    }


    public String generateAccessToken(String email, Role role) {
        // converted seconds to milliseconds (3600 * 1000 = 360000ms = 5 minutes)
        long expirationMs = (long) jwtConfig.getAccessTokenExpiration() * 1000;
        return createToken(email, role, expirationMs);
    }


    public String generateRefreshToken(String email, Role role) {
        //  converted seconds to milliseconds
        long expirationMs = (long) jwtConfig.getRefreshTokenExpiration() * 1000;
        return createToken(email, role, expirationMs);
    }

    public Claims getClaims(String token) {

        return Jwts.parser()
                .verifyWith((SecretKey) getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        }
        catch (ExpiredJwtException | MalformedJwtException |
               UnsupportedJwtException | IllegalArgumentException e) {
           logger.error("JWT validation error: {}", e.getMessage());
         }
            return false;
    }

    public String getEmailFromToken(String token) {
        return getClaims(token).getSubject();
    }

    public Role getRoleFromToken(String token) {
        String roleString = (String) getClaims(token).get("role");
        return Role.valueOf(roleString);
    }
}