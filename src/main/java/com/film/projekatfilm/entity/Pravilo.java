package com.film.projekatfilm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "pravilo")
public class Pravilo {

    public static final byte AKTIVAN = 1;
    public static final byte NEAKTIVAN = 0;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPravilo", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "naziv", nullable = false, length = 45)
    private String naziv;

    @Size(max = 45)
    @Column(name = "opis")
    private String opis;

    @NotNull
    @Column(name = "aktivno", nullable = false)
    private Byte aktivno;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "admin_id", nullable = false)
    private Korisnik admin;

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

    public Byte getAktivno() {
        return aktivno;
    }

    public void setAktivno(Byte aktivno) {
        this.aktivno = aktivno;
    }

    public boolean isAktivan() {
        return aktivno != null && aktivno == AKTIVAN;
    }

    public void obrisi() {
        this.aktivno = NEAKTIVAN;
    }

    public void aktivanPravilo() {
        this.aktivno = AKTIVAN;
    }


    public Korisnik getAdmin() {
        return admin;
    }

    public void setAdmin(Korisnik admin) {
        this.admin = admin;
    }

}