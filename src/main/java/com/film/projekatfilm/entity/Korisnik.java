package com.film.projekatfilm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

@Entity
@Table(name = "korisnik")
public class Korisnik {

    public static final byte AKTIVAN = 1;
    public static final byte NEAKTIVAN = 0;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKorisnik", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "naziv", nullable = false, length = 45)
    private String naziv;

    @Size(max = 100)
    @NotNull
    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @Size(max = 100)
    @NotNull
    @Column(name = "sifra", nullable = false, length = 100)
    private String sifra;

    @NotNull
    @Column(name = "aktivan", nullable = false)
    private Byte aktivan;

    @Size(max = 45)
    @NotNull
    @Column(name = "uloga", nullable = false, length = 45)
    private String uloga;

    @NotNull
    @Column(name = "datum_registracije", nullable = false)
    private Instant datumRegistracije;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

    public Byte getAktivan() {
        return aktivan;
    }

    public boolean isAktivan() {
        return aktivan != null && aktivan == AKTIVAN;
    }

    public void setAktivan(Byte aktivan) {
        this.aktivan = aktivan;
    }

    public void obrisi() {
        this.aktivan = NEAKTIVAN;
    }

    public void aktivanKorisnik() {
        this.aktivan = AKTIVAN;
    }

    public String getUloga() {
        return uloga;
    }

    public void setUloga(String uloga) {
        this.uloga = uloga;
    }

    public Instant getDatumRegistracije() {
        return datumRegistracije;
    }

    public void setDatumRegistracije(Instant datumRegistracije) {
        this.datumRegistracije = datumRegistracije;
    }


}