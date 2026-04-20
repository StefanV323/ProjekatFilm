package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Post;
import com.film.projekatfilm.entity.Prijavaposta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrijavapostaRepository extends JpaRepository<Prijavaposta, Integer> {

    boolean existsByPostAndKorisnik(Post post, Korisnik korisnik);

    List<Prijavaposta> findAllByOrderByDatumPrijaveDesc();

    List<Prijavaposta> findByPost(Post post);

}
