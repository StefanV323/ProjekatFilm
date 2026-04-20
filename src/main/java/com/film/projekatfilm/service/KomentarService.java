package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Komentar;
import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Post;
import com.film.projekatfilm.repository.KomentarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KomentarService {

    private final KomentarRepository komentarRepository;

    public KomentarService(KomentarRepository komentarRepository) {
        this.komentarRepository = komentarRepository;
    }

    public List<Komentar> getKomentarByPost(Post post) {
        return komentarRepository.findByPostOrderByIdAsc(post);
    }

    public void saveKomentar(Komentar komentar) {
        komentarRepository.save(komentar);
    }

    public long countKomentarByPost(Post post) {
        return komentarRepository.countByPost(post);
    }

    public long countKomentarByKorisnik(Korisnik korisnik) {
        return komentarRepository.countByKorisnikAndAktivanAndPost_Aktivan(korisnik, Komentar.AKTIVAN, Post.AKTIVAN);
    }

    public void deleteKomentar(Integer id) {
        Komentar komentar = komentarRepository.findById(id).orElse(null);

        if (komentar != null && komentar.getAktivan() == Komentar.AKTIVAN) {
            komentar.obrisi();
            komentarRepository.save(komentar);
        }
    }

    public Komentar getKomentarById(Integer id) {
        return komentarRepository.findById(id).orElse(null);
    }

    public void reportKomentar(Integer komentarId) {

        Komentar komentar = komentarRepository.findById(komentarId).orElse(null);

        if (komentar != null && komentar.getAktivan() == Komentar.AKTIVAN) {
            komentar.setBrojPrijava(komentar.getBrojPrijava() + 1);
            komentarRepository.save(komentar);
        }

    }

}
