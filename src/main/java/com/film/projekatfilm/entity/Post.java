package com.film.projekatfilm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

@Entity
@Table(name = "post")
public class Post {

    public static final byte AKTIVAN = 1;
    public static final byte NEAKTIVAN = 0;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPost", nullable = false)
    private Integer id;

    @Size(max = 45)
    @NotNull
    @Column(name = "naslov", nullable = false, length = 45)
    private String naslov;

    @NotNull
    @Lob
    @Column(name = "sadrzaj", nullable = false)
    private String sadrzaj;

    @NotNull
    @Column(name = "datum_kreiranja", nullable = false)
    private Instant datumKreiranja;

    @NotNull
    @Column(name = "broj_prijava", nullable = false)
    private Integer brojPrijava;

    @NotNull
    @Column(name = "aktivan", nullable = false)
    private Byte aktivan;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Korisnik_idKorisnik", nullable = false)
    private Korisnik korisnik;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Film_idfilm", nullable = false)
    private Film film;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "KategorijaPosta_idKategorija", nullable = false)
    private Kategorijaposta kategorijapost;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNaslov() {
        return naslov;
    }

    public void setNaslov(String naslov) {
        this.naslov = naslov;
    }

    public String getSadrzaj() {
        return sadrzaj;
    }

    public void setSadrzaj(String sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    public Instant getDatumKreiranja() {
        return datumKreiranja;
    }

    public void setDatumKreiranja(Instant datumKreiranja) {
        this.datumKreiranja = datumKreiranja;
    }

    public Integer getBrojPrijava() {
        return brojPrijava;
    }

    public void setBrojPrijava(Integer brojPrijava) {
        this.brojPrijava = brojPrijava;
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

    public void aktivanPost() {
        this.aktivan = AKTIVAN;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnikIdkorisnik) {
        this.korisnik = korisnikIdkorisnik;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Kategorijaposta getKategorijapost() {
        return kategorijapost;
    }

    public void setKategorijapost(Kategorijaposta kategorijapost) {
        this.kategorijapost = kategorijapost;
    }

}