package com.example.stockcontrol.security;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service 
public class JwtService {
    private final SecretKey secretKey=Keys.hmacShaKeyFor("my-super-secret-key-for-stock-control-2026".getBytes());
    public String generateToken(UserDetails userDetails){
        return Jwts.builder().subject(userDetails.getUsername()).issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis()+1000*60*60)).signWith(secretKey).compact();
    }
    public String extractUsername(String token){
        return Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token).getPayload().getSubject();
    }   
}
