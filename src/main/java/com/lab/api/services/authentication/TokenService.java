package com.lab.api.services.authentication;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.lab.api.models.dao.User;

public interface TokenService {
    String generateToken(User user);

    void invalidateToken(String token);

    boolean isTokenValid(String token);

    DecodedJWT decode(String token);
}
