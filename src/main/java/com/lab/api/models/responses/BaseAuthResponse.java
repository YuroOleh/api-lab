package com.lab.api.models.responses;

public class BaseAuthResponse {
    private String message;
    private Boolean result;

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
    
    public void setResult(Boolean result) {
        this.result = result;
    }

    public Boolean getResult() {
        return result;
    }
}
