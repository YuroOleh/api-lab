package com.lab.api.services.authentication;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.lab.api.models.dao.User;
import com.lab.api.models.requests.AuthLoginRequest;
import com.lab.api.models.requests.AuthRegisterRequest;
import com.lab.api.models.responses.AuthLoginResponse;
import com.lab.api.models.responses.AuthRegisterResponse;
import com.lab.api.repositories.UserRepository;
import com.lab.api.validators.AuthValidator;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private TokenServiceImpl tokenService;

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public AuthLoginResponse login(AuthLoginRequest request) {
        AuthLoginResponse response = new AuthLoginResponse();

        String username = request.getUsername();
        String result = AuthValidator.validateUsername(username);
        if (result != null) {
            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        String password = request.getPassword();
        result = AuthValidator.validatePassword(password);
        if (result != null) {
            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty() || !passwordEncoder.matches(password, userOpt.get().getPassword())) {
            response.setResult(false);
            response.setMessage("Invalid username or password");
            return response;
        }

        String token = tokenService.generateToken(userOpt.get());
        response.setResult(true);
        response.setToken(token);
        response.setMessage("Login successful");
        
        return response;
    }

    @Override
    public AuthRegisterResponse register(AuthRegisterRequest request) {
        AuthRegisterResponse response = new AuthRegisterResponse();

        String username = request.getUsername();
        String result = AuthValidator.validateUsername(username);
        if (result != null) {
            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        if (userRepository.existsByUsername(username)) {
            response.setResult(false);
            response.setMessage("Username already taken");
            return response;
        }

        String password = request.getPassword();
        result = AuthValidator.validatePassword(password);
        if (result != null) {
            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        String email = request.getEmail();
        result = AuthValidator.validateEmail(email);
        if (result != null) {
            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        if (userRepository.existsByEmail(email)) {
            response.setResult(false);
            response.setMessage("Email already registered");
            return response;
        }

        String birthday = request.getBirthday();
        result = AuthValidator.validateBirthday(birthday);
        if (result != null) {
            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        String phoneNumber = request.getPhoneNumber();
        result = AuthValidator.validatePhoneNumber(phoneNumber);
        if (result != null) {
            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        String hashedPassword = passwordEncoder.encode(password);

        User user = new User();
        user.setUsername(username);
        user.setPassword(hashedPassword);
        user.setEmail(email);
        user.setBirthday(birthday);
        user.setPhoneNumber(phoneNumber);

        userRepository.save(user);

        response.setResult(true);
        response.setMessage("You were successfully registered");
        return response;
    }
}