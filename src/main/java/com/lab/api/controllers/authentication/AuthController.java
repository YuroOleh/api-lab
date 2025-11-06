package com.lab.api.controllers.authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lab.api.models.requests.AuthLoginRequest;
import com.lab.api.models.requests.AuthRegisterRequest;
import com.lab.api.models.responses.AuthLoginResponse;
import com.lab.api.models.responses.AuthRegisterResponse;

@RequestMapping("") 
public interface AuthController{
    @PostMapping("/login") 
    AuthLoginResponse login(@RequestBody AuthLoginRequest request);

    @PostMapping("/register")
    AuthRegisterResponse register(@RequestBody AuthRegisterRequest request);
}
