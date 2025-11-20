package com.usm.User_Management_System.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.management.relation.Role;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.function.Function;

@Component
public class JwtUtil {


    @Value("${jwt.secret}")
    private String base64Secret;

    @Value("${jwt.expiration-ms:3600000}")
    private long jwtExpirationMs;


    private Key getSigningkey()
    {
        byte[] keyBytes = Decoders.BASE64.decode(base64Secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    //Generate token process

    public String generateToken(String Subject, List<String> roles)
    {
        Instant now = Instant.now();
        Date issuedAt = Date.from(now);
        Date expiredDate = Date.from(now.plusMillis(jwtExpirationMs));


        Key signinKey = getSigningkey();

        return Jwts.builder()
                .setSubject(Subject)
                .setIssuedAt(issuedAt)
                .setExpiration(expiredDate)
                .claim("roles", roles)
                .signWith(signinKey, SignatureAlgorithm.HS256)
                .compact();
    }

    //extract subject (email) form token

    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningkey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    //extract roles

    @SuppressWarnings("unchecked")
    public  List<String> extractRoles(String token)
    {
        Claims claims =extractAllClaims(token);

        Object rolesObj = claims.get("roles");

        if(rolesObj instanceof List<?>)
        {
            return (List<String>) rolesObj;
        }

        return List.of();
    }

    //validaation token

    public boolean validationToken(String token, String email)
    {
        String extracted= extractUsername(token);

        return extracted.equals(email) && !isTokenExpired(token);
    }

    //token expired

    public boolean isTokenExpired(String token)
    {
        Date expiration = extractClaim(token, Claims::getExpiration);
        return expiration.before(new Date());

    }


    // Parse and return all claims (will throw runtime exceptions if token invalid)
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningkey())
                .build()
                .parseClaimsJws(token.trim())
                .getBody();
    }

    // Helper to extract a single claim via function
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }


}
