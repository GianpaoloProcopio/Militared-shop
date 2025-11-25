package com.example.backend.service;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import java.util.Date;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final String jwtSecret = "";

    @Value("${jwt.expirationMs}")
    private long jwtExpirationMs;

    public String generateToken(String uid) {
        Key key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        String token =  Jwts.builder()
            .setSubject(uid)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
            .signWith(key, SignatureAlgorithm.HS256)
            .compact();

        System.out.println("Generato JWT per uid=" + uid + ": " + token);
        return token;
    }

    public String validateAndGetUsername(String token) {
        try {
            Key key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

            String uid = claims.getSubject();
            if (uid == null || uid.isEmpty()) {
                throw new RuntimeException("Token JWT non contiene uid");
            }

            return uid;

        } catch (ExpiredJwtException e) {
            System.out.println("JWT scaduto: " + e.getMessage());
            throw new RuntimeException("Token JWT scaduto");
        } catch (MalformedJwtException | SignatureException e) {
            System.out.println("JWT non valido: " + e.getMessage());
            throw new RuntimeException("Token JWT non valido");
        } catch (Exception e) {
            System.out.println("Errore validazione JWT: " + e.getMessage());
            throw new RuntimeException("Errore nella validazione del token JWT");
        }
    }
}
