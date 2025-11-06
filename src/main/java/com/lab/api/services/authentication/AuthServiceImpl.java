package com.lab.api.services.authentication;

import org.springframework.stereotype.Service;

import com.lab.api.models.requests.AuthLoginRequest;
import com.lab.api.models.requests.AuthRegisterRequest;
import com.lab.api.models.responses.AuthLoginResponse;
import com.lab.api.models.responses.AuthRegisterResponse;
import com.lab.api.validators.AuthValidator;

@Service
public class AuthServiceImpl implements AuthService{
  
    @Override
    public AuthLoginResponse login(AuthLoginRequest request) {
        AuthLoginResponse response = new AuthLoginResponse();
        String result;

        final String username = request.getUsername();
        result = AuthValidator.validateUsername(username);
        if(result!=null){
            System.out.println("Login failed. Incorrect username was caught.");

            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        final String password = request.getPassword();
        result = AuthValidator.validatePassword(password);
        if(result!=null){
            System.out.println("Login failed. Incorrect password was caught.");

            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        System.out.println("User " + username + " was succesfuly logged in");
        System.out.println("Password: " + password);

        response.setMessage("You logged in succesfully");
        response.setResult(true);
        response.setToken("11111111");
        return response;
    }

    @Override
    public AuthRegisterResponse register(AuthRegisterRequest request) {
        AuthRegisterResponse response = new AuthRegisterResponse();
        String result;

        final String username = request.getUsername();
        result = AuthValidator.validateUsername(username);
        if(result!=null){
            System.out.println("Login failed. Incorrect username was caught.");

            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        final String password = request.getPassword();
        result = AuthValidator.validatePassword(password);
        if(result!=null){
            System.out.println("Login failed. Incorrect password was caught.");

            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        final String email = request.getEmail();
        result = AuthValidator.validateEmail(email);
        if(result!=null){
            System.out.println("Login failed. Incorrect email was caught.");

            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        final String birthday = request.getBirthday();
        result = AuthValidator.validateBirthday(birthday);
        if(result!=null){
            System.out.println("Login failed. Incorrect birthday was caught.");

            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        final String phoneNumber = request.getPhoneNumber();
        result = AuthValidator.validatePhoneNumber(phoneNumber);
        if(result!=null){
            System.out.println("Registration failed. Incorrect phone number was caught.");

            response.setResult(false);
            response.setMessage(result);
            return response;
        }

        System.out.println("User " + username + " was succesfuly logged in." );
        System.out.println("Password: " + password);
        System.out.println("Email: " + email);
        System.out.println("Birthday: " + birthday);
        System.out.println("Phone number: " + phoneNumber);


        response.setMessage("You were succesfully registered");
        response.setResult(true);
        return response;
    }
}
