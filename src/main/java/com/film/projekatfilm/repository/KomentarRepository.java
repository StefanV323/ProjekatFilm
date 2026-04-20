package com.film.projekatfilm.repository;

import com.film.projekatfilm.entity.Komentar;
import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KomentarRepository extends JpaRepository<Komentar, Integer> {

    List<Komentar> findByPostOrderByIdAsc(Post post);

    long countByPost(Post post);

    long countByKorisnikAndAktivanAndPost_Aktivan(Korisnik korisnik, Byte aktivan, Byte aktivan2);

}
