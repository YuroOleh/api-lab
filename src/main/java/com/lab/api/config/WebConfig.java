package com.lab.api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.lab.api.security.TokenValidationInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final TokenValidationInterceptor tokenInterceptor;

    public WebConfig(TokenValidationInterceptor tokenInterceptor) {
        this.tokenInterceptor = tokenInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenInterceptor);
    }
}