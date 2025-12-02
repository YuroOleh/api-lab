package com.lab.api.security;

import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.lab.api.services.authentication.TokenService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class TokenValidationInterceptor implements HandlerInterceptor {

    private static final String TOKEN_HEADER = "AuthToken";

    private final TokenService tokenService;

    public TokenValidationInterceptor(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        if (!(handler instanceof HandlerMethod method)) {
            return true;
        }

        if (method.hasMethodAnnotation(TokenValidationRequired.class)) {
            System.out.println("Перевірка авторизації");
            String token = request.getHeader(TOKEN_HEADER);

            if (!tokenService.isTokenValid(token)) {
                System.out.println("Перевірка авторизації: невалідний токен");
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");

                String json = """
                {
                    "message": "Invalid token",
                    "error": "UNAUTHORIZED"
                }
                """;

                response.getWriter().write(json);
                response.getWriter().flush();
                return false;
            }

            DecodedJWT decoded = tokenService.decode(token);

            if (decoded != null) {
                request.setAttribute("userId", decoded.getSubject());

                if (!decoded.getClaim("email").isNull()) {
                    request.setAttribute("email", decoded.getClaim("email").asString());
                }

                if (!decoded.getClaim("username").isNull()) {
                    request.setAttribute("username", decoded.getClaim("username").asString());
                }
            }
        }

        System.out.println("Користувач авторизований");
        return true;
    }
}