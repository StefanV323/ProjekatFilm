package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Komentar;
import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Prijavakomentara;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrijavakomentaraRepository extends JpaRepository<Prijavakomentara, Integer> {

    boolean existsByKomentarAndKorisnik(Komentar komentar, Korisnik korisnik);

    List<Prijavakomentara> findAllByOrderByDatumPrijaveDesc();

    List<Prijavakomentara> findByKomentar(Komentar komentar);

}
