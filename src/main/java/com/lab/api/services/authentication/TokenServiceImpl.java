package com.lab.api.services.authentication;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import com.lab.api.models.dao.User;

@Service
public class TokenServiceImpl implements TokenService{

    private final Set<String> invalidatedTokens = new HashSet<>();

    private final Algorithm algorithm;
    private final JWTVerifier verifier;

    public TokenServiceImpl(@Value("${token.secret.key}") String secretKey) {
        this.algorithm = Algorithm.HMAC256(secretKey);
        this.verifier = JWT.require(algorithm)
                           .withIssuer("ApiApplication")
                           .build();
    }

    @Override
    public String generateToken(User user){
        Date now = new Date();
        Date expiry = new Date(now.getTime() + 3600_000);

        String token = JWT.create()
                    .withIssuer("ApiApplication")
                    .withSubject(String.valueOf(user.getId()))
                    .withClaim("username", user.getUsername())
                    .withIssuedAt(now)
                    .withExpiresAt(expiry)
                    .sign(algorithm);

        System.out.println("Згенеровано токен для користувача " + user.getUsername());
        return token;
    }

    @Override
    public void invalidateToken(String token) {
        invalidatedTokens.add(token);
        System.out.println("Токен інвалідовано: " + token);
    }

    @Override
    public boolean isTokenValid(String token){
        if(token == null) {
            System.out.println("Перевірка токена: токен null");
            return false;
        }
        if(invalidatedTokens.contains(token)) {
            System.out.println("Перевірка токена: токен інвалідований");
            return false;
        }

        try {
            DecodedJWT decoded = verifier.verify(token);
            if (decoded.getExpiresAt() != null && decoded.getExpiresAt().before(new Date())) {
                invalidateToken(token);
                System.out.println("Перевірка токена: токен протермінований");
                return false;
            }
            if (decoded.getSubject() == null || decoded.getClaim("email").isNull()) {
                System.out.println("Перевірка токена: токен не валідний");
                return false;
            }
            System.out.println("Перевірка токена успішна: " + token);
            return true;
        } catch (JWTVerificationException e) {
            System.out.println("Помилка перевірки токена: " + e.getMessage());
            return false;
        }
    }

    @Override
    public DecodedJWT decode(String token) {
        if (token == null) {
            System.out.println("Декодування токена: токен null");
            return null;
        }
        if (invalidatedTokens.contains(token)) {
            System.out.println("Декодування токена: токен інвалідований");
            return null;
        }
        try {
            DecodedJWT decoded = verifier.verify(token);
            System.out.println("Токен успішно декодовано: " + token);
            return decoded;
        } catch (JWTVerificationException e) {
            System.out.println("Помилка декодування токена: " + e.getMessage());
            return null;
        }
    }
}
