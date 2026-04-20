package com.film.projekatfilm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "kategorijaposta")
public class Kategorijaposta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKategorija", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "naziv", nullable = false, length = 45)
    private String naziv;

    @Size(max = 45)
    @Column(name = "opis", length = 45)
    private String opis;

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

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

}