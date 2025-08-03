package com.example.currentexchange.jwtService;

import com.example.currentexchange.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public record JwtService(
        @Value("${app.jwt.access.secretKey}") String accessSecretKey,
        @Value("${app.jwt.access.expirationAt}") long accessExpirationAt
) {

    public String generateAccessToken(User user) {
        return generateToken(user, accessExpirationAt, accessSecretKey);
    }

    private String generateToken(User user, long expirationTime, String secretKey) {
        return Jwts
                .builder()
                .setSubject(user.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(getSignInKey(secretKey))
                .compact();
    }

    private SecretKey getSignInKey(String secretKey) {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String getIdFromAccessToken(String token) {
        return getSubjectFromToken(token, accessSecretKey);
    }

    private String getSubjectFromToken(String token, String secretKey) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignInKey(secretKey))
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
