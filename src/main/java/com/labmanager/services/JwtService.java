package com.labmanager.services;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.labmanager.model.auth.User;

import java.util.Date;

@Service
public class JwtService {

    private final String secret = "6f9d3a1c57e28b40d9f2ac7e1234be89f6d4a2c1e7b3c9d8f0a1b2c3d4e5f6a";

    public String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 24h
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }

    public String getEmailFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public String extractUsername(String jwt) {
    return getEmailFromToken(jwt);
}

    public boolean isTokenValid(String jwt, UserDetails userDetails) {

        final String username = extractUsername(jwt);

        return username.equals(userDetails.getUsername());
}
}
