package com.vilt.brahmaputra.diet.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    // Secret key for signing JWTs (loaded from application.yml/properties)
    @Value("${jwt.secret}")
    private String secret;

    // Expiration time in milliseconds (e.g., 3600000 = 1 hour)
    @Value("${jwt.expiration}")
    private long expiration;

    /**
     * Convert secret string into a cryptographic signing key.
     */
    private Key getSigningKey() {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Generate a JWT token for a given user.
     * @param userDetails The user details (username, roles, etc.)
     * @return The signed JWT token string
     */
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>(); // Custom claims if needed
        return Jwts.builder()
                .setClaims(claims) // Put extra data if needed (like roles)
                .setSubject(userDetails.getUsername()) // The "sub" claim → username
                .setIssuedAt(new Date(System.currentTimeMillis())) // Token issue time
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) // Token expiry
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // Sign with HMAC-SHA256
                .compact(); // Build token string
    }

    /**
     * Extract username (subject) from token.
     */
    public String extractUsername(String token) {
        final Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey()) // Validate with signing key
                .build()
                .parseClaimsJws(token) // Parse token
                .getBody();
        return claims.getSubject();
    }

    /**
     * Extract expiration date from token.
     */
    public Date extractExpiration(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
    }

    /**
     * Check if token is expired.
     */
    public Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Validate token against user details (checks username + expiry).
     */
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String tokenUsername = extractUsername(token);
        return (tokenUsername.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    /**
     * Stateless validation: only check signature + expiry,
     * without requiring UserDetails (useful in microservices).
     */
    public boolean validateTokenSignatureAndExpiry(String token) {
        try {
            // Parse token to check signature
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);

            // Explicitly check expiration
            return !isTokenExpired(token);
        } catch (Exception e) {
            return false; // Invalid signature, expired, or malformed token
        }
    }
}
