package com.lab.api.controllers.authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.lab.api.models.requests.AuthLoginRequest;
import com.lab.api.models.requests.AuthRegisterRequest;
import com.lab.api.models.responses.AuthLoginResponse;
import com.lab.api.models.responses.AuthRegisterResponse;
import com.lab.api.services.authentication.AuthService;

@RestController
public class AuthControllerImpl implements AuthController {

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
}