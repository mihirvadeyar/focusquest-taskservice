package com.focusquest.taskservice.util;

import io.jsonwebtoken.*;
import org.springframework.stereotype.Service;

import java.security.PublicKey;
import java.util.List;

@Service
public class JwtUtil {

    // Validate token and return subject (throws if invalid)
    public static boolean validate(String token, PublicKey publicKey) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(publicKey)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false; // Invalid, expired, or tampered token
        }
    }

    private static Claims getClaims(String token, PublicKey publicKey) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(publicKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException e) {
            throw new IllegalArgumentException("Invalid JWT token", e);
        }
    }

    public static String extractEmail(String token, PublicKey publicKey) {
        return getClaims(token, publicKey).getSubject();
    }

    public static List<String> extractRoles(String token, PublicKey publicKey) {
        return (List<String>) getClaims(token, publicKey).get("roles");
    }
}