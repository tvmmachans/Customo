package com.customo.backend.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${jwt.secret:change-this-secret-to-a-long-random-value-please}")
    private String jwtSecret;

    @Value("${jwt.issuer:customo-backend}")
    private String issuer;

    @Value("${jwt.audience:customo-frontend}")
    private String audience;

    @Value("${jwt.access.expiration:900000}") // 15 minutes default
    private long accessExpirationMs;

    @Value("${jwt.refresh.expiration:2592000000}") // 30 days default
    private long refreshExpirationMs;

    private SecretKey key;

    @PostConstruct
    public void init() {
        byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
        // Ensure key is at least 32 bytes (256 bits) for HS256; if not, derive a SHA-256 of the secret
        if (keyBytes.length < 32) {
            try {
                MessageDigest md = MessageDigest.getInstance("SHA-256");
                keyBytes = md.digest(keyBytes);
            } catch (Exception e) {
                // fallback to padding
                byte[] padded = new byte[32];
                System.arraycopy(keyBytes, 0, padded, 0, Math.min(keyBytes.length, 32));
                keyBytes = padded;
            }
        }
        this.key = Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateAccessToken(String userId, String email) {
        Date now = new Date();
        return Jwts.builder()
                .setIssuer(issuer)
                .setAudience(audience)
                .setSubject(email)
                .claim("userId", userId)
                .setIssuedAt(now)
                .setExpiration(new Date(now.getTime() + accessExpirationMs))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateRefreshToken(String userId, String email) {
        Date now = new Date();
        return Jwts.builder()
                .setIssuer(issuer)
                .setAudience(audience)
                .setSubject(email)
                .claim("userId", userId)
                .setIssuedAt(now)
                .setExpiration(new Date(now.getTime() + refreshExpirationMs))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String getUserIdFromToken(String token) {
        return parseClaims(token).get("userId", String.class);
    }

    public String extractUsername(String token) {
        return parseClaims(token).getSubject();
    }

    public boolean isTokenValid(String token, org.springframework.security.core.userdetails.UserDetails userDetails) {
        try {
            Claims claims = parseClaims(token);
            final String username = claims.getSubject();
            return (username.equals(userDetails.getUsername()) && !isTokenExpired(claims));
        } catch (Exception e) {
            return false;
        }
    }

    public boolean validateToken(String token) {
        try {
            Claims claims = parseClaims(token);
            return claims.getIssuer().equals(issuer) &&
                   claims.getAudience().equals(audience) &&
                   !isTokenExpired(claims);
        } catch (Exception e) {
            return false;
        }
    }

    private Claims parseClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private boolean isTokenExpired(Claims claims) {
        return claims.getExpiration().before(new Date());
    }
}
