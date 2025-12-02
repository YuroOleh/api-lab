package com.lab.api.controllers.authentication;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.lab.api.models.dao.User;
import com.lab.api.models.requests.AuthLoginRequest;
import com.lab.api.models.requests.AuthRegisterRequest;
import com.lab.api.models.responses.AuthLoginResponse;
import com.lab.api.models.responses.AuthRegisterResponse;
import com.lab.api.repositories.UserRepository;
import com.lab.api.services.authentication.AuthService;
import com.lab.api.services.authentication.TokenServiceImpl;


@RestController
public class AuthControllerImpl implements AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenServiceImpl tokenService;

    @Autowired
    private AuthService service;

    @Override
    public AuthLoginResponse login(AuthLoginRequest request) {
        System.out.println("Handling login request");
        return service.login(request);
    }

    @Override
    public AuthRegisterResponse register(AuthRegisterRequest request) {
        System.out.println("Handling register request");
        return service.register(request);
    }

    @Override
    public String refreshToken(String token) {
        System.out.println("Оновлення токена");
        DecodedJWT decoded = tokenService.decode(token);
        if (decoded == null) {
            System.out.println("Невалідний токен");
            throw new RuntimeException("Invalid token");
        }

        Optional<User> userOpt = userRepository.findById(Long.parseLong(decoded.getSubject()));
        if (userOpt.isEmpty()) {
            System.out.println("Користувач не знайдений");
            throw new RuntimeException("User not found");
        }

        String newToken = tokenService.generateToken(userOpt.get());
        System.out.println("Токен успішно оновлено для користувача: " + userOpt.get().getUsername());
        return newToken;
    }

    @Override
    public void invalidateToken(String token) {
        System.out.println("Інвалідизація токена");
        tokenService.invalidateToken(token);
        System.out.println("Токен успішно інвалідовано");
    }
}