package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer> {

    List<Post> findByKorisnik(Korisnik korisnik);

    List<Post> findByAktivan(Byte aktivan);

    long countByKorisnikAndAktivan(Korisnik korisnik, Byte aktivan);

}
