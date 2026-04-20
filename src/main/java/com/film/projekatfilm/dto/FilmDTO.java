package com.film.projekatfilm.dto;

import jakarta.validation.constraints.*;

public class FilmDTO {

    @NotBlank(message = "Name cannot be empty")
    @Size(min = 3, max = 45, message = "Name must be between 3 and 45 characters")
    private String naziv;

    @NotBlank(message = "Description cannot be empty")
    @Size(min = 3, max = 45, message = "Description must be between 3 and 45 characters")
    private String opis;

    @NotNull(message = "Year cannot be empty")
    @Min(value = 1888, message = "Year is too small")
    @Max(value = 2100, message = "Year is too large")
    private int godina;

    @NotNull(message = "Duration cannot be empty")
    @Min(value = 1, message = "Duration must be positive")
    @Max(value = 500, message = "Duration is too large")
    private int trajanje;

    @NotNull(message = "Genre cannot be empty")
    private Integer zanrId;

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public int getGodina() {
        return godina;
    }

    public void setGodina(int godina) {
        this.godina = godina;
    }

    public int getTrajanje() {
        return trajanje;
    }

    public void setTrajanje(int trajanje) {
        this.trajanje = trajanje;
    }

    public Integer getZanrId() {
        return zanrId;
    }

    public void setZanrId(Integer zanrId) {
        this.zanrId = zanrId;
    }


}
