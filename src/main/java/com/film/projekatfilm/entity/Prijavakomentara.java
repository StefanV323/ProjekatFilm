package com.film.projekatfilm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

@Entity
@Table(name = "prijavakomentara")
public class Prijavakomentara {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPrijavaKomentara", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "razlog", nullable = false, length = 45)
    private String razlog;

    @NotNull
    @Column(name = "datum_prijave", nullable = false)
    private Instant datumPrijave;

    @Size(max = 45)
    @NotNull
    @Column(name = "status", nullable = false, length = 45)
    private String status;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Komentar_idKomentar", nullable = false)
    private Komentar komentar;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Korisnik_idKorisnik", nullable = false)
    private Korisnik korisnik;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRazlog() {
        return razlog;
    }

    public void setRazlog(String razlog) {
        this.razlog = razlog;
    }

    public Instant getDatumPrijave() {
        return datumPrijave;
    }

    public void setDatumPrijave(Instant datumPrijave) {
        this.datumPrijave = datumPrijave;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Komentar getKomentar() {
        return komentar;
    }

    public void setKomentar(Komentar komentar) {
        this.komentar = komentar;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

}