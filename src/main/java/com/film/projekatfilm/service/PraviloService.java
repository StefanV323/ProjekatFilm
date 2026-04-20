package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Pravilo;
import com.film.projekatfilm.repository.PraviloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PraviloService {

    private final PraviloRepository praviloRepository;

    public PraviloService(PraviloRepository praviloRepository) {
        this.praviloRepository = praviloRepository;
    }

    public void savePravilo(Pravilo pravilo) {
        praviloRepository.save(pravilo);
    }

    public Pravilo findByNaziv(String naziv) {
        return praviloRepository.findByNaziv(naziv);
    }

    public List<Pravilo> getAktivnaPravila() {
        return praviloRepository.findByAktivno(Pravilo.AKTIVAN);
    }

}
