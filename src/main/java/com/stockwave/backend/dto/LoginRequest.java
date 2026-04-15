package com.stockwave.backend.dto;

public class LoginRequest {
    private String email;
    private String password;

    public LoginRequest(String password, String email) {
        this.password = password;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

}
