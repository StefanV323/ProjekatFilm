package com.film.projekatfilm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

@Entity
@Table(name = "komentar")
public class Komentar {

    public static final byte AKTIVAN = 1;
    public static final byte NEAKTIVAN = 0;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKomentar", nullable = false)
    private Integer id;

    @NotNull
    @Lob
    @Column(name = "sadrzaj", nullable = false)
    private String sadrzaj;

    @Column(name = "datum_kreiranja")
    private Instant datumKreiranja;

    @NotNull
    @Column(name = "brojPrijava", nullable = false)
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
    @JoinColumn(name = "Post_idPost", nullable = false)
    private Post post;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public void setAktivan(Byte aktivan) {
        this.aktivan = aktivan;
    }

    public boolean isAktivanKomentar() {
        return aktivan != null && aktivan == AKTIVAN;
    }

    public void obrisi() {
        this.aktivan = NEAKTIVAN;
    }

    public void aktivanKomentar() {
        this.aktivan = AKTIVAN;
    }


    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

}