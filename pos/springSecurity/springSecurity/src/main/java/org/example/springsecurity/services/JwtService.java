package org.example.springsecurity.services;

import com.fasterxml.jackson.databind.ser.Serializers;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.example.springsecurity.pojos.User;
import org.h2.security.SHA3;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Date;

@Service
@Slf4j
public class JwtService {

    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 24*60*60*1000))
                .signWith(getSigningKey())
                .compact();
    }

    private SecretKey getSigningKey() {
        String jwtSignInKey = "secretNeverShowThisAgainOnASimpleWayToFilesAndMore==";
        byte[] keyBites = Base64.getDecoder().decode(jwtSignInKey);
        return new SecretKeySpec(keyBites, SignatureAlgorithm.HS256.getJcaName());
    }

    private SecretKey getSignInKeyHaring() {
        String jwtSignIgnKey = "secretNeverShowThisAgainOnASimpleWayToFilesAndMore==";
        return Keys.hmacShaKeyFor(jwtSignIgnKey.getBytes());
    }
}
