package sc._251120_spring_scurity.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import sc._251120_spring_scurity.pojo.User;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Date;

@Service
@Slf4j
public class JwtService {

    // UserDetails - interface part of spring.security.core
    public String generateToken(UserDetails userDetails){
        return Jwts.builder() // your turn: fill it
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + (60*60*24*1000))) // one day
        //        .signWith(getSigningKey()) // key
                .signWith(getSigningKeyHaring()) // key
                .compact();
    }

    private SecretKey getSigningKey(){
        // base64: die Anzahl der elemente muss durch 4 teilbar sein, muss lang genug sein
        String jwtSigingKey = "secretNeverShowThisAgainOnASimpleWayToFilesAndMore==";
        byte[] keyBytes = Base64.getDecoder().decode(jwtSigingKey);
        // was, wie zu codieren
        return new SecretKeySpec(keyBytes, SignatureAlgorithm.HS256.getJcaName());
    }

    private SecretKey getSigningKeyHaring(){
        String jwtSigingKey = "secretNeverShowThisAgainOnASimpleWayToFilesAndMore==";

        return Keys.hmacShaKeyFor(jwtSigingKey.getBytes());
    }
}
