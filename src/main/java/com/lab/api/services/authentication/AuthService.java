package com.lab.api.services.authentication;

import com.lab.api.models.requests.AuthLoginRequest;
import com.lab.api.models.requests.AuthRegisterRequest;
import com.lab.api.models.responses.AuthLoginResponse;
import com.lab.api.models.responses.AuthRegisterResponse;

public interface AuthService {
    AuthLoginResponse login(AuthLoginRequest request);
    AuthRegisterResponse register(AuthRegisterRequest request);
}
