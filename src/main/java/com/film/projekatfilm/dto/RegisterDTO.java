package com.film.projekatfilm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterDTO {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 45)
    private String naziv;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
    @Size(max = 100, message = "Email is too long")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 3, max = 100)
    private String sifra;

    @NotBlank(message = "Confirm password is required")
    @Size(min = 3, max = 100)
    private String confirmSifra;

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    public String getConfirmSifra() {
        return confirmSifra;
    }

    public void setConfirmSifra(String confirmSifra) {
        this.confirmSifra = confirmSifra;
    }

}
