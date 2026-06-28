package com.vilt.brahmaputra.authentication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class LoginRequestDto {

    @NotEmpty(message = "Email is required")
    @Email(message = "Email should be a valid email format")
    private String email;

    @NotEmpty(message = "Password is required")
    private String password;

    public LoginRequestDto() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}