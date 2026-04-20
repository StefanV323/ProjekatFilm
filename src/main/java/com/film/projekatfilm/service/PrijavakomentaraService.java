package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Komentar;
import com.film.projekatfilm.entity.Korisnik;
import com.film.projekatfilm.entity.Prijavakomentara;
import com.film.projekatfilm.repository.PrijavakomentaraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrijavakomentaraService {

    private final PrijavakomentaraRepository prijavakomentaraRepository;

    public PrijavakomentaraService(PrijavakomentaraRepository prijavakomentaraRepository) {
        this.prijavakomentaraRepository = prijavakomentaraRepository;
    }

    public boolean prijavio(Korisnik korisnik, Komentar komentar) {
        return prijavakomentaraRepository.existsByKomentarAndKorisnik(komentar, korisnik);
    }

    public Prijavakomentara savePrijava(Prijavakomentara prijavakomentara) {
        return prijavakomentaraRepository.save(prijavakomentara);
    }

    public List<Prijavakomentara> getAllPrijavaKomentara() {
        return prijavakomentaraRepository.findAllByOrderByDatumPrijaveDesc();
    }

    public Prijavakomentara getById(Integer id) {
        return prijavakomentaraRepository.findById(id).orElse(null);
    }

    public void resolveAllByKomentar(Komentar komentar) {

        List<Prijavakomentara> prijave = prijavakomentaraRepository.findByKomentar(komentar);

        for (Prijavakomentara prijavakomentara : prijave) {
            prijavakomentara.setStatus("RESOLVED");
        }

        prijavakomentaraRepository.saveAll(prijave);

    }

}
