package com.lab.api.models.responses;

public class AuthLoginResponse extends BaseAuthResponse{
    private String token;

    public void setToken(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}
