package com.film.projekatfilm.service;

import com.film.projekatfilm.entity.Zanr;
import com.film.projekatfilm.repository.ZanrRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZanrService {

    private final ZanrRepository zanrRepository;

    public ZanrService(ZanrRepository zanrRepository) {
        this.zanrRepository = zanrRepository;
    }

    public List<Zanr> getAllZanrovi() {
        return zanrRepository.findAll();
    }

    public Zanr getZanrById(Integer zanrId) {
        return zanrRepository.findById(zanrId).orElse(null);
    }

}
