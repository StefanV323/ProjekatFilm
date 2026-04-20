package com.film.projekatfilm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginDTO {

    @NotBlank(message = "Email can't be empty")
    @Email(message = "Invalid email")
    @Size(max = 100)
    private String email;

    @NotBlank(message = "Password can't be empty")
    @Size(min = 3, max = 100)
    private String password;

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
