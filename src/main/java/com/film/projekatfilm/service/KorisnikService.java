package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.repository.KorisnikRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KorisnikService {

    private final KorisnikRepository korisnikRepository;

    public KorisnikService(KorisnikRepository korisnikRepository) {
        this.korisnikRepository = korisnikRepository;
    }

    public List<Korisnik> getAllKorisnik() {
        return korisnikRepository.findAllByOrderByIdDesc();
    }

    public Korisnik getKorisnikById(Integer id) {
        return korisnikRepository.findById(id).orElse(null);
    }

    public Korisnik saveKorisnik(Korisnik korisnik) {
        return korisnikRepository.save(korisnik);
    }

    public Korisnik findByEmail(String email) {
        return korisnikRepository.findByEmail(email);
    }

    public Korisnik findByNaziv(String naziv) {
        return korisnikRepository.findByNaziv(naziv);
    }

}
