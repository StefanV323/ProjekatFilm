package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Post;
import com.film.projekatfilm.entity.Prijavaposta;
import com.film.projekatfilm.repository.PrijavapostaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrijavapostaService {

    private final PrijavapostaRepository prijavapostaRepository;

    public PrijavapostaService(PrijavapostaRepository prijavapostaRepository) {
        this.prijavapostaRepository = prijavapostaRepository;
    }

    public boolean prijavio(Post post, Korisnik korisnik) {
        return prijavapostaRepository.existsByPostAndKorisnik(post, korisnik);
    }

    public Prijavaposta savePrijava(Prijavaposta prijavaposta) {
        return prijavapostaRepository.save(prijavaposta);
    }

    public List<Prijavaposta> getAllPrijavePost() {
        return prijavapostaRepository.findAllByOrderByDatumPrijaveDesc();
    }

    public Prijavaposta getById(Integer id) {
        return prijavapostaRepository.findById(id).orElse(null);
    }

    public void resolveAllByPost(Post post) {

        List<Prijavaposta> prijave = prijavapostaRepository.findByPost(post);

        for (Prijavaposta prijavaposta : prijave) {
            prijavaposta.setStatus("RESOLVED");
        }

        prijavapostaRepository.saveAll(prijave);

    }


}
