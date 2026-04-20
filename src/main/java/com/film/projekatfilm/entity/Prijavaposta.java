package com.film.projekatfilm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

@Entity
@Table(name = "prijavaposta")
public class Prijavaposta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPrijavaPosta", nullable = false)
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
    @JoinColumn(name = "Post_idPost", nullable = false)
    private Post post;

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

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

}