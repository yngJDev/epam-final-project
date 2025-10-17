package com.epam.rd.autocode.spring.project.security;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.Assert;


import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class JwtService {

    private final Integer accessTokeLifeTimeInMinutes;
    @Getter
    private final String accessTokenKey;

    public JwtService(
            @Value("${jwt.expiration}") Integer accessTokeLifeTimeInMinutes,
            @Value("${jwt.secret}") String accessTokenKey) {
        Assert.notNull(accessTokeLifeTimeInMinutes, "'accessTokeLifeTimeInMinutes' cannot be null");
        Assert.hasLength(accessTokenKey, "'accessTokenKey' cannot be null or blank");
        this.accessTokeLifeTimeInMinutes = accessTokeLifeTimeInMinutes;
        this.accessTokenKey = accessTokenKey;
    }

    public String generateToken(String email, Set<String> roles) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("email", email);
        claims.put("roles", roles);
        return generateAccessToken(claims);
    }

    public String generateAccessToken(Map<String, Object> claims) {
        Calendar calendar = Calendar.getInstance();
        Date now = new Date();
        calendar.setTime(now);
        calendar.add(Calendar.MINUTE, accessTokeLifeTimeInMinutes);

        return Jwts.builder()
                .setSubject((String) claims.get("email"))
                .setClaims(claims)
                .setIssuedAt(now)
                .setExpiration(calendar.getTime())
                .signWith(Keys.hmacShaKeyFor(accessTokenKey.getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS256)
                .compact();
    }
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(Keys.hmacShaKeyFor(accessTokenKey.getBytes(StandardCharsets.UTF_8)))
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
    public String extractUsername(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(Keys.hmacShaKeyFor(accessTokenKey.getBytes(StandardCharsets.UTF_8)))
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            return claims.getSubject();
        } catch (JwtException e) {
            return null;
        }
    }

}