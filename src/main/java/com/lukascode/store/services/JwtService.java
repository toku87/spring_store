package com.lukascode.store.services;

import com.lukascode.store.config.JwtConfig;
import com.lukascode.store.entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@AllArgsConstructor
@Service
public class JwtService {

    private final JwtConfig jwtConfig;

    public Jwt generateAccessToken(User user){
        return generateToken(user, jwtConfig.getAccessTokenExpiration());
    }
    public Jwt generateRefreshToken(User user){
        return generateToken(user, jwtConfig.getRefreshTokenExpiration());
    }

    public Jwt parseToken(String token){
        try {
            var claims = getClaims(token);
            return new Jwt(claims, jwtConfig.getSecretKey());
        }catch (JwtException e){
            return null;
        }
    }

    private Jwt generateToken(User user, long tokenExpiration) {
        var claims = Jwts.claims()
                        .subject(user.getId().toString())
                        .add("email", user.getEmail())
                        .add("name", user.getName())
                        .add("role", user.getRole())
                        .issuedAt(new Date())
                        .expiration(new Date(System.currentTimeMillis() + 1000 * tokenExpiration))
                        .build();
        return new Jwt(claims, jwtConfig.getSecretKey());


       /* return Jwts.builder()
                .subject(user.getId().toString())
                .claim("email", user.getEmail()) //assign claims
                .claim("name", user.getName())
                .claim("role", user.getRole())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * tokenExpiration))
                .signWith(jwtConfig.getSecretKey()) // sign with secret key
                .compact(); // to string*/
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(jwtConfig.getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


}
