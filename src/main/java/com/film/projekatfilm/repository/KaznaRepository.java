package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Kazna;
import com.film.projekatfilm.entity.Korisnik;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KaznaRepository extends JpaRepository<Kazna, Integer> {

    List<Kazna> findByKorisnikAndAktivna(Korisnik korisnik, Byte aktivna);

    List<Kazna> findByKorisnikAndTipAndAktivna(Korisnik korisnik, String tip, Byte aktivna);

}
