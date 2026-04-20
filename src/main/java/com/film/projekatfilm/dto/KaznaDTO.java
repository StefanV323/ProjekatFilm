package com.film.projekatfilm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class KaznaDTO {

    @NotBlank(message = "Type cannot be empty")
    @Size(min = 3, max = 45, message = "Type must be between 3 and 45 characters")
    private String tip;

    @NotBlank(message = "Reason cannot be empty")
    @Size(min = 3, max = 45, message = "Reason must be between 3 and 45 characters")
    private String razlog;

    @NotNull(message = "User is required")
    private Integer korisnikId;

    private boolean trajna;

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getRazlog() {
        return razlog;
    }

    public void setRazlog(String razlog) {
        this.razlog = razlog;
    }

    public Integer getKorisnikId() {
        return korisnikId;
    }

    public void setKorisnikId(Integer korisnikId) {
        this.korisnikId = korisnikId;
    }

    public boolean isTrajna() {
        return trajna;
    }

    public void setTrajna(boolean trajna) {
        this.trajna = trajna;
    }
}
