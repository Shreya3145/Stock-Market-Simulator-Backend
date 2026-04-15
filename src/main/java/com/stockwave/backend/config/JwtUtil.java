package com.stockwave.backend.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Date;

@Component
public class JwtUtil {
    private final String SECRET_KEY = "stockwave_super_secret_key_2024_random_string";
    private final long EXPIRATION = 1000 * 60 * 60;

    public String generateToken(String email){

        Instant now = Instant.now();
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusMillis(EXPIRATION)))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()))
                .compact();
    }

    public String extractEmail(String token){
        return Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();

    }
    public boolean isTokenValid(String token, String email) {
        try {
            if (extractEmail(token).equals(email)) {
                return true;
            }
        }
            catch(JwtException e){
                System.out.println(e.getMessage());

            }
        return false;
        }

    }

