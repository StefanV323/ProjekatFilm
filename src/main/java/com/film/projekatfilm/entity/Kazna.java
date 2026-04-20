package com.film.projekatfilm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

@Entity
@Table(name = "kazna")
public class Kazna {

    public static final byte AKTIVAN = 1;
    public static final byte NEAKTIVAN = 0;

    public static final byte TRAJNA = 1;
    public static final byte NIJE_TRAJNA = 0;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKazna", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "tip", nullable = false, length = 45)
    private String tip;

    @Size(max = 45)
    @NotNull
    @Column(name = "razlog", nullable = false, length = 45)
    private String razlog;

    @NotNull
    @Column(name = "datum_pocetka", nullable = false)
    private Instant datumPocetka;

    @Column(name = "datum_kraja")
    private Instant datumKraja;

    @NotNull
    @Column(name = "trajna", nullable = false)
    private Byte trajna;

    @NotNull
    @Column(name = "aktivna", nullable = false)
    private Byte aktivna;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Korisnik_idKorisnik", nullable = false)
    private Korisnik korisnik;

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

    public Instant getDatumPocetka() {
        return datumPocetka;
    }

    public void setDatumPocetka(Instant datumPocetka) {
        this.datumPocetka = datumPocetka;
    }

    public Instant getDatumKraja() {
        return datumKraja;
    }

    public void setDatumKraja(Instant datumKraja) {
        this.datumKraja = datumKraja;
    }

    public Byte getTrajna() {
        return trajna;
    }

    public void setTrajna(Byte trajna) {
        this.trajna = trajna;
    }

    public Byte getAktivna() {
        return aktivna;
    }

    public boolean isAktivna() {
        return aktivna != null && aktivna == AKTIVAN;
    }

    public void setAktivna(Byte aktivna) {
        this.aktivna = aktivna;
    }

    public boolean isTrajnaKazna() {
        return trajna != null && trajna == TRAJNA;
    }

    public void aktivna() {
        this.aktivna = AKTIVAN;
    }

    public void obrisi() {
        this.aktivna = NEAKTIVAN;
    }

    public void trajna() {
        this.trajna = TRAJNA;
    }

    public void nijeTrajna() {
        this.trajna = NIJE_TRAJNA;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    public Korisnik getAdmin() {
        return admin;
    }

    public void setAdmin(Korisnik admin) {
        this.admin = admin;
    }

}