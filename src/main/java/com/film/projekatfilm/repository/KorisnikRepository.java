package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Korisnik;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KorisnikRepository extends JpaRepository<Korisnik, Integer> {

    List<Korisnik> findAllByOrderByIdDesc();

    Korisnik findByEmail(String email);

    Korisnik findByNaziv(String naziv);

}
